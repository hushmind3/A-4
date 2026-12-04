package defpackage

import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlinx.coroutines.Deferred

/**
 * Original src/sources/defpackage/e63.java: an R8-merged suspend lambda with
 * 30 dispatch cases. This file restores the three cases reached from the
 * active tree:
 *  - case 0: lx1 -> l24.b(h24, double, m24?) session report,
 *  - case 1: c73.M -> await the v80 send Deferred and, when it succeeds,
 *    trigger the "chat-bubble-in" haptic/animation callback,
 *  - case 5: lx1 -> k83.J(ea(tz9, String)).
 * Their bodies were read from the Smali invokeSuspend switch because JADX
 * failed that method (2,746 instruction units).
 *
 * The other 27 cases belong to unrelated merged lambdas and are not reachable
 * from the active sources; they are guarded explicitly instead of guessing
 * their bodies.
 */
class e63(
    @JvmField var c: Any?,
    @JvmField val d: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {
    @JvmField
    var b: Int = 0

    fun create(obj: Any?, continuation: lc3<*>?): lc3<*> = when (a) {
        0 -> e63(c, d, continuation, 0)
        1 -> e63(c, d, continuation, 1)
        5 -> e63(c, d, continuation, 5)
        else -> throw IllegalStateException("e63 case $a is not restored")
    }

    override fun invoke(first: Any?, second: Any?): Any? = when (a) {
        0 -> (create(first as ye3?, second as lc3<*>?) as e63).invokeSuspend(Unit)
        1 -> (create(first as ye3?, second as lc3<*>?) as e63).invokeSuspend(Unit)
        5 -> (create(first as ye3?, second as lc3<*>?) as e63).invokeSuspend(Unit)
        else -> throw IllegalStateException("e63 case $a is not restored")
    }

    override fun invokeSuspend(value: Any?): Any? {
        return when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val l24Var = c as l24
                    val f34Var = d as f34
                    b = 1
                    val result = l24Var.b(f34Var.a, f34Var.b, f34Var.c, this)
                    if (result === COROUTINE_SUSPENDED) {
                        return COROUTINE_SUSPENDED
                    }
                } else {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    }
                    CoroutineResultAbi.throwOnFailure(value)
                }
                Unit
            }

            1 -> {
                val c53Var = d as c53
                val result: Any?
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val deferred = c as Deferred<Any?>
                    b = 1
                    val awaited = startSuspend { deferred.await() }
                    if (awaited === COROUTINE_SUSPENDED) {
                        return COROUTINE_SUSPENDED
                    }
                    result = awaited
                } else {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    }
                    CoroutineResultAbi.throwOnFailure(value)
                    result = value
                }
                if (result as Boolean) {
                    val sv2Var = c53Var.a.l0.j.value as sv2
                    val en7Var = sv2Var.c.a["chat-bubble-in"]
                    val roomId = en7Var?.d
                    if (roomId != null) {
                        c53Var.a.o0.q?.invoke(roomId)
                    }
                }
                result
            }

            5 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val tz9Var = c as tz9
                    val str = d as String
                    b = 1
                    val result = k83.J(ea(tz9Var, str, null, 7), this)
                    if (result === COROUTINE_SUSPENDED) {
                        return COROUTINE_SUSPENDED
                    }
                } else {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    }
                    CoroutineResultAbi.throwOnFailure(value)
                }
                Unit
            }

            else -> throw IllegalStateException("e63 case $a is not restored")
        }
    }

    private fun startSuspend(block: suspend () -> Any?): Any? =
        block.startCoroutineUninterceptedOrReturn(this as lc3<Any?>)
}
