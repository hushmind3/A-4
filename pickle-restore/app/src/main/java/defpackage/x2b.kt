package defpackage

import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.Request

/**
 * Original a3b.b / x2b continuation and q25 case 27.
 * The Kotlin compiler now generates the continuation for this suspend body.
 */
class x2b(@JvmField val b: a3b) {
    suspend fun open(timeout: Double): w14? {
        if (b.k) return w14("closed", true, false)
        val builder = Request.Builder().url(b.a.a)
        for ((key, header) in b.a.b!!) builder.addHeader(key as String, header as String)
        b.j = a3b.n.value.newWebSocket(builder.build(), z2b(b))
        val response = withTimeoutOrNull((timeout * 1000.0).toLong()) { b.l.await() }
        if (b.k) return w14("closed", true, false)
        if (response == null && !b.l.isCompleted) return w14("open_failed", true, false)
        if (response != null) return response
        val now = System.nanoTime().toDouble() / 1.0E9
        b.f = now
        b.g = now
        return null
    }
}
