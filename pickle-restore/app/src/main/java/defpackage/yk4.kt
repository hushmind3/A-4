package defpackage

import java.time.Duration
import java.util.concurrent.atomic.AtomicBoolean
import okhttp3.OkHttpClient
import okhttp3.Request

/** Original yk4.java; pm2 role 22 is System.currentTimeMillis. */
class yk4(@JvmField val a: r87, @JvmField val b: OkHttpClient) {
    @JvmField val c = AtomicBoolean(false)
    @JvmField val d: b75 = { System.currentTimeMillis() }
    fun a(): xk4? = wk4.b(a.b.d("endpoint_resolver.payload")?.toByteArray(Charsets.UTF_8))
    fun b(force: Boolean) {
        if (!force) {
            val fetchedAt = a.b.d("endpoint_resolver.fetched_at")?.toLongOrNull()
            if (fetchedAt != null && ((d() as Number).toLong() - fetchedAt) / 1000.0 < (a()?.e ?: 300.0)) return
        }
        if (c.compareAndSet(false, true)) {
            val request = Request.Builder().url("https://pickle.com/api/backend-endpoints").method("GET", null).build()
            b.newBuilder().callTimeout(Duration.ofMillis(5000L)).build().newCall(request).enqueue(jc5(this, 25))
        }
    }
}
