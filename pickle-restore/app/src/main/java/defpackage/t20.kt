package defpackage

// Original AppWindowSystemBars fields and Float64 comparison contract.
class t20(@JvmField val a: Double, @JvmField val b: Double) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is t20 &&
            java.lang.Double.compare(a, other.a) == 0 &&
            java.lang.Double.compare(b, other.b) == 0)
    override fun hashCode(): Int =
        java.lang.Double.hashCode(a) * 31 + java.lang.Double.hashCode(b)
    override fun toString(): String = "AppWindowSystemBars(top=$a, bottom=$b)"
}
