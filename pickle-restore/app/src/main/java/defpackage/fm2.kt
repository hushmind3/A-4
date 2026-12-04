package defpackage

import java.util.HashMap
import java.util.HashSet
import java.util.concurrent.CancellationException
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn

/**
 * Original src/sources/defpackage/fm2.java: one chat room's controller.
 *
 * Restored members are the constructor, the advance-read request h(...) and the
 * two job starters it reaches (f). The remaining 3,121-line class is the send
 * pipeline; d(...) alone is 2,215 JADX lines and is omitted with the members
 * that only it uses (see the report).
 *
 * h(...) keeps the original Java continuation ABI because c73 calls it through
 * its awaitTransport bridge, and q92.P is an active Java suspend method with
 * the same continuation-first ABI.
 */
class fm2(
    @JvmField val a: q92,
    @JvmField val b: String,
    @JvmField val c: dh1,
    @JvmField val d: ye3,
) {
    @JvmField
    var e: g12? = null

    @JvmField
    var f: x02? = null

    @JvmField
    var g: Boolean = false

    @JvmField
    var h: Boolean = false

    @JvmField
    var i: q72? = null

    @JvmField
    var j: q72? = null

    @JvmField
    var k: q72? = null

    @JvmField
    var l: o72? = null

    @JvmField
    val r: HashMap<String, Any?> = HashMap()

    @JvmField
    var t: wza? = null

    @JvmField
    var u: Int = 0

    @JvmField
    var v: Boolean = false

    @JvmField
    val y: HashSet<String> = HashSet()

    /** Original fm2.f: start the read-receipt job. */
    fun f() {
        if (!g) {
            return
        }
        val x02Var = f ?: return
        if (t != null) {
            v = true
            return
        }
        val i = u + 1
        u = i
        t = qce.f(d, null, null, kc1(this, x02Var, i, null), 3)
    }

    /** Original fm2.h: advance the read cursor and swallow transport errors. */
    fun h(i: Int, continuation: lc3<*>): Any? = runCoroutine(continuation) {
        try {
            val q92Var = a
            val str = b
            val objP = q92Var.P(h82(q92Var, str, i, 0))
            objP as Boolean
            f()
            Unit
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            wn2.C
            moe.c(c, "advance_read", e)
            Unit
        }
    }

    private fun runCoroutine(continuation: lc3<*>, block: suspend () -> Any?): Any? =
        block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)

    private suspend fun awaitTransport(block: (lc3<*>) -> Any?): Any? =
        suspendCoroutineUninterceptedOrReturn { continuation -> block(continuation) }
    fun d(
        str: String,
        first: List<*>,
        second: List<*>,
        map1: HashMap<*, *>,
        map2: HashMap<*, *>,
        map3: HashMap<*, *>,
        map4: HashMap<*, *>,
        gf2: gf2?,
        tl2: tl2?,
        continuation: mc3,
    ): Any? = fm2_support.d(
        this, str, first as ArrayList<*>, second as ArrayList<*>,
        map1, map2, map3, map4, gf2, tl2, continuation,
    )

}
