package defpackage

class ey2(@JvmField val a: sy2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ey2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "Template(value=$a)"
}
