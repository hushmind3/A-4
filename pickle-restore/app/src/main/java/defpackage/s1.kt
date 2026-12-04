package defpackage

import com.dokar.quickjs.QuickJs
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/** Original s1 app role 8 (smali_classes2/s1.smali pswitch_3).
 * Uses the installed QuickJS evaluate<Unit> API instead of SDK internals.
 */
class s1(@JvmField val e: x7a, @JvmField val c: Long, @JvmField val f: String,
    completion: lc3<*>?, @JvmField val a: Int) : h9b(2, completion), q75 {
    @JvmField var b = 0
    @JvmField var d: QuickJs? = null
    fun create(scope: Any?, completion: lc3<*>?): lc3<*> = s1(e,c,f,completion,a)
    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as s1).invokeSuspend(Unit)
    override fun invokeSuspend(result: Any?): Any? {
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                val runtime = e.h ?: return Unit
                try {
                    val escaped = Json.encodeToString(String.serializer(), f)
                    val code = "__secure_settle($c, $escaped)"
                    d = runtime
                    b = 1
                    val evaluate: suspend () -> Unit = { runtime.evaluate<Unit>(code, "main.js", false) }
                    if (evaluate.startCoroutineUninterceptedOrReturn(this) === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
                } catch (_: Exception) {}
            }
            1 -> { try { CoroutineResultAbi.throwOnFailure(result) } catch (_: Exception) {} }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        return Unit
    }
}
