package defpackage

// Original rw9.java.
class rw9(@JvmField val b: String?) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is rw9 && b == other.b)
    override fun hashCode(): Int = (b?.hashCode() ?: 0)
    override fun toString(): String = "Bubbles(day=$b)"
}
