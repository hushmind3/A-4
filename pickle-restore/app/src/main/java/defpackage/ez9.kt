package defpackage

import java.util.LinkedHashMap
import kotlin.Function1
/** Original src/sources/defpackage/ez9.java. */
class ez9(
    @JvmField val c: gua,
    @JvmField val d: String,
    @JvmField val e: LinkedHashMap<*, *>,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(1, completion), Function1<Any?, Any?> {
    @JvmField var b: Int = 0

    fun create(completion: lc3<*>): lc3<*> = ez9(c, d, e, completion, a)

    override fun invoke(obj: Any?): Any? =
        (create(obj as lc3<*>) as ez9).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    b = 1
                    val value = c.G(d, e, this)
                    if (value === suspended) suspended else value
                } else if (b == 1) {
                    CoroutineResultAbi.throwOnFailure(result)
                    result
                } else {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    b = 1
                    val value = c.I(this, "PATCH", "api/contact-groups/" + d, e)
                    if (value === suspended) suspended else value
                } else if (b == 1) {
                    CoroutineResultAbi.throwOnFailure(result)
                    result
                } else {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
            }
        }
    }
}
