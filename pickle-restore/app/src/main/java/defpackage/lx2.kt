package defpackage

class lx2(@JvmField val a: tre?) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is lx2 && a!!.equals(other.a))
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "ColorOrExpression(value=$a)"
}
