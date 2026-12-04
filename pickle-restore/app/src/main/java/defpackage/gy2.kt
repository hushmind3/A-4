package defpackage

class gy2(@JvmField val a: wy2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is gy2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "WritePath(value=$a)"
}
