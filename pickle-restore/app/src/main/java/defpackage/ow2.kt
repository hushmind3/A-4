package defpackage

class ow2(@JvmField val a: qw2) : qw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ow2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Not(operand=$a)"
}
