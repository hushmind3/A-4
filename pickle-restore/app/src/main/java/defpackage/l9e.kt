package defpackage

import android.content.Context

/**
 * Original src/sources/defpackage/l9e.java (smali: l9e.smali).
 *
 * The original class is an R8 lambda group: it implements the merged
 * interfaces hg0/sj1/g03/yd9/dq8/xk7/zm6/c41/j18/ub3/tz8/km4/et4 and carries
 * their bodies (Compose, crypto, drawing, executor and asset-reader lambdas
 * from other modules). Those bodies are not app-owned and are omitted.
 *
 * The app-owned part is the JAUM renderer singleton factory reached through
 * v56.B (v56->B:l9e) as v56.B.o(context), plus the original static singleton
 * fields. o() installs the pickle/jaum asset reader into i56.b/p46.d/p36.e
 * with the original null checks, constructs v56 once and caches it in v56.C
 * under a double-checked monitor on this instance.
 *
 * Omitted members and reasons:
 * - a/b/c/d/f/g/h/i/j/k/m/n/p/q/r/t: R8-merged interface lambdas, not
 *   app-owned and without an active restored call site.
 * - static l(i94, ArrayList): app-owned drawing helper, but its sole types
 *   i94/xia/zl3/zj are still unrestored and no active caller exists.
 * - y1: needs tfc, an unrestored empty R8-synthetic class (tfc.smali
 *   declares no members); no active caller reads l9e.y1.
 */
open class l9e {
    fun o(context: Context): v56 {
        val cached = v56.C
        if (cached != null) {
            return cached
        }
        synchronized(this) {
            val current = v56.C
            if (current != null) {
                return current
            }
            // Original cg4 case 12: read "pickle/jaum/" + name from the assets
            // captured at installation time; close the stream on both paths.
            val source = context.applicationContext.assets
            val reader: (String) -> ByteArray = { name ->
                source.open("pickle/jaum/" + name).use { stream -> stream.readBytes() }
            }
            if (i56.b == null) {
                i56.b = reader
            }
            if (p46.d == null) {
                p46.d = reader
            }
            if (p36.e == null) {
                p36.e = reader
            }
            val assets = context.applicationContext.assets
            val created = v56(assets)
            v56.C = created
            return created
        }
    }

    companion object {
        @JvmField
        val a: l9e = l9e()

        @JvmField
        val b: l9e = l9e()

        @JvmField
        val c: l9e = l9e()

        @JvmField
        val d: l9e = l9e()

        @JvmField
        val e: l9e = l9e()

        @JvmField
        val f: l9e = l9e()

        @JvmField
        val g: Any = Any()

        @JvmField
        val X: l9e = l9e()

        @JvmField
        val Y: l9e = l9e()

        @JvmField
        val Z: l9e = l9e()
    }
}
