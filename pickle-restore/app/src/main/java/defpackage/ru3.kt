package defpackage

import kotlinx.coroutines.Deferred

/**
 * Original src/sources/defpackage/ru3.java:
 *
 *     public class ru3 extends f2 implements qu3 {
 *         public final Object await(lc3 continuation) { return w(continuation); }
 *     }
 *
 * f2 is the kotlinx.coroutines AbstractCoroutine base (JobSupport + Job +
 * Continuation + CoroutineScope) and qu3 is the Deferred interface, so ru3 is
 * the internal DeferredCoroutine. The app only observes the Deferred contract
 * (await/completed/onAwait), therefore this is mapped to the official
 * kotlinx.coroutines.Deferred type instead of porting the coroutine internals.
 */
typealias ru3 = Deferred<Any?>
