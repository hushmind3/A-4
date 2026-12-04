package defpackage

import com.pickle.client.mirror.ChatMirrorStoreError
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/** Original h92.java / h92.smali: read/write callbacks and transaction/notification order. */
class h92(@JvmField val b: q92, @JvmField val c: Function1<Any?, Any?>?,
          completion: lc3<*>?, @JvmField val a: Int) : h9b(2, completion), q75 {
    fun create(value: Any?, completion: lc3<*>?): lc3<*> =
        h92(b, c, completion, if (a == 0) 0 else 1)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as h92).invokeSuspend(Unit)

    override fun invokeSuspend(value: Any?): Any? {
        CoroutineResultAbi.throwOnFailure(value)
        return when(a) {
        0 -> b.y(c)
        else -> {
            b.f()
            if(b.g) throw ChatMirrorStoreError(r92.b)
            val handle=b.a
            val lock=handle.d as ReentrantLock
            lock.withLock {
                val db=handle.c as m1b
                val changes=brb(db)
                MirrorSqlExecutor.execute(db,"BEGIN IMMEDIATE")
                val result = try {
                    val result=c!!.invoke(changes)
                    MirrorSqlExecutor.execute(db,"COMMIT")
                    result
                } catch(error: Throwable) {
                    try { MirrorSqlExecutor.execute(db,"ROLLBACK") } catch (_: Throwable) {}
                    throw error
                }
                b.v(changes.b)
                result
            }
        }
    }
    }
}
