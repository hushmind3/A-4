package defpackage

/**
 * Kotlin restoration of the accepted message persistence result.
 * Source and branch18 snapshot SHA: c64d0b0811dd3c00cf3c4f0f6c00315cc1823fcf.
 */
class ul2(@JvmField val a: Int?, @JvmField val b: String?) : wl2 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is ul2 && a == other.a && b == other.b
    }

    override fun hashCode(): Int = (a?.hashCode() ?: 0) * 31 + (b?.hashCode() ?: 0)

    override fun toString(): String = "Accepted(seq=$a, channel=$b)"
}
