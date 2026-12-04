package defpackage

// Direct transcription of both coroutine branches in src/sources/defpackage/n7a.java.
class n7a(
    @JvmField val c: x7a?,
    @JvmField val d: String?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), q75 {
    @JvmField var b: Int = 0

    fun create(scope: Any?, completion: lc3<*>?): lc3<*> =
        n7a(c, d, completion, if (a == 0) 0 else 1)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as n7a).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        if (a == 0) {
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    b = 1
                    val next = qce.g(c!!.c, n7a(c, d, null, 1), this)
                    return if (next === suspended) suspended else next
                }
                1 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    return result
                }
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
        }
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                b = 1
                val unused = x7a.j
                val next = c!!.e(d, this)
                return if (next === suspended) suspended else next
            }
            1 -> {
                CoroutineResultAbi.throwOnFailure(result)
                return result
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
    }
}
