package defpackage

import java.util.Locale
import okhttp3.OkHttpClient
import okhttp3.Request

class o6a(@JvmField val a: OkHttpClient, @JvmField val b: Request.Builder, completion: lc3<*>?) :
    h9b(2, completion), q75 {

    fun create(scope: Any?, continuation: lc3<*>?): lc3<*> = o6a(a, b, continuation)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3, second as lc3<*>) as o6a).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        CoroutineResultAbi.throwOnFailure(result)
        val request = b.build()
        // Original Smali closes after the protected body; close failures are not retried.
        return a.newCall(request).execute().use { response ->
            val code = response.code
            val headers = response.headers
            val headerMap = headers.names().associate { name ->
                name.lowercase(Locale.ROOT) to (headers[name] ?: "")
            }
            ltb(code, headerMap, response.body.bytes())
        }
    }
}
