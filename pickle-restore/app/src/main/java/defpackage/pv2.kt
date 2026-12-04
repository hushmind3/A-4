package defpackage

class pv2(@JvmField val a: Boolean) : qv2() {
    override fun equals(other: Any?): Boolean = this === other || (other is pv2 && a == other.a)
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "Literal(value=$a)"
}
