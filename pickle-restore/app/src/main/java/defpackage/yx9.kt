package defpackage

// Original yx9.java.
class yx9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is yx9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "ProfileLinks(userId=$b)"
}
