package defpackage

class kw2(@JvmField val a: qw2) : mw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is kw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Expression(expression=$a)"
}
