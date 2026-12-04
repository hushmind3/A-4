package defpackage

import androidx.compose.runtime.mutableStateMapOf
import java.util.HashMap
import kotlin.Function1
/**
 * Original src/sources/defpackage/oc0.java. That class is an R8 merge of two
 * app classes:
 *  - the chat media controller (constructor ec3/uy/uy, fields b..k), and
 *  - a Compose focus controller (constructor b63, bw1/aw1 state).
 * This file restores the chat media controller members reached from c73 plus
 * the focus accessors reached from lx1 case 15.
 *
 * Library mappings (proved from the Java bodies): kab is kotlin.Lazy, pra is
 * androidx.compose.runtime.snapshots.SnapshotStateMap (mutableStateMapOf),
 * bi2 case 3 is the constant-null Function1 stored in h until o10 replaces it.
 *
 * Omitted: the Compose focus constructor and members b/c/f/h/i/j/k/l/m/n/o/p
 * (no active call site; b63/hw1/bw1/aw1 are unrestored app/Compose types).
 */
class oc0 {
    @JvmField
    var a: Boolean = false

    @JvmField
    val b: Any?

    @JvmField
    var c: Any? = null

    @JvmField
    var d: Any? = null

    @JvmField
    var e: Any? = null

    @JvmField
    var f: Any? = null

    @JvmField
    var g: Any? = null

    @JvmField
    var h: Any? = null

    @JvmField
    var i: Any? = null

    @JvmField
    var j: Any? = null

    @JvmField
    var k: Any? = null

    constructor(ec3Var: ec3, uyVar: uy, uyVar2: uy) {
        b = ec3Var
        c = uyVar
        d = uyVar2
        e = ""
        f = ""
        g = { x80(20, b as ec3) }
        h = object : Function1<String, Any?> {
            override fun invoke(p1: String): Any? = null
        }
        i = HashMap<Any?, Any?>()
        j = lazy { (g as b75).invoke() }
        k = mutableStateMapOf<String, x80>()
    }

    /** Original oc0.a: the per-room attachment queue, created on demand. */
    fun a(str: String): x80? {
        val map = k as MutableMap<String, x80>
        val str2 = (h as Function1<String, Any?>).invoke(str) as String?
        if (str2 == null) {
            return null
        }
        if (str2 == "character") {
            return d()
        }
        val cached = map[str]
        if (cached != null) {
            return cached
        }
        val created = (g as b75).invoke() as x80
        created.r = sa0.BLOBS
        map[str] = created
        return created
    }

    /** Original oc0.d: the character-scoped attachment queue. */
    fun d(): x80 = (j as Lazy<*>).value as x80

    /** Original oc0.e: the sending lock state. */
    fun e(): Boolean = (e as lr7).value as Boolean

    /** Original oc0.g: the current media focus mode. */
    fun g(): bw1 = (c as lr7).value as bw1
}
