package defpackage

import kotlinx.coroutines.launch
import kotlinx.coroutines.CompletableDeferred
import okhttp3.OkHttpClient
import okhttp3.WebSocket
import java.util.concurrent.TimeUnit

/**
 * Original stream link, a3b.java. OkHttp R8 member names mapped to the
 * corresponding public SDK methods. Opening uses the official deferred/timeout coroutine APIs.
 */
class a3b(@JvmField val a: n24, @JvmField val b: ye3) : z24 {
    @JvmField var c = 0
    @JvmField var d = false
    @JvmField var e = false
    @JvmField var f = 0.0
    @JvmField var g = 0.0
    @JvmField var h: ((String) -> Unit)? = null
    @JvmField var i: ((w14) -> Unit)? = null
    @JvmField var j: WebSocket? = null
    @JvmField var k = false
    @JvmField val l: CompletableDeferred<w14?> = CompletableDeferred()

    fun a(end: w14) {
        if (!l.isCompleted) {
            l.complete(end)
            return
        }
        b.launch { DictationEndDispatch(this@a3b, end).dispatch() }
    }

    suspend fun b(timeout: Double): w14? = x2b(this).open(timeout)

    fun c(message: String) {
        val socket = j ?: return
        if (k) return
        if (!socket.send(message) && !k) reportSendFailure()
    }

    fun reportSendFailure() {
        b.launch { DictationEndDispatch(this@a3b, w14("send", true, false)).dispatch() }
    }

    companion object {
        @JvmField val m = setOf(1002, 1003, 1007, 1008, 1009)
        // w2b case 0: same shared client, no read timeout for streaming.
        @JvmField val n: Lazy<OkHttpClient> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
            u6.a().newBuilder().readTimeout(0L, TimeUnit.MILLISECONDS).build()
        }
    }
}
