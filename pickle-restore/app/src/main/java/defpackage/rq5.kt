package defpackage

import android.graphics.Bitmap
import java.lang.ref.WeakReference
import java.util.LinkedHashMap

/**
 * Original: src/sources/defpackage/rq5.java (classes2.dex) and
 * apktool/smali_classes2/rq5.smali.
 *
 * Bitmap LruCache with a strong tier [c] and a weak tier [d]. [b] is the
 * keep-filter installed by oa9 (`{ key -> activeKeys.contains(key.a) }`).
 *
 * The original R8 lambdas map to Kotlin stdlib calls:
 *   tw3 case 28 -> default filter { false }
 *   tw3 case 29 -> entry.value.a.get() == null, used by removeAll (et2.y)
 *   e25 case 23 -> value.c ascending comparator
 */
class rq5(@JvmField val a: Int) {
    @JvmField
    var b: (Any?) -> Boolean = { false }

    @JvmField
    val c: LinkedHashMap<Any, pq5> = LinkedHashMap()

    @JvmField
    val d: LinkedHashMap<Any, qq5> = LinkedHashMap()

    @JvmField
    var e: Int = 0

    @JvmField
    var f: Long = 0

    /** Original a: insert, purge dead weak entries, evict oldest until under budget. */
    fun a(bitmap: Bitmap, obj: Any, i: Int) {
        f += 1
        val entry = pq5(bitmap, i, f)
        c[obj] = entry
        e += i
        d.entries.removeAll { it.value.a.get() == null }
        if (e <= a) return
        val candidates = c.entries.filter { it.key != obj && !b.invoke(it.key) }
        for ((key, value) in candidates.sortedBy { it.value.c }) {
            c.remove(key)
            e -= value.b
            d[key] = qq5(WeakReference(value.a), value.b)
            if (e <= a) return
        }
    }

    /** Original b: strong hit refreshes the stamp; weak hit is promoted. */
    fun b(obj: Any): Bitmap? {
        val strong = c[obj]
        if (strong != null) {
            f += 1
            strong.c = f
            return strong.a
        }
        val weak = d.remove(obj) ?: return null
        val bitmap = weak.a.get() ?: return null
        a(bitmap, obj, weak.b)
        return bitmap
    }

    /** Original c: replace an existing key. */
    fun c(bitmap: Bitmap, obj: Any, i: Int) {
        e(obj)
        a(bitmap, obj, i)
    }

    /** Original d: exists in either tier. */
    fun d(obj: Any): Boolean {
        if (c.containsKey(obj)) return true
        return d[obj]?.a?.get() != null
    }

    /** Original e: remove from both tiers. */
    fun e(obj: Any) {
        val entry = c.remove(obj)
        if (entry != null) e -= entry.b
        d.remove(obj)
    }

    /** Original f: clear both tiers. */
    fun f() {
        c.clear()
        d.clear()
        e = 0
    }
}

/**
 * Original: src/sources/defpackage/pq5.java (classes2.dex).
 * Strong-tier bitmap, measured size and access generation. Declared in this
 * file because rq5 is its only consumer.
 */
class pq5(
    @JvmField val a: Bitmap,
    @JvmField val b: Int,
    @JvmField var c: Long,
)

/**
 * Original: src/sources/defpackage/qq5.java (classes2.dex).
 * Weak-tier bitmap reference and measured size. Declared in this file
 * because rq5 is its only consumer.
 */
class qq5(
    @JvmField val a: WeakReference<Bitmap>,
    @JvmField val b: Int,
)
