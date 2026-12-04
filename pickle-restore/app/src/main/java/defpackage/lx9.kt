package defpackage

// Original lx9.java.
class lx9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is lx9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "HandoffPlan(name=$b)"
}
