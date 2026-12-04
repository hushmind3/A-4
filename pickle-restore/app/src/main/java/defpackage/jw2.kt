package defpackage

class jw2(@JvmField val a: ArrayList<mw2>) : qw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is jw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Interpolation(parts=$a)"
}
