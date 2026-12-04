package defpackage

// App-authored original src/sources/defpackage/q20.java.
import java.util.UUID
import okhttp3.Interceptor
import okhttp3.Response

/**
 * q20.java + q20.smali original signed-request flow. Do not substitute the
 * signing callback: the original b47 carries it in field 'a'.
 */
class q20 : Interceptor {
    companion object { @JvmField val a = q20() }

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val tag = request.tag(p20::class.java)
        if (tag != null && request.header("Authorization") == tag.a) {
            val signer = tag.c
            val query = request.url.encodedQuery
            val path = request.url.encodedPath +
                (if (query.isNullOrEmpty()) "" else "?" + query)
            val nonce = UUID.randomUUID().toString().replace("-", "")
            val payload = listOf(
                "pickle-app-request-v2",
                request.method,
                path,
                signer.b!!,
                tag.b,
                nonce,
                signer.c!!
            ).joinToString("\n").toByteArray(Charsets.UTF_8)
            val signature = signer.a!!.invoke(payload)
            val signedHeader = "v2:" + nonce + ":" + signer.c + ":" + signature
            return chain.proceed(request.newBuilder()
                .header("X-Pickle-App-Signature", signedHeader)
                .header("X-Pickle-Content-SHA256", tag.b)
                .build())
        }
        return chain.proceed(request)
    }
}
