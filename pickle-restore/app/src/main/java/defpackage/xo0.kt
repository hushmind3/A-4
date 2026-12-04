package defpackage

import java.io.Serializable
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED

/** Original xo0.java: base coroutine continuation and tail-call resumption loop. */
abstract class xo0(private val completionRef: Continuation<*>?) : Continuation<Any?>, Serializable {
    override val context: CoroutineContext
        get() = completionRef?.context ?: EmptyCoroutineContext

    fun getCompletion(): Continuation<*>? = completionRef

    abstract fun invokeSuspend(value: Any?): Any?

    open fun releaseIntercepted() {}

    final override fun resumeWith(result: Result<Any?>) {
        var current: xo0 = this
        var value: Any? = unboxCoroutineResult(result)
        while (true) {
            val destination = current.completionRef
                ?: throw IllegalStateException("A coroutine continuation has no completion")
            value = try {
                val next = current.invokeSuspend(value)
                if (next === COROUTINE_SUSPENDED) return
                next
            } catch (error: Throwable) {
                CoroutineResultAbi.failure(error)
            }
            current.releaseIntercepted()
            if (destination is xo0) {
                current = destination
            } else {
                @Suppress("UNCHECKED_CAST")
                (destination as Continuation<Any?>).resumeWith(boxCoroutineResult(value))
                return
            }
        }
    }

    override fun toString(): String = "Continuation at ${this::class.java.name}"
}
