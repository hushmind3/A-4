package defpackage

import kotlinx.serialization.json.JsonPrimitive

/** Original f53.java: navigation/card callbacks and queued offer impressions. */
class f53(@JvmField val d: c53, completion: lc3<*>?, @JvmField val a: Int) : h9b(2, completion), q75 {
    @JvmField var b = 0
    @JvmField var c: Any? = null

    fun create(value: Any?, completion: lc3<*>?): lc3<*> =
        f53(d, completion, if (a in 0..3) a else 4).also { it.c = value }

    override fun invoke(first: Any?, second: Any?): Any? {
        val argument = when (a) {
            0, 2 -> first as String?
            1, 3 -> first as kq1?
            else -> first as List<*>?
        }
        return (create(argument, second as lc3<*>?) as f53).invokeSuspend(Unit)
    }

    override fun invokeSuspend(value: Any?): Any? {
        if (b == 1) {
            CoroutineResultAbi.throwOnFailure(value)
            return if (a in 0..3) value else Unit
        }
        if (b != 0) throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        CoroutineResultAbi.throwOnFailure(value)
        val argument = c
        c = null
        b = 1
        val result = when (a) {
            0 -> g53.e(d, argument as String?, this)
            1, 3 -> c73.z(d, argument as kq1, this)
            2 -> k83.D(d, "page", mapOf("path" to JsonPrimitive(argument as String?)), null, this)
            else -> d.a.S.u(argument as List<*>?, this)
        }
        return if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) result
            else if (a in 0..3) result else Unit
    }
}
