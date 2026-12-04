package defpackage

class a28(@JvmField val a: Double, @JvmField val b: Double) {
    override fun equals(other: Any?): Boolean = this === other || (other is a28 && java.lang.Double.compare(a, other.a) == 0 && java.lang.Double.compare(b, other.b) == 0)
    override fun hashCode(): Int = (a.hashCode()) * 31 + b.hashCode()
    override fun toString(): String = "Offset2(x=$a, y=$b)"
}
