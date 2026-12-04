package defpackage

class nx2(@JvmField val a: zv2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is nx2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "DataRef(value=$a)"
}
