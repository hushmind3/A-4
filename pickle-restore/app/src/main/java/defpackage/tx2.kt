package defpackage

class tx2(@JvmField val a: vw2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is tx2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "MenuRows(value=$a)"
}
