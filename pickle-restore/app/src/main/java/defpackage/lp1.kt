package defpackage

/**
 * Original: src/sources/defpackage/lp1.java (classes2.dex) and
 * apktool/smali_classes2/lp1.smali.
 *
 * Tone-mix pair used by g5d.c: lightness mix plus chroma scale.
 * The original class writes equals/hashCode/toString by hand; the Double
 * comparison and hash formulas are kept 1:1.
 */
class lp1(@JvmField val a: Double, @JvmField val b: Double) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is lp1) return false
        return a.compareTo(other.a) == 0 && b.compareTo(other.b) == 0
    }

    override fun hashCode(): Int = b.hashCode() + (a.hashCode() * 31)

    override fun toString(): String = "ToneMix(lightnessMix=$a, chromaScale=$b)"
}
