package defpackage

class in7(@JvmField val c: Double, @JvmField val d: Double, @JvmField val e: Double, @JvmField val f: Double, @JvmField val g: Double) : aue() {
    override fun equals(other: Any?) = this === other || (other is in7 && java.lang.Double.compare(c,other.c) == 0 && java.lang.Double.compare(d,other.d) == 0 && java.lang.Double.compare(e,other.e) == 0 && java.lang.Double.compare(f,other.f) == 0 && java.lang.Double.compare(g,other.g) == 0)
    override fun hashCode(): Int = ((((c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()) * 31 + f.hashCode()) * 31 + g.hashCode()
    override fun toString() = "TimingCurve(c1x=$c, c1y=$d, c2x=$e, c2y=$f, duration=$g)"
}
