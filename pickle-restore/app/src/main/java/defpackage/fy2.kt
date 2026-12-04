package defpackage

class fy2(@JvmField val a: String) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is fy2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Text(value=$a)"
}
