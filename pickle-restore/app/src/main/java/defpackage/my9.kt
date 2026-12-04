package defpackage

// Original my9.java.
class my9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is my9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "UserProfile(userId=$b)"
}
