package defpackage

// Original lw9.java.
class lw9 : ry9 {
    override fun equals(other: Any?): Boolean = this === other || other is lw9
    override fun hashCode(): Int = -1539303778
    override fun toString(): String = "Appearance"
    companion object { @JvmField val b = lw9() }
}
