package defpackage

/**
 * Phone conversation line rendered after server lines and live transcript lines are merged.
 */
public final class na2 {
    @JvmField
    public val a: String

    @JvmField
    public val b: Boolean

    @JvmField
    public val c: String?

    @JvmField
    public val d: String?

    @JvmField
    public val e: Boolean

    @JvmField
    public val f: Boolean

    public constructor(
        str: String,
        z: Boolean,
        str2: String?,
        str3: String?,
        z2: Boolean,
        z3: Boolean,
    ) {
        this.a = str
        this.b = z
        this.c = str2
        this.d = str3
        this.e = z2
        this.f = z3
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is na2) {
            return false
        }
        return this.a == other.a &&
            this.b == other.b &&
            this.c!!.equals(other.c) &&
            this.d!!.equals(other.d) &&
            this.e == other.e &&
            this.f == other.f
    }

    override fun hashCode(): Int {
        var result = this.a.hashCode() * 31
        result = (if (this.b) 1231 else 1237) + result
        result *= 31
        result = (this.c!!.hashCode() + result) * 31
        result = (this.d!!.hashCode() + result) * 31
        result = (if (this.e) 1231 else 1237) + result
        result *= 31
        return (if (this.f) 1231 else 1237) + result
    }

    override fun toString(): String =
        "ChatPhoneCallLine(id=$a, mine=$b, text=$c, keys=$d, joinsPrevious=$e, joinsNext=$f)"
}
