package defpackage

// Original nx9.java.
class nx9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is nx9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "HandoffResult(name=$b)"
}
