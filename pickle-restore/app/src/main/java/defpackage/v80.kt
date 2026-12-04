package defpackage

import java.util.ArrayList
import java.util.HashMap
import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED

/**
 * Original src/sources/defpackage/v80.java: the suspend lambda that performs
 * one send request through fm2.d and updates the x80 outbox.
 *
 * The create/invoke/invokeSuspend state machine is a 1:1 transcription of the
 * Java/Smali body: state 0 calls d(...) and state 1 resumes it, then uploads
 * are acknowledged or removed and the sending flag is always cleared in the
 * finally path. Two calls are still blocked on members omitted from their
 * owners: fm2.d(...) (2,215-line send pipeline) and za0.a(...) (upload-ack
 * bookkeeping, which needs la0/ra0/... that are not restored yet).
 */
class v80(
    @JvmField val b: fm2,
    @JvmField val c: String,
    @JvmField val d: List<*>,
    @JvmField val e: List<*>,
    @JvmField val f: HashMap<*, *>,
    @JvmField val g: HashMap<*, *>,
    @JvmField val X: HashMap<*, *>,
    @JvmField val Y: HashMap<*, *>,
    @JvmField val Z: gf2?,
    @JvmField val y1: tl2?,
    @JvmField val z1: ga0?,
    @JvmField val A1: List<*>,
    @JvmField val B1: Int,
    @JvmField val C1: x80,
    @JvmField val D1: List<*>,
    completion: lc3<*>?,
) : h9b(2, completion), q75 {
    @JvmField
    var a: Int = 0

    fun create(obj: Any?, continuation: lc3<*>?): lc3<*> =
        v80(b, c, d, e, f, g, X, Y, Z, y1, z1, A1, B1, C1, D1, continuation)

    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3?, second as lc3<*>?) as v80).invokeSuspend(Unit)

    override fun invokeSuspend(obj: Any?): Any? {
        val arrayList = D1
        val x80Var = C1
        val sending = x80Var.j
        val state = a
        val fm2Var = b
        try {
            val result: Any?
            if (state == 0) {
                CoroutineResultAbi.throwOnFailure(obj)
                a = 1
                result = fm2Var.d(c, d, e, f, g, X, Y, Z, y1, this)
                if (result === COROUTINE_SUSPENDED) {
                    return COROUTINE_SUSPENDED
                }
            } else {
                if (state != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                CoroutineResultAbi.throwOnFailure(obj)
                result = obj
            }
            val str2 = result as String?
            var i2 = 0
            val arrayList4 = A1
            if (str2 != null) {
                if (arrayList.isNotEmpty()) {
                    x80Var.q?.a(fm2Var.b, str2, arrayList)
                }
                val size = arrayList4.size
                while (i2 < size) {
                    val obj2 = arrayList4[i2]
                    i2++
                    val ga0Var = obj2 as ga0
                    if (ga0Var.e == ib0.UPLOADED) {
                        x80Var.q?.l(ga0Var.g)
                    }
                }
                sending.value = false
                return true
            }
            val ga0Var2 = z1
            if (ga0Var2 != null) {
                x80Var.q?.c(ga0Var2.g)
            }
            val arrayList5 = ArrayList<Any?>()
            val size2 = arrayList4.size
            var i3 = 0
            while (i3 < size2) {
                val obj3 = arrayList4[i3]
                i3++
                if ((obj3 as ga0).a != ga0Var2?.a) {
                    arrayList5.add(obj3)
                }
            }
            if (B1 == x80Var.t) {
                val queue = x80Var.c
                queue.value = arrayList5 + (queue.value as Iterable<*>)
            } else {
                val size3 = arrayList5.size
                while (i2 < size3) {
                    val obj4 = arrayList5[i2]
                    i2++
                    x80Var.q?.c((obj4 as ga0).g)
                }
            }
            sending.value = false
            return false
        } catch (th: Throwable) {
            sending.value = false
            throw th
        }
    }
}
