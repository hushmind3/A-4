package defpackage

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

import com.pickle.client.protocol.account.AccountApiRequestError
import java.util.concurrent.CancellationException
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

// Source: src/sources/defpackage/t61.java
// g restored from original Smali. Library hosts are mapped to official APIs:
// t6(26/27) -> System.nanoTime/currentTimeMillis, r49.a.c() -> Random.Default.nextDouble,
// k1f.c -> kotlinx.coroutines.delay (state-machine continuation bridge).
// App symbols still pending restoration: nea, o43, rs1, dh1.
class t61(
    @JvmField val a: nea,
    @JvmField val b: m80,
    scope: ec3
) {
    companion object {
        @JvmField val D = listOf(1.0, 2.0, 4.0)
        @JvmField val E = setOf("core_starting", "core_unavailable")
    }

    @JvmField val c: ye3 = scope
    @JvmField val d: List<Double> = D
    @JvmField var e: p61 = p61.a
    @JvmField var f: Boolean = false
    @JvmField var g: Double? = null
    @JvmField val h: v0b = MutableStateFlow<Any?>(null)
    @JvmField val i: i59 = h.asStateFlow()
    @JvmField var j: Boolean = false
    @JvmField var k: String? = null
    @JvmField var l: String? = null
    @JvmField var m: String? = null
    @JvmField var n: wza? = null
    @JvmField var o: Boolean = false
    @JvmField var p: Int = 0
    @JvmField var q: wza? = null
    @JvmField var r: wza? = null
    @JvmField var s: o43? = null
    @JvmField var t: rs1? = null
    @JvmField var u: o43? = null
    @JvmField var v: o43? = null
    @JvmField var w: rs1? = null
    @JvmField var x: o43? = null
    @JvmField var y: dh1? = null
    @JvmField var z: o43? = null
    // Original t61.A/B are t6(26)/t6(27): the R8-merged lambda cases for the
    // monotonic clock and the wall clock used by the connect telemetry.
    @JvmField val A: b75 = { System.nanoTime() / 1.0E9 }
    @JvmField val B: b75 = { System.currentTimeMillis().toDouble() }
    @JvmField var C: Double = 0.0

    fun a() {
        r?.cancel(null)
        if (f) return
        r = qce.f(c, null, null, q61(this, null, 0), 3)
    }

    fun b() {
        n?.cancel(null)
        n = null
        r?.cancel(null)
        r = null
        o = false
        k = null
        m = null
        l = null
        val wasConnected = e != p61.a
        e = p61.a
        f = false
        b.a.set(false)
        if (wasConnected) t?.invoke(o61.NONE)
        x?.invoke()
    }

    fun c(): o61 = when (e) {
        p61.IDLE -> o61.NONE
        p61.CONNECTING -> o61.RINGING
        p61.ACTIVE -> if (f) o61.ACTIVE else o61.CONNECTING
    }

    fun d(message: String) {
        if (e == p61.a || message != k || f) return
        f = true
        h()
    }

    fun e(uri: String, foreground: Boolean) {
        n?.cancel(null)
        val next = p + 1
        p = next
        o = foreground
        n = qce.f(c, null, null, r61(this, uri, foreground, next, null), 3)
    }

    fun f(attempts: Int, outcome: String, error: String) {
        val tracer = y ?: return
        val zeroVolume = z?.let { it.invoke() as Boolean } ?: false
        tracer.i("call_connect", linkedMapOf(
            "outcome" to xfb(outcome),
            "attempts" to vfb(attempts.toDouble()),
            "elapsed_ms" to vfb(Math.rint(((A.invoke() as Number).toDouble() - C) * 1000.0)),
            "error" to xfb(error),
            "output_volume_zero" to ufb(zeroVolume)
        ))
    }

    // Original t61.g: apktool/smali_classes2/t61.smali, labels 0/1/2.
    // Keep foreground retry behavior, cancellation propagation and call-generation check.
    fun g(completion: mc3, uri: String?, foreground: Boolean): Any? {
        val state = if (completion is s61 && completion.g and Int.MIN_VALUE != 0) {
            completion.g -= Int.MIN_VALUE
            completion
        } else s61(this, completion)
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val request: String?
        val foregroundRequest: Boolean
        var attempt: Int
        var failureReported: Boolean
        var resumeRequest = false
        when (state.g) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(state.e)
                request = uri
                foregroundRequest = foreground
                attempt = 0
                failureReported = false
            }
            1 -> {
                request = state.a
                foregroundRequest = state.b
                attempt = state.c
                failureReported = state.d != 0
                resumeRequest = true
            }
            2 -> {
                request = state.a
                foregroundRequest = state.b
                attempt = state.c
                failureReported = state.d != 0
                CoroutineResultAbi.throwOnFailure(state.e)
            }
            else -> {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
        }
        while (true) {
            if (!resumeRequest && !(state.context[kotlinx.coroutines.Job]?.isActive ?: true)) return Unit
            val failure: Exception
            try {
                if (resumeRequest) {
                    resumeRequest = false
                    CoroutineResultAbi.throwOnFailure(state.e)
                } else {
                    state.a = request
                    state.b = foregroundRequest
                    state.c = attempt
                    state.d = if (failureReported) 1 else 0
                    state.g = 1
                    if (a.f(request, "voice", m, state) === suspended) return suspended
                }
                if (!(state.context[kotlinx.coroutines.Job]?.isActive ?: true) || !java.util.Objects.equals(k, request)) return Unit
                val changed = e != p61.c
                e = p61.c
                b.a.set(true)
                q?.cancel(null)
                q = null
                h.value = null
                if (foregroundRequest) f(attempt + 1, "connected", "")
                s?.invoke()
                if (changed) {
                    if (f) {
                        h()
                    } else {
                        t?.invoke(o61.CONNECTING)
                        a()
                    }
                }
                return Unit
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                failure = error
            }
            if (!foregroundRequest || !(state.context[kotlinx.coroutines.Job]?.isActive ?: true) || !java.util.Objects.equals(k, request)) {
                return Unit
            }
            val code = (failure as? AccountApiRequestError)?.a ?: "transport"
            if (code == "invalid_context") {
                f(attempt + 1, "failed", code)
                b()
                i("This call button is out of date. Start a call from the microphone.")
                u?.invoke()
                return Unit
            }
            val startupGrace = code in E && (A.invoke() as Number).toDouble() - C < 20.0
            if (!startupGrace && attempt >= d.size) {
                if (!failureReported) {
                    f(attempt + 1, "failed", code)
                    u?.invoke()
                    failureReported = true
                }
                i(xpc.b.a()!!)
            }
            val baseDelay = d[minOf(attempt, d.size - 1)]
            val delayMs = ((kotlin.random.Random.Default.nextDouble() * 0.4 + 0.8) * baseDelay * 1000.0).toLong()
            attempt++
            state.a = request
            state.b = foregroundRequest
            state.c = attempt
            state.d = if (failureReported) 1 else 0
            state.g = 2
            val delayBody: suspend () -> Unit = { delay(delayMs) }
            if (delayBody.startCoroutineUninterceptedOrReturn(state) === suspended) return suspended
        }
    }

    fun h() {
        if (e != p61.c || !f || g != null) return
        r?.cancel(null)
        r = null
        g = Math.rint((B.invoke() as Number).toDouble())
        t?.invoke(o61.ACTIVE)
    }

    fun i(text: String) {
        h.value = text
        q?.cancel(null)
        q = qce.f(c, null, null, q61(this, null, 1), 3)
    }
}
