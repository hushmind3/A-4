package defpackage

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Original src/sources/defpackage/doe.java timeout helper g().
 *
 * The original built the coroutine timeout state machine over the R8 names
 * knb/xqe. The installed kotlinx-coroutines withTimeoutOrNull is the same
 * public contract, so the stored q75 coroutine is invoked inside it with the
 * caller's continuation preserved.
 */
object doe {
    @JvmStatic
    fun g(timeoutMillis: Long, block: q75, completion: lc3<*>): Any? {
        val suspendBlock: suspend () -> Any? = {
            withTimeoutOrNull(timeoutMillis) {
                val scope = this
                suspendCoroutineUninterceptedOrReturn<Any?> { continuation ->
                    block(scope, continuation)
                }
            }
        }
        @Suppress("UNCHECKED_CAST")
        return suspendBlock.startCoroutineUninterceptedOrReturn(
            completion as Continuation<Any?>
        ).let { if (it === COROUTINE_SUSPENDED) it else it }
    }
}
