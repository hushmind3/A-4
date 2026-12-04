package defpackage

class rx2(@JvmField val a: xre) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is rx2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "ExpressionNumber(value=$a)"
}
