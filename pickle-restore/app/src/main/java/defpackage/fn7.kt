package defpackage

class fn7(@JvmField val d: Double, @JvmField val c: String) : aue() {
    override fun equals(other: Any?) = this === other || (other is fn7 && c == other.c && java.lang.Double.compare(d,other.d) == 0)
    override fun hashCode(): Int = (c.hashCode()) * 31 + d.hashCode()
    override fun toString() = "Ease(kind=$c, duration=$d)"
}
