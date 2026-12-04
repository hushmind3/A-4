package defpackage

import androidx.compose.runtime.internal.ComposableLambda as p03

/**
 * src/sources/defpackage/gy5.java: host wiring with original ten-field constructor
 * and R8 default bit-mask constructor. No extra synthetic copy API.
 */
class gy5(
    @JvmField val a: q75?,
    @JvmField val b: ((Any?) -> Any?)?,
    @JvmField val c: ((Any?) -> Any?)?,
    @JvmField val d: ((Any?) -> Any?)?,
    @JvmField val e: Map<String, Any?>,
    @JvmField val f: aq5?,
    @JvmField val g: q75?,
    @JvmField val h: ((Any?) -> Any?)?,
    @JvmField val i: ((Any?) -> Any?)?,
    @JvmField val j: ((Any?, Any?, androidx.compose.runtime.Composer, Int) -> Any?)?
) {
    // Matches gy5(q75,b34,Function1,q19,Map,aq5,q75,Function1,Function1,p03,int).
    constructor(
        a: q75?, b: ((Any?) -> Any?)?, c: ((Any?) -> Any?)?, d: ((Any?) -> Any?)?,
        e: Map<String, Any?>?, f: aq5?, g: q75?,
        h: ((Any?) -> Any?)?, i: ((Any?) -> Any?)?, j: p03?, mask: Int
    ): this(
        if (mask and 1 != 0) null else a,
        if (mask and 2 != 0) null else b,
        if (mask and 4 != 0) null else c,
        if (mask and 8 != 0) null else d,
        if (mask and 16 != 0) emptyMap() else requireNotNull(e),
        if (mask and 32 != 0) null else f,
        if (mask and 64 != 0) null else g,
        if (mask and 128 != 0) null else h,
        if (mask and 256 != 0) null else i,
        if (mask and 512 != 0) null else j
    )

    fun a(value: Any?, name: String): gy5 {
        val next: Map<String, Any?> = if (e.isEmpty()) mapOf(name to value)
            else LinkedHashMap(e).apply { put(name, value) }
        return gy5(a, b, c, d, next, f, g, h, i, j)
    }
}
