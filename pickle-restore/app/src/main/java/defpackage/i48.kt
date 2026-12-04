package defpackage

class i48 : h9b, s75 {
    @JvmField val a: Int
    @JvmField var b: Int = 0
    @JvmField var c: Any? = null
    @JvmField var d: Map<*, *>? = null
    @JvmField var e: Any? = null

    constructor(owner: q48, completion: lc3<*>?, kind: Int) : super(4, completion) {
        a = kind
        e = owner
    }
    constructor(arity: Int, completion: lc3<*>?) : super(arity, completion) {
        a = 2
    }

    override fun invoke(first: Any?, second: Any?, third: Any?, fourth: Any?): Any? {
        val child = when (a) {
            0 -> i48(e as q48, fourth as lc3<*>, 0).also {
                it.c = first as String; it.d = second as Map<*, *>
            }
            1 -> i48(e as q48, fourth as lc3<*>, 1).also {
                it.c = first as String; it.d = second as Map<*, *>
            }
            else -> i48(4, fourth as lc3<*>).also {
                it.c = first as aia; it.d = second as Map<*, *>; it.e = third as b75
            }
        }
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        when (a) {
            0 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val str = c as String
                    val map = d
                    val owner = e as q48
                    c = null; d = null; b = 1
                    val value = owner.x(str, map, this)
                    return if (value === suspended) suspended else value
                }
                if (b == 1) { CoroutineResultAbi.throwOnFailure(result); return result }
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
            1 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val str = c as String
                    val map = d
                    val owner = e as q48
                    c = null; d = null; b = 1
                    val value = owner.x(str, map, this)
                    return if (value === suspended) suspended else value
                }
                if (b == 1) { CoroutineResultAbi.throwOnFailure(result); return result }
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
            else -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val host = c as aia
                    val map = d
                    val action = e as b75
                    val text = nz9.k("text", map!!) ?: return nz9.b
                    val controller = host.d
                    val command = sab(text)
                    c = null; d = null; e = null; b = 1
                    val value = k83.r(controller, command, action, this)
                    return if (value === suspended) suspended else value
                }
                if (b == 1) { CoroutineResultAbi.throwOnFailure(result); return result }
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
        }
    }
}
