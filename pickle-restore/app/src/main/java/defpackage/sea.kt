package defpackage

class sea(@JvmField val c: tea, completion: lc3<*>?, @JvmField val a: Int) :
    h9b(2, completion), q75 {
    @JvmField var b: Int = 0

    fun create(scope: Any?, next: lc3<*>?): lc3<*> =
        if (a == 0) sea(c, next, 0) else sea(c, next, 1)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3, second as lc3<*>) as sea).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val unit = Unit
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val owner = c
        if (a == 0) {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(result)
                val state = owner.a
                b = 1
                return if ((state.b as dha).d(this) === suspended) suspended else unit
            }
            if (b == 1) {
                CoroutineResultAbi.throwOnFailure(result)
                return unit
            }
            throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            return null
        }
        var obj = result
        if (b == 0) {
            CoroutineResultAbi.throwOnFailure(obj)
            val state = owner.a
            b = 1
            val service = state.b as dha
            val connection = service.b
            obj = if (connection.q.a.getValue() == hg9.c) {
                val reading = connection.t.a.getValue() as rg9?
                if (reading == null || reading.b <= service.l) {
                    service.n.b(wfa(false))
                } else {
                    service.a(reading)
                }
                qn4(vn4.a, 0.0)
            } else {
                service.a.c(this)
            }
            if (obj === suspended) return suspended
        } else {
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
            CoroutineResultAbi.throwOnFailure(obj)
        }
        val poll = obj as qn4
        owner.b(ofa(poll.a, poll.b))
        return unit
    }
}
