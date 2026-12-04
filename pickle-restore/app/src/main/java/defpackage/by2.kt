package defpackage

class by2(@JvmField val a: zre?) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is by2 && a!!.equals(other.a))
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "Press(value=$a)"
}
