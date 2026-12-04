package defpackage

import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED

/** Original t7a.java: invoke the app host callback, account for measured time,
 * then settle its QuickJS promise on the original runtime scope.
 */
class t7a(@JvmField val c: x7a, @JvmField val d: q6a,
    @JvmField val e: String?, @JvmField val f: i6a?, @JvmField val g: Boolean,
    @JvmField val X: Long, completion: lc3<*>?) : h9b(2, completion), q75 {
    @JvmField var a: x7a? = null
    @JvmField var b = 0
    fun create(scope: Any?, completion: lc3<*>?): lc3<*> = t7a(c,d,e,f,g,X,completion)
    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as t7a).invokeSuspend(Unit)
    override fun invokeSuspend(result: Any?): Any? {
        var value = result
        val owner: x7a
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(value)
                owner = c
                a = owner
                b = 1
                value = d.b.invoke(e, f, this)
                if (value === COROUTINE_SUSPENDED) return value
            }
            1 -> {
                owner = a!!
                CoroutineResultAbi.throwOnFailure(value)
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        val outcome = value as Result<*>
        val raw = outcome.fold({ it }, { CoroutineResultAbi.failure(it) })
        owner.javaClass
        val payload = x7a.h(raw)
        if (g) synchronized(c.f) {
            val metrics = c.g
            val now = System.nanoTime()
            metrics.c -= 1
            val started = metrics.e as Long?
            if (metrics.c == 0 && started != null) {
                metrics.b += now - started
                metrics.e = null
            }
        }
        qce.f(c.d, null, null, s1(c, X, payload, null, 8), 3)
        return Unit
    }
}
