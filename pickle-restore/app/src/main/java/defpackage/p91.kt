package defpackage

import kotlinx.coroutines.CompletableDeferred as yy2

import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn


// Original: src/sources/defpackage/p91.java and apktool/smali/p91.smali.
// App callers 1/2/3/5 await the captured completion. SDK focus-timeout role 4
// belongs to CameraX; its implementation comes from the installed library.
class p91(
    @JvmField val c: yy2<Any?>,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(2, completion), q75 {
    @JvmField var b = 0

    fun create(value: Any?, completion: lc3<*>?): lc3<*> =
        p91(c, completion, if (a in 0..4) a else 5)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as p91).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                b = 1
                return if ((c::await).startCoroutineUninterceptedOrReturn(this) === suspended) suspended else Unit
            }
            1 -> {
                CoroutineResultAbi.throwOnFailure(result)
                return Unit
            }
            else -> {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
        }
    }
}
