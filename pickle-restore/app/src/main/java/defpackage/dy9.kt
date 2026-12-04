package defpackage

// Original dy9.java.
class dy9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is dy9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "ScheduledActionBrief(name=$b)"
}
