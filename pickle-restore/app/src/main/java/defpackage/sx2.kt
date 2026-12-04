package defpackage

class sx2(@JvmField val a: rw2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is sx2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Format(value=$a)"
}
