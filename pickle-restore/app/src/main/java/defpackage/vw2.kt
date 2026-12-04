package defpackage

class vw2(@JvmField val a: ArrayList<uw2>) {
    override fun equals(other: Any?): Boolean = this === other || (other is vw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledMenuRows(rows=$a)"
}
