package defpackage

class job(@JvmField val a: hob, @JvmField val b: Double, @JvmField val c: Double, @JvmField val d: Double, @JvmField val e: Double) {
    override fun equals(other: Any?) = this === other || (other is job && a == other.a && java.lang.Double.compare(b,other.b) == 0 && java.lang.Double.compare(c,other.c) == 0 && java.lang.Double.compare(d,other.d) == 0 && java.lang.Double.compare(e,other.e) == 0)
    override fun hashCode(): Int = ((((a.hashCode()) * 31 + b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()
    override fun toString() = "ShadowLayer(color=$a, radius=$b, x=$c, y=$d, spread=$e)"
}
