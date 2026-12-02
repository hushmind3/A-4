package com.dominion.mobile.data

import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicBoolean

data class UiActionResult(val ok: Boolean, val code: String = "", val data: JsonElement = JsonObject())
interface NativeUiHost {
    val actions: Set<String>
    val systemKinds: Set<String>
    suspend fun execute(opcode: String, arguments: JsonObject, onCue: suspend () -> Unit): UiActionResult
}
data class NativeUiState(val local: Map<String, JsonElement>, val runtime: Map<String, JsonElement>, val error: String = "",
    val editRevision: Long = 0)
interface NativeUiSession : AutoCloseable {
    val screen: NativeUiScreen
    val state: kotlinx.coroutines.flow.StateFlow<NativeUiState>
    fun updateRuntime(values: Map<String, JsonElement>)
    fun setLocal(name: String, value: JsonElement)
    fun dispatch(key: String, actions: List<UiAction>): Boolean
    fun cancel(key: String)
}
fun interface UiRuntimeFactory {
    fun create(scope: CoroutineScope, screen: NativeUiScreen, host: NativeUiHost, runtime: Map<String, JsonElement>): NativeUiSession
}

/** Compiled UI effects are separate from LLM/harness decisions. The host retains
 * all account, permission, side effect and persistence checks. */
class NativeUiRuntime(parent: CoroutineScope, override val screen: NativeUiScreen, private val host: NativeUiHost,
    initialRuntime: Map<String, JsonElement>) : NativeUiSession {
    private val closed = AtomicBoolean(false)
    private val lifetime = SupervisorJob(parent.coroutineContext[Job])
    private val scope = CoroutineScope(parent.coroutineContext + lifetime)
    private val jobs = mutableMapOf<String, Job>()
    private val _state = MutableStateFlow(NativeUiState(screen.locals.mapValues { (_, definition) ->
        definition.initial.evaluate(emptyMap(), initialRuntime).also { require(definition.type.accepts(it)) }
    }, initialRuntime.mapValues { it.value.deepCopy() }))
    override val state = _state.asStateFlow()

    override fun updateRuntime(values: Map<String, JsonElement>) {
        require(values.keys.containsAll(screen.runtimeNames))
        if (!closed.get()) _state.update { it.copy(runtime = values.mapValues { row -> row.value.deepCopy() }) }
    }
    override fun setLocal(name: String, value: JsonElement) {
        require(screen.locals.getValue(name).type.accepts(value))
        if (!closed.get()) _state.update { it.copy(local = it.local + (name to value.deepCopy()), editRevision=it.editRevision+1) }
    }
    @Synchronized override fun dispatch(key: String, actions: List<UiAction>): Boolean {
        if (closed.get() || key in jobs || jobs.size >= 8 || actions.isEmpty()) return false
        val job = scope.launch(start = CoroutineStart.LAZY) {
            try {
                _state.update { it.copy(error = "") }
                val result = withTimeout(120000L) { runList(actions, Budget()) }
                if (!result.ok && !closed.get()) _state.update { it.copy(error = result.code) }
            } catch (_: TimeoutCancellationException) {
                if (!closed.get()) _state.update { it.copy(error = "timeout") }
            } catch (cancelled: CancellationException) { throw cancelled }
            catch (_: Exception) { if (!closed.get()) _state.update { it.copy(error = "invalid_screen_state") } }
            finally { synchronized(this@NativeUiRuntime) { jobs.remove(key) } }
        }
        jobs[key] = job
        job.start()
        return true
    }
    @Synchronized override fun cancel(key: String) { jobs[key]?.cancel() }
    override fun close() { if (closed.compareAndSet(false, true)) lifetime.cancel() }
    private class Budget(var remaining: Int = 512)
    private fun evaluate(expression: UiExpression): JsonElement = state.value.let { expression.evaluate(it.local, it.runtime) }
    private suspend fun runList(actions: List<UiAction>, budget: Budget): UiActionResult {
        for (action in actions) {
            currentCoroutineContext().ensureActive()
            check(!closed.get())
            val result = runAction(action, budget)
            if (!result.ok) return result
        }
        return UiActionResult(true)
    }
    private suspend fun cleanup(actions: List<UiAction>, budget: Budget = Budget()) {
        // Compiler restricts abort handlers to local state operations. Cancelling
        // a screen never launches new network requests or external side effects.
        if (closed.get()) return
        for (action in actions) {
            if (--budget.remaining < 0 || closed.get()) return
            if (action.condition?.let { !UiExpression.boolean(evaluate(it)) } == true) continue
            try {
                when (action.opcode) {
                    "set_local" -> {
                        val args = state.value.let { action.arguments.evaluate(it.local, it.runtime).asJsonObject }
                        setLocal(args.get("name").asString, args.get("value"))
                    }
                    "sequence" -> cleanup(action.steps,budget)
                }
                cleanup(action.success,budget)
            } catch (_: Exception) {
                action.error?.let { setLocal(it,JsonPrimitive("action_failed")) }
                cleanup(action.failure,budget)
            } finally { action.busy?.let { setLocal(it,JsonPrimitive(false)) } }
        }
    }
    private suspend fun runAction(action: UiAction, budget: Budget): UiActionResult {
        require(--budget.remaining >= 0)
        if (action.condition?.let { !UiExpression.boolean(evaluate(it)) } == true) return UiActionResult(true)
        action.busy?.let { setLocal(it, JsonPrimitive(true)) }
        val inFlight = AtomicBoolean(true)
        var result: UiActionResult
        try {
            val args = state.value.let { action.arguments.evaluate(it.local, it.runtime).asJsonObject }
            result = when (action.opcode) {
                "set_local" -> { setLocal(args.get("name").asString, args.get("value")); UiActionResult(true) }
                "delay" -> {
                    val ms = args.get("ms")?.asLong ?: 0L
                    require(ms in 0..10000); delay(ms); UiActionResult(true)
                }
                "sequence" -> runList(action.steps, budget).also { if (!it.ok) cleanup(action.abort) }
                "detach" -> if (dispatch("detached:" + java.util.UUID.randomUUID(), action.steps)) UiActionResult(true)
                    else UiActionResult(false, "busy")
                else -> host.execute(action.opcode, args) {
                    if (inFlight.get() && !closed.get()) runList(action.cue, Budget())
                }
            }
            require(result.code.matches(Regex("[a-z0-9_]{0,64}")) && result.data.toString().length <= 16000)
            action.error?.let { setLocal(it, JsonPrimitive(if (result.ok) "" else result.code)) }
            if (result.ok) action.result?.let { setLocal(it, result.data) }
        } catch (cancelled: CancellationException) {
            if (action.opcode == "sequence") withContext(NonCancellable) { cleanup(action.abort) }
            throw cancelled
        } catch (_: Exception) {
            result = UiActionResult(false, "action_failed")
            action.error?.let { setLocal(it, JsonPrimitive(result.code)) }
        } finally {
            inFlight.set(false)
            action.busy?.let { setLocal(it, JsonPrimitive(false)) }
        }
        val follow = runList(if (result.ok) action.success else action.failure, budget)
        return if (follow.ok) result else follow
    }
}

/** Only application assembly selects compiler/runtime implementations. */
class NativeUiModules(val compiler: UiScreenCompiler = NativeUiCompiler,
    val runtimeFactory: UiRuntimeFactory = UiRuntimeFactory { scope, screen, host, runtime -> NativeUiRuntime(scope, screen, host, runtime) },
    val source: com.dominion.mobile.data.remote.NativeScreenSource? = null)
