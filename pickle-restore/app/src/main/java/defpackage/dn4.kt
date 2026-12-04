package defpackage
class dn4(@JvmField val a: String) : en4 {
    override fun getId(): String = "screen:$a"
    override fun equals(other: Any?): Boolean = this === other || (other is dn4 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Screen(route=$a)"
}
