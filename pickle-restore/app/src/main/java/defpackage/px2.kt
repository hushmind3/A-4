package defpackage

class px2(@JvmField val a: qw2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is px2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Expression(value=$a)"
}
