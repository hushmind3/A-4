package defpackage

import kotlinx.coroutines.delay
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

/**
 * APK original: src/sources/defpackage/q61.java.
 * Kotlin coroutine state machine recovered without altering the original
 * delays (20000ms/4000ms), two switch cases, resume states or result.
 */
class q61(
    @JvmField val d: t61,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(2, completion), q75 {
    @JvmField var b: Int = 0
    @JvmField var c: Any? = null

    fun create(scope: Any?, next: lc3<*>?): lc3<*> {
        val instance = q61(d, next, if (a == 0) 0 else 1)
        instance.c = scope
        return instance
    }

    override fun invoke(first: Any?, second: Any?): Any? {
        val scope = first as ye3
        val continuation = second as lc3<*>
        return (create(scope, continuation) as q61).invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val delayCall: suspend (Long) -> Unit = ::delay
        val manager = d
        val scope = c as ye3
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    c = scope
                    b = 1
                    if (delayCall.startCoroutineUninterceptedOrReturn(20000L, this) === suspended) return suspended
                } else if (b == 1) {
                    CoroutineResultAbi.throwOnFailure(result)
                } else {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                if (zye.h(scope) && manager.e === p61.c && !manager.f) {
                    val callback = manager.v
                    if (callback != null) {
                        callback.invoke()
                    } else if (manager.e === p61.c) {
                        manager.f = true
                        manager.h()
                    }
                }
                return Unit
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    c = scope
                    b = 1
                    if (delayCall.startCoroutineUninterceptedOrReturn(4000L, this) === suspended) return suspended
                } else if (b == 1) {
                    CoroutineResultAbi.throwOnFailure(result)
                } else {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                if (zye.h(scope)) manager.h.value = null
                return Unit
            }
        }
    }
}
