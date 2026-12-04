package defpackage

class dy2(@JvmField val a: qy2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is dy2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "Segments(value=$a)"
}
