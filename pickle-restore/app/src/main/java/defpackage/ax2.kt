package defpackage

class ax2(@JvmField val a: Double) : xre() {
    override fun equals(other: Any?): Boolean = this === other || (other is ax2 && java.lang.Double.compare(a, other.a) == 0)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Literal(value=$a)"
}
