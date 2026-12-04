package defpackage

import java.util.LinkedHashMap
import kotlin.Function1
/** Direct Kotlin transcription of src/sources/defpackage/dz9.java. */
class dz9(
    @JvmField val c: gua,
    @JvmField val d: LinkedHashMap<*, *>,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(1, completion), Function1<Any?, Any?> {

    @JvmField var b: Int = 0

    fun create(next: lc3<*>?): lc3<*> = when (a) {
        0 -> dz9(c, d, next, 0)
        else -> dz9(c, d, next, 1)
    }

    override fun invoke(argument: Any?): Any? =
        (create(argument as lc3<*>?) as dz9).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    b = 1
                    val response = c.I(this, "POST", "api/contacts", d)
                    if (response === suspended) suspended else response
                } else if (b == 1) {
                    CoroutineResultAbi.throwOnFailure(result)
                    result
                } else {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    null
                }
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    b = 1
                    val response = c.I(this, "POST", "api/contact-groups", d)
                    if (response === suspended) suspended else response
                } else if (b == 1) {
                    CoroutineResultAbi.throwOnFailure(result)
                    result
                } else {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    null
                }
            }
        }
    }
}
