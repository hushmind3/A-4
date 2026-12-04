package defpackage

/**
 * Original: src/sources/defpackage/el5.java (classes2.dex) and
 * apktool/smali_classes2/el5.smali.
 *
 * Desired portrait descriptor: widget/home snapshot plus the identity string
 * that names the generated portrait. The constructor null-checks the snapshot
 * (Kotlin non-null parameter keeps the same NPE contract).
 */
class el5(@JvmField val a: jl5, @JvmField val b: String) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is el5) return false
        return a == other.a && b == other.b
    }

    override fun hashCode(): Int = b.hashCode() + (a.hashCode() * 31)

    override fun toString(): String = "Desired(snapshot=$a, portraitIdentity=$b)"
}
