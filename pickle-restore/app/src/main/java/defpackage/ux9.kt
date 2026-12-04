package defpackage

// Original ux9.java.
class ux9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ux9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "PhoneRegionPicker(selected=$b)"
}
