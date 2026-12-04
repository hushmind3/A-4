package defpackage

class xx2(@JvmField val a: Double) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is xx2 && java.lang.Double.compare(a, other.a) == 0)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Number(value=$a)"
}
