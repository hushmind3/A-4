package defpackage

/**
 * Final phone transcript segment carried into call-line merging.
 */
public final class yi8 {
    @JvmField
    public val a: Boolean

    @JvmField
    public val b: String?

    @JvmField
    public val c: String?

    public constructor(z: Boolean, str: String?, str2: String?) {
        this.a = z
        this.b = str
        this.c = str2
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is yi8) {
            return false
        }
        return this.a == other.a &&
            this.b!!.equals(other.b) &&
            this.c!!.equals(other.c)
    }

    override fun hashCode(): Int {
        val start = (if (this.a) 1231 else 1237) * 31
        val withText = (this.b!!.hashCode() + start) * 31
        return this.c!!.hashCode() + withText
    }

    override fun toString(): String =
        "Final(mine=$a, text=$b, keys=$c)"
}
