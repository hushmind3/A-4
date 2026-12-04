package defpackage

class wx2(@JvmField val a: yw2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is wx2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Node(value=$a)"
}
