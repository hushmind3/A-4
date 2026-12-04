package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import okhttp3.Headers
import okhttp3.HttpUrl
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import kotlin.random.Random
import java.time.Duration
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn

/** Original z5.java: fully read account HTTP response. */
class z5(@JvmField val a: Int, @JvmField val b: Headers, @JvmField val c: ByteArray)

/**
 * Original e6.java and e6.smali: account request construction, response handling,
 * screen invalidation and core-starting retry. The original u47 controller
 * supplies the authenticated s6 transport.
 */
class e6(
    @JvmField val a: HttpUrl,
    @JvmField val b: u47
) {
    companion object {
        @JvmField val e = listOf(1.0, 2.0, 4.0, 8.0)
        @JvmField val f = setOf("POST", "PUT", "PATCH")

        @JvmStatic fun a(fields: Map<String, v96>): ByteArray = t96(fields).a()

        /** App-owned k6f.b: error takes precedence over detail, even when empty. */
        @JvmStatic fun responseError(bytes: ByteArray, status: Int): AccountApiRequestError {
            val json = q96.c(bytes)
            val code = json?.h("error")?.e() ?: json?.h("detail")?.e()
            return AccountApiRequestError(if (code.isNullOrEmpty()) "transport" else code, status)
        }
    }

    @JvmField val c: suspend (Double) -> Unit = {
        delay((it.coerceAtLeast(0.0) * 1000.0).toLong())
    }
    @JvmField var d: ((List<String>) -> Unit)? = null

    suspend fun b(
        method: String,
        url: HttpUrl,
        bytes: ByteArray?,
        headers: Map<String, String> = emptyMap(),
        timeoutSeconds: Double? = null
    ): z5 {
        val builder = Request.Builder().url(url)
        headers.forEach { (name, value) -> builder.header(name, value) }
        val contentType = (headers["Content-Type"] ?: "application/json").toMediaType()
        val body = when {
            bytes != null -> bytes.toRequestBody(contentType)
            method in f -> ByteArray(0).toRequestBody(contentType)
            else -> null
        }
        val request = builder.method(method, body).build()
        val result = try {
            currentCoroutineContext().ensureActive()
            val client = timeoutSeconds?.let {
                b.f.newBuilder().callTimeout(Duration.ofMillis((it * 1000.0).toLong())).build()
            }
            val response = suspendCoroutineUninterceptedOrReturn<Any?> { continuation ->
                s6.e(0L, b, continuation, client, request)
            } as Response
            // Own and close the response even if cancellation precedes body reading.
            response.use {
                withContext(Dispatchers.IO) {
                    z5(it.code, it.headers, it.body.bytes())
                }
            }
        } catch (ex: AccountApiRequestError) {
            throw ex
        } catch (ex: Exception) {
            // The original e6.b Smali maps other Exception values to transport.
            throw AccountApiRequestError("transport", null)
        }
        if (result.a in 200..299) {
            val changed = result.b["Screen-Data-Changed"]?.split(',')
                ?.map { it.trim() }?.filter { it.isNotEmpty() }
            if (!changed.isNullOrEmpty()) d?.invoke(changed)
        }
        return result
    }

    suspend fun d(
        method: String, url: HttpUrl, bytes: ByteArray? = null,
        headers: Map<String, String> = emptyMap()
    ): ByteArray {
        val response = b(method, url, bytes, headers)
        if (response.a !in 200..299) throw responseError(response.c, response.a)
        return response.c
    }

    suspend fun f(method: String, url: HttpUrl, bytes: ByteArray? = null): ByteArray {
        var index = 0
        while (true) {
            try {
                return d(method, url, bytes)
            } catch (ex: AccountApiRequestError) {
                if (ex.a != "core_starting" || index >= e.size) throw ex
                c(e[index] * (0.8 + Random.nextDouble() * 0.4))
                index++
            }
        }
    }

    fun g(path: String, query: Map<String, String?> = emptyMap()): HttpUrl {
        val builder = a.newBuilder().addPathSegments(path.trimStart('/'))
        query.forEach { (key, value) -> builder.addQueryParameter(key, value) }
        return builder.build()
    }

    /** Actual q7 ledger methods use e6.d, not the separate core-starting loop. */
    fun ledgerTransport(callState: m80): ActionLedgerHttpTransport =
        ActionLedgerHttpTransport({ method, path, body -> d(method, g(path), body) }, callState)
}
