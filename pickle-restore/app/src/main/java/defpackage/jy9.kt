package defpackage

// Original jy9.java.
class jy9(@JvmField val b: String, @JvmField val c: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is jy9 && b == other.b && c == other.c)
    override fun hashCode(): Int = (b.hashCode()) * 31 + c.hashCode()
    override fun toString(): String = "SocialLinkEdit(kind=$b, label=$c)"
}
