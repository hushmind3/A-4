package defpackage

class lw2(@JvmField val a: String) : mw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is lw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Text(text=$a)"
}
