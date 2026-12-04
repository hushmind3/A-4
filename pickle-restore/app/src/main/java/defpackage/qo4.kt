package defpackage

import java.time.Duration
import okhttp3.Request

class qo4(@JvmField val c: to4, completion: lc3<*>?) : h9b(2, completion), q75 {
    @JvmField var a: Int = 0
    @JvmField var b: Any? = null

    fun create(value: Any?, continuation: lc3<*>?): lc3<*> {
        val created = qo4(c, continuation)
        created.b = value
        return created
    }

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as Request, second as lc3<*>) as qo4).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val request = b as Request?
        if (a != 0) {
            if (a == 1) {
                CoroutineResultAbi.throwOnFailure(result)
                return result
            }
            throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            return null
        }
        CoroutineResultAbi.throwOnFailure(result)
        val builder = (c.b as u47).f.newBuilder()
        val duration = Duration.ofSeconds(60L)
        // Original Builder.y is readTimeout (client.x), not callTimeout.
        val realCall = builder.readTimeout(duration).build().newCall(request!!)
        c.h = realCall
        b = null
        a = 1
        val response = s6.b(realCall, this)
        return if (response === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED else response
    }
}
