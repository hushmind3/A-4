package defpackage

class ov2(@JvmField val a: qw2) : qv2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ov2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Expression(expression=$a)"
}
