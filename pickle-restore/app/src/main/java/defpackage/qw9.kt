package defpackage

// Original qw9.java.
class qw9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is qw9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "BubbleEdit(path=$b)"
}
