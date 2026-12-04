package defpackage

class kx2(@JvmField val a: tv2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is kx2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "Color(value=$a)"
}
