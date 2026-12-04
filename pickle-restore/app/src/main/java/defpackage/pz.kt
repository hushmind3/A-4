package defpackage

import java.io.File
import kotlin.Function1
import kotlin.Function3
import kotlinx.serialization.json.JsonElement

class pz(@JvmField val f: Any, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(4, completion), s75 {
    @JvmField var b: Int = 0
    @JvmField var c: Any? = null
    @JvmField var d: Any? = null
    @JvmField var e: Any? = null

    override fun invoke(first: Any?, second: Any?, third: Any?, fourth: Any?): Any? {
        val child = pz(f, fourth as lc3<*>, when (a) { 0 -> 0; 1 -> 1; else -> 2 })
        when (a) {
            0 -> { child.c = first as File; child.d = second as m4c; child.e = third as Function1<*, *> }
            1 -> { child.c = first as String; child.d = second as Map<*, *>; child.e = third as b75 }
            else -> { child.c = first as String; child.d = second as String; child.e = third as kotlinx.serialization.json.JsonObject }
        }
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val file = c as File
                    val media = d as m4c
                    val callback = e as Function1<*, *>
                    val application = (f as o10).a
                    val cacheDir = application.cacheDir
                    c = null; d = null; e = null; b = 1
                    val value = aj5.M1.p(application, file, media, cacheDir, callback, this)
                    if (value === suspended) suspended else value
                } else if (b == 1) { CoroutineResultAbi.throwOnFailure(result); result }
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); null }
            }
            1 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val kind = c as String
                    val params = d as Map<*, *>
                    val callback = e as b75
                    val host = f as aia
                    if (au9.b.contains(kind)) {
                        host.a.n0.B("unsupported_notice", emptyMap<String, Any?>())
                        return e2f.n("unsupported")
                    }
                    c = null; d = null; e = null; b = 1
                    val fn = nz9.h[kind] as s75?
                    val value = if (fn != null) {
                        fn.invoke(host, params, callback, this)
                    } else {
                        @Suppress("UNCHECKED_CAST")
                        val other = nz9.i[kind] as Function3<Any?, Any?, Any?, Any?>?
                        other?.invoke(host, params, this) ?: nz9.c
                    }
                    if (value === suspended) suspended else value as zx5
                } else if (b == 1) { CoroutineResultAbi.throwOnFailure(result); result as zx5 }
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); null }
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val str = c as String
                    val str2 = d as String
                    val body = e as kotlinx.serialization.json.JsonObject
                    val host = (f as aia).d
                    c = null; d = null; e = null; b = 1
                    val value = k83.a(host, str, str2, body, this)
                    if (value === suspended) suspended else value
                } else if (b == 1) { CoroutineResultAbi.throwOnFailure(result); result }
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); null }
            }
        }
    }
}
