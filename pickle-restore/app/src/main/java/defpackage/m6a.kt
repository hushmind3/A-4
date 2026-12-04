package defpackage

import java.util.concurrent.atomic.AtomicReference
import kotlinx.serialization.json.JsonNull
import kotlinx.coroutines.delay
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient

/**
 * Original src/sources/defpackage/m6a.java and apktool/smali_classes2/m6a.smali.
 *
 * Secure bridge asynchronous operations. The original state machine uses
 * resume indexes 1..4 for http/webAuth/sleep/deviceOwnerAuth; the same order
 * and argument checks are kept here.
 */
class m6a(
    @JvmField val d: cv5,
    @JvmField val e: e6,
    @JvmField val f: OkHttpClient,
    @JvmField val g: tz9,
    @JvmField val X: iz,
    completion: lc3<*>?,
) : h9b(3, completion), Function3<Any?, Any?, Any?, Any?> {

    @JvmField
    var a: Int = 0

    @JvmField
    var b: String? = null

    @JvmField
    var c: i6a? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val call = m6a(d, e, f, g, X, third as lc3<*>)
        call.b = first as String
        call.c = second as i6a
        return call.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val name = b
        val args = c
        var value = result
        when (a) {
            1 -> {
                CoroutineResultAbi.throwOnFailure(value)
                return ee9(value)
            }
            2 -> {
                CoroutineResultAbi.throwOnFailure(value)
                return ee9(f86.c(value as String?) ?: JsonNull)
            }
            3 -> {
                CoroutineResultAbi.throwOnFailure(value)
                return ee9(JsonNull)
            }
            4 -> {
                CoroutineResultAbi.throwOnFailure(value)
                return ee9(f86.a(value as Boolean?))
            }
            else -> if (a != 0) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
        }
        CoroutineResultAbi.throwOnFailure(value)
        val endpoint = (d.b as AtomicReference<Any?>).get()
        if (endpoint !== k6a.b) {
            return ee9(ce9(com.pickle.client.secure.SecureBridgeError("cancelled", "")))
        }
        return try {
            when (name) {
                "http" -> {
                    b = null
                    c = null
                    a = 1
                    value = q6a.c.a(args!!, e, f, this)
                    if (value === suspended) suspended else ee9(value)
                }
                "sleep" -> {
                    val requested = args!!.h("ms") ?: 0.0
                    val milliseconds = minOf(maxOf(0.0, requested), 60000.0).toLong()
                    b = null
                    c = null
                    a = 3
                    @Suppress("UNCHECKED_CAST")
                    value = suspend { delay(milliseconds) }.startCoroutineUninterceptedOrReturn(
                        this as kotlin.coroutines.Continuation<Unit>
                    )
                    if (value === suspended) suspended else ee9(JsonNull)
                }
                "webAuth" -> {
                    val url = try {
                        args!!.i("url")?.let { it.toHttpUrl() }
                    } catch (_: IllegalArgumentException) {
                        null
                    }
                    if (url == null || url.scheme != "https") {
                        ee9(ce9(com.pickle.client.secure.SecureBridgeError(
                            "invalid_argument", "url must be an https url")))
                    } else {
                        val callbackScheme = args!!.i("callbackScheme") ?: "pickle"
                        val ephemeral = args.a("ephemeral") ?: false
                        b = null
                        c = null
                        a = 2
                        value = g.g(url.toString(), callbackScheme, ephemeral, this)
                        if (value === suspended) suspended
                        else ee9(f86.c(value as String?) ?: JsonNull)
                    }
                }
                "deviceOwnerAuth" -> {
                    val reason = args!!.i("reason") ?: ""
                    b = null
                    c = null
                    a = 4
                    value = X.invoke(reason, this)
                    if (value === suspended) suspended else ee9(f86.a(value as Boolean?))
                }
                else -> ee9(ce9(com.pickle.client.secure.SecureBridgeError(
                    "invalid_argument", "unknown operation $name")))
            }
        } catch (error: com.pickle.client.secure.SecureBridgeError) {
            ee9(ce9(error))
        }
    }
}
