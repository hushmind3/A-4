package defpackage

class sw2(@JvmField val a: hob, @JvmField val b: Double) {
    override fun equals(other: Any?): Boolean = this === other || (other is sw2 && a == other.a && java.lang.Double.compare(b, other.b) == 0)
    override fun hashCode(): Int = (a.hashCode()) * 31 + b.hashCode()
    override fun toString(): String = "Stop(color=$a, location=$b)"
}
