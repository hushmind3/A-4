package defpackage

class ad9(@JvmField val a: Double, @JvmField val b: Double, @JvmField val c: Double, @JvmField val d: Double) {
    override fun equals(other: Any?): Boolean = this === other || (other is ad9 && java.lang.Double.compare(a, other.a) == 0 && java.lang.Double.compare(b, other.b) == 0 && java.lang.Double.compare(c, other.c) == 0 && java.lang.Double.compare(d, other.d) == 0)
    override fun hashCode(): Int = (((a.hashCode()) * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()
    override fun toString(): String = "CornerRadii(topLeading=$a, bottomLeading=$b, bottomTrailing=$c, topTrailing=$d)"
}
