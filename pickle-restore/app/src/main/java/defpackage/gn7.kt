package defpackage

class gn7(@JvmField val c: Double, @JvmField val d: Double, @JvmField val e: Double, @JvmField val f: Double) : aue() {
    override fun equals(other: Any?) = this === other || (other is gn7 && java.lang.Double.compare(c,other.c) == 0 && java.lang.Double.compare(d,other.d) == 0 && java.lang.Double.compare(e,other.e) == 0 && java.lang.Double.compare(f,other.f) == 0)
    override fun hashCode(): Int = (((c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()) * 31 + f.hashCode()
    override fun toString() = "InterpolatingSpring(mass=$c, stiffness=$d, damping=$e, initialVelocity=$f)"
}
