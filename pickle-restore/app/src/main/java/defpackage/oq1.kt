package defpackage

class oq1 : h9b, s75 {
    @JvmField val a: Int
    @JvmField var b: Int = 0
    @JvmField var c: String? = null
    @JvmField var d: String? = null
    @JvmField var e: Boolean = false
    @JvmField val f: Any

    constructor(callback: s75, value: String, continuation: lc3<*>?) : super(4, continuation) {
        a = 0
        f = callback
        d = value
    }

    constructor(owner: Any, continuation: lc3<*>?, kind: Int) : super(4, continuation) {
        a = kind
        f = owner
    }

    override fun invoke(first: Any?, second: Any?, third: Any?, fourth: Any?): Any? {
        val str = first as String
        val str2 = second as String
        val flag = third as Boolean
        val next = fourth as lc3<*>
        val call = when (a) {
            0 -> oq1(f as s75, d!!, next).also { it.c = str; it.e = flag }
            1 -> oq1(f as c53, next, 1).also { it.c = str; it.d = str2; it.e = flag }
            else -> oq1(f as aia, next, 2).also { it.c = str; it.d = str2; it.e = flag }
        }
        return call.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        var value = result
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        when (a) {
            0 -> {
                val str = c
                val flag = e
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val str2 = d
                    c = null
                    e = flag
                    b = 1
                    value = (f as s75).invoke(str, str2, flag, this)
                    if (value === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(value)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                return value
            }
            1 -> {
                val host = f as c53
                val str = c
                val str2 = d
                val flag = e
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val app = host.a
                    c = null
                    d = null
                    e = flag
                    b = 1
                    value = o10.s(app, str, null, str2, flag, this, 10)
                    if (value === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(value)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                val outcome = value as zx5
                if (!outcome.a) return outcome
                k83.E(host, listOf("connections"), null)
                return outcome
            }
            else -> {
                val host = f as aia
                val str = c
                val str2 = d
                val flag = e
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(value)
                    val app = host.a
                    c = null
                    d = null
                    e = flag
                    b = 1
                    value = o10.s(app, str, str2, null, flag, this, 12)
                    if (value === suspended) return suspended
                } else if (b == 1) CoroutineResultAbi.throwOnFailure(value)
                else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
                val outcome = value as zx5
                if (!outcome.a) return outcome
                k83.E(host.d, listOf("connections"), null)
                return outcome
            }
        }
    }
}
