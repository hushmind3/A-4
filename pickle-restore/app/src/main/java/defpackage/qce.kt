package defpackage

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Original qce.java coroutine builders: a=async, e/f=launch, g=withContext.
 * Uses real coroutine dispatch, cancellation, suspension and completion.
 * SaveableStateRegistry utilities c/d remain separate restoration work.
 */
object qce {
    private suspend fun invoke(block: q75, scope: CoroutineScope): Any? =
        suspendCoroutineUninterceptedOrReturn { continuation -> block(scope, continuation) }

    @JvmStatic fun a(scope: CoroutineScope?, context: CoroutineContext?, start: cf3?, block: q75, mask: Int): Deferred<Any?> =
        requireNotNull(scope).async(
            if (mask and 1 != 0) EmptyCoroutineContext else context ?: EmptyCoroutineContext,
            if (mask and 2 != 0) cf3.a.start else requireNotNull(start).start
        ) { invoke(block, this) }

    @JvmStatic fun b(values: LongArray, value: Long): Int = values.binarySearch(value)

    @JvmStatic fun e(scope: CoroutineScope?, context: CoroutineContext?, start: cf3?, block: q75): Job =
        requireNotNull(scope).launch(context ?: EmptyCoroutineContext, requireNotNull(start).start) {
            invoke(block, this)
        }

    @JvmStatic fun f(scope: CoroutineScope?, context: CoroutineContext?, start: cf3?, block: q75, mask: Int): Job =
        requireNotNull(scope).launch(
            if (mask and 1 != 0) EmptyCoroutineContext else context ?: EmptyCoroutineContext,
            if (mask and 2 != 0) cf3.a.start else requireNotNull(start).start
        ) { invoke(block, this) }

    @JvmStatic fun g(context: CoroutineContext, block: q75, continuation: Continuation<*>): Any? {
        @Suppress("UNCHECKED_CAST")
        return (suspend {
            withContext(context) { invoke(block, this) }
        }).startCoroutineUninterceptedOrReturn(continuation as Continuation<Any?>)
    }
}
