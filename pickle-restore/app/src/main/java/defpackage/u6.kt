package defpackage

import java.util.concurrent.TimeUnit
import okhttp3.Dispatcher
import okhttp3.OkHttpClient

// u6.java / u6.smali and t6 case 0: app-owned shared client configuration.
// Use the official SDK; no replacement TLS, hostname, or signing policy.
class u6 {
    companion object {
        @JvmField val a = u6()
        @JvmField val b: Lazy<OkHttpClient> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
            val dispatcher = Dispatcher().apply {
                maxRequests = 64
                maxRequestsPerHost = 64
            }
            OkHttpClient.Builder()
                .dispatcher(dispatcher)
                .addNetworkInterceptor(q20.a)
                .connectTimeout(60L, TimeUnit.SECONDS)
                .readTimeout(60L, TimeUnit.SECONDS)
                .writeTimeout(60L, TimeUnit.SECONDS)
                .build()
        }
        @JvmStatic fun a(): OkHttpClient = b.value
    }
}
