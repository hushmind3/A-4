package defpackage

import kotlin.coroutines.Continuation
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext

/** Original mc3.java: context-bearing continuation and intercepted dispatch lifecycle. */
abstract class mc3 : xo0 {
    private val coroutineContext: CoroutineContext?
    private var interceptedContinuation: Continuation<Any?>? = null

    constructor(completion: Continuation<*>?) : super(completion) {
        coroutineContext = completion?.context
    }

    constructor(completion: Continuation<*>?, context: CoroutineContext?) : super(completion) {
        coroutineContext = context
    }

    override val context: CoroutineContext
        get() = coroutineContext ?: super.context

    fun intercepted(): Continuation<Any?> {
        interceptedContinuation?.let { return it }
        val dispatcher = context[ContinuationInterceptor]
        val wrapped = dispatcher?.interceptContinuation(this) ?: this
        interceptedContinuation = wrapped
        return wrapped
    }

    override fun releaseIntercepted() {
        val cached = interceptedContinuation ?: return
        if (cached !== this) context[ContinuationInterceptor]?.releaseInterceptedContinuation(cached)
        interceptedContinuation = this
    }
}
