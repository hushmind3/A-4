package defpackage

import androidx.compose.runtime.mutableStateMapOf
import java.util.HashMap
import java.util.HashSet

/**
 * Original: src/sources/defpackage/li8.java (classes2.dex).
 *
 * Restores the fields, constructor, `a` and `b`. `c`/`d` (the JADX-failed
 * per-call merge body and the ea2 update path) have no active caller and stay
 * out until ea2/xn6.c are restored. The original `pra` snapshot map is mapped
 * to the official Compose `mutableStateMapOf`.
 */
class li8(
    @JvmField val a: ye3,
    @JvmField val b: uq1,
    @JvmField val c: xn6,
) {
    @JvmField
    val d = mutableStateMapOf<String, Any?>()

    @JvmField
    val e: HashMap<String, Any?> = HashMap()

    @JvmField
    val f: HashMap<String, Any?> = HashMap()

    @JvmField
    val g: HashSet<String> = HashSet()

    @JvmField
    var h: Int = 0

    /** Original li8.a: start or remember the transcript merge for a call. */
    fun a(str: String) {
        val map = f
        if (map[str] != null) {
            g.add(str)
            return
        }
        map[str] = qce.f(a, null, null, a8(this, str, h, null, 10), 3)
    }

    /** Original li8.b: process cached and in-flight phone-call ids. */
    fun b() {
        val keys = pia.f(d.keys, f.keys)
        val iterator = keys.iterator()
        while (iterator.hasNext()) {
            a(iterator.next())
        }
    }
}
