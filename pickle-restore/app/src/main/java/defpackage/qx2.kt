package defpackage

class qx2(@JvmField val a: qv2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is qx2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "ExpressionBool(value=$a)"
}
