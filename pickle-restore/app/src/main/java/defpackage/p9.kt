package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import java.util.UUID
import java.util.concurrent.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlin.random.Random

/** Original j9.java, using the official Kotlin coroutine primitives. */
class j9(@JvmField val a: ((Double) -> Unit)?) {
    @JvmField var b: Deferred<Result<bb>>? = null
    @JvmField var c: kcb? = null
    @JvmField var d: CompletableDeferred<kcb>? = null
}

/**
 * Original p9.java and p9.smali, with l9 mode 0 and d6 mode 2.
 * The source coroutine ABI replaces decompiled continuation classes.
 * The transport is the q7.l/o boundary, not an unauthenticated network fallback.
 */
class p9(
    @JvmField val a: ActionLedgerTransport,
    @JvmField val b: CoroutineScope
) {
    companion object {
        @JvmField val h: List<Double> = listOf(1.0, 2.0, 4.0)
    }
    @JvmField val c: List<Double> = h
    @JvmField val d = Any()
    @JvmField val e = HashMap<UUID, j9>()
    @Volatile @JvmField var f = false
    @JvmField val g: suspend (Double) -> Unit = { seconds ->
        delay((seconds.coerceAtLeast(0.0) * 1000.0).toLong())
    }

    private fun error(code: String): kcb = kcb("error", code, null, 12)

    suspend fun a(uuid: UUID, pending: j9, timeoutSeconds: Double): kcb {
        val waiter = CompletableDeferred<kcb>()
        val timer = synchronized(d) {
            pending.c?.let { return it }
            if (f) return error("cancelled")
            pending.d = waiter
            b.launch {
                g(timeoutSeconds)
                c(uuid, true)
            }
        }
        return try {
            waiter.await()
        } finally {
            timer.cancel()
        }
    }

    fun b(bytes: ByteArray) {
        ActionLedgerResponse.dispatch(bytes, { uuid, seconds ->
            val cue = synchronized(d) { e[uuid]?.a }
            cue?.invoke(seconds)
        }, ::f)
    }

    suspend fun c(uuid: UUID, finalLookup: Boolean) {
        try {
            synchronized(d) { e[uuid]?.d } ?: return
            // A nonterminal event does not settle the waiting action.
            val result = q96.c(a.l(uuid))?.d()?.let(ActionLedgerResponse::w)
            when (result) {
                is ab -> f(uuid, result.a)
                is za, null -> if (finalLookup) f(uuid, error("timeout")) else Unit
                else -> throw NoWhenBranchMatchedException()
            }
        } catch (ex: AccountApiRequestError) {
            if (ex.a == "not_found") f(uuid, error("not_found"))
            else if (finalLookup) f(uuid, error("timeout"))
        } catch (ex: CancellationException) {
            throw ex
        } catch (ex: Exception) {
            if (finalLookup) f(uuid, error("timeout"))
        }
    }

    suspend fun d(uuid: UUID, action: jcb): Result<bb> {
        var attempt = 0
        while (true) {
            val failure = try {
                val result = q96.c(a.o(uuid, action.a(), action.b()))
                    ?.d()?.let(ActionLedgerResponse::w)
                if (result != null) return Result.success(result)
                AccountApiRequestError("invalid_response", null)
            } catch (ex: AccountApiRequestError) {
                if (ex.a()) return Result.failure(ex)
                ex
            } catch (ex: CancellationException) {
                throw ex
            } catch (ex: Exception) {
                AccountApiRequestError("transport", null)
            }
            if (f) return Result.failure(AccountApiRequestError("cancelled", null))
            if (attempt >= c.size) return Result.failure(failure)
            g(c[attempt] * (Random.nextDouble() * 0.4 + 0.8))
            attempt++
        }
    }

    suspend fun e(action: jcb, onCue: ((Double) -> Unit)?): kcb {
        require(action.c() == dbb.d) { "원장 밖 라우트의 액션: " + action.a() }
        val uuid = UUID.randomUUID()
        val pending = j9(onCue)
        synchronized(d) {
            if (f) return error("cancelled")
            e[uuid] = pending
        }
        try {
            val submission = b.async { d(uuid, action) }
            synchronized(d) { pending.b = submission }
            val outcome = try {
                submission.await()
            } catch (ex: CancellationException) {
                currentCoroutineContext().ensureActive()
                return error("cancelled")
            }
            outcome.exceptionOrNull()?.let { return error((it as AccountApiRequestError).a) }
            val response = outcome.getOrThrow()
            if (f) return error("cancelled")
            return when (response) {
                is ab -> response.a
                is za -> a(uuid, pending, response.a?.let { it / 1000.0 } ?: 60.0)
                else -> throw NoWhenBranchMatchedException()
            }
        } finally {
            synchronized(d) { e.remove(uuid) }
        }
    }

    fun f(uuid: UUID, result: kcb) {
        synchronized(d) {
            val pending = e[uuid] ?: return
            val waiter = pending.d
            if (waiter != null) pending.d = null
            else pending.c = result
            waiter?.complete(result)
        }
    }
}
