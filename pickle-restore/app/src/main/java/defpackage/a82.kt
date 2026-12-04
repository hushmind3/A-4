package defpackage

import java.util.HashMap
import java.util.HashSet
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Original src/sources/defpackage/a82.java: the per-account room store.
 *
 * Restored members are the ones reached from the active tree: construction,
 * ensure-room-loaded (f), current room id (h), the send gate (g), the sync
 * start (p) and the await-sync (r). p still starts the original b11(a82,...)
 * job (b11 is an R8 suspend lambda that JADX could not decompile).
 *
 * Omitted: a, b, c, e, j, k, l, m, n, o, s and the fields those members alone
 * use (h/i/j/k/l/m/n/o/s/y). x/H are kept because i(...) assigns x and the
 * constructor assigns both; i(...) is restored because f(...) reaches it.
 */
class a82(@JvmField val a: dh1, @JvmField val b: ri9, @JvmField val c: ec3) {
    @JvmField
    var d: q92? = null

    @JvmField
    var e: String? = null

    @JvmField
    val f: v0b

    @JvmField
    val g: i59

    @JvmField
    var q: Boolean = false

    @JvmField
    var r: x02? = null

    @JvmField
    var s: g12? = null

    @JvmField
    var t: Boolean = false

    @JvmField
    val u: HashSet<String> = HashSet()

    @JvmField
    val v: HashMap<String, wn2> = HashMap()

    @JvmField
    val w: HashMap<String, fm2> = HashMap()

    @JvmField
    val x: hab

    @JvmField
    var z: wza? = null

    @JvmField
    var A: Int = 0

    @JvmField
    var B: Boolean = false

    @JvmField
    var C: Boolean = false

    @JvmField
    var D: Boolean = false

    init {
        val flow = MutableStateFlow<Any?>(null)
        f = flow
        g = flow.asStateFlow()
        q = true
        x = hab()
    }

    /** Original a82.f: load the room controller when it is not open yet. */
    fun f(str: String) {
        val q92Var = d
        if (q92Var != null && v[str] == null) {
            i(q92Var, str)
        }
    }

    /** Original a82.g: sending is allowed while connected or outbox non-empty. */
    fun g(): Boolean = !(t && u.isEmpty())

    /** Original a82.h: the currently open room id. */
    fun h(): String? = f.value as String?

    /** Original a82.i: create the room controller and start its sync job. */
    fun i(q92Var: q92, str: String) {
        val dh1Var = a
        val ye3Var = c
        val wn2Var = wn2(q92Var, str, dh1Var, ye3Var)
        val fm2Var = fm2(q92Var, str, dh1Var, ye3Var)
        wn2Var.i = x
        wn2Var.j = o72(this, str, 0)
        wn2Var.k = p72(fm2Var, 0)
        wn2Var.n = p72(fm2Var, 1)
        fm2Var.i = q72(this, str, 0)
        fm2Var.l = o72(this, str, 1)
        fm2Var.j = q72(this, str, 1)
        fm2Var.k = q72(this, str, 2)
        wn2Var.m = o72(this, str, 2)
        v[str] = wn2Var
        w[str] = fm2Var
        qce.f(ye3Var, null, null, uq1(wn2Var, this, str, null, 9), 3)
    }

    /** Original a82.p: start the room-sync job when a database is open. */
    fun p(z: Boolean, z2: Boolean) {
        if (d == null || r == null || !g()) {
            return
        }
        D = D || z2
        if (this.z != null) {
            if (!z || C) {
                B = true
            }
            return
        }
        val i = A + 1
        A = i
        C = false
        val job = qce.f(c, null, cf3.b, b11(this, i, null, 4), 1)
        this.z = job
        job.start()
    }

    /** Original a82.r: wait for the current room-sync job. */
    fun r(continuation: lc3<*>): Any? = runCoroutine(continuation) {
        p(false, false)
        while (true) {
            val job = z ?: return@runCoroutine Unit
            job.join()
        }
    }

    private fun runCoroutine(continuation: lc3<*>, block: suspend () -> Any?): Any? =
        block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)
}
