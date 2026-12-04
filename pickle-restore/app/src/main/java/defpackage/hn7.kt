package defpackage

class hn7(@JvmField val c: Double, @JvmField val d: Double, @JvmField val e: Double) : aue() {
    override fun equals(other: Any?) = this === other || (other is hn7 && java.lang.Double.compare(c,other.c) == 0 && java.lang.Double.compare(d,other.d) == 0 && java.lang.Double.compare(e,other.e) == 0)
    override fun hashCode(): Int = ((c.hashCode()) * 31 + d.hashCode()) * 31 + e.hashCode()
    override fun toString() = "Spring(response=$c, damping=$d, blendDuration=$e)"
}
