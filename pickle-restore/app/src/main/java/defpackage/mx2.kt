package defpackage

class mx2(@JvmField val a: vre?) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is mx2 && a!!.equals(other.a))
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "ColorOrGradient(value=$a)"
}
