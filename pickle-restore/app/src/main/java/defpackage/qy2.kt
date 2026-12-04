package defpackage

class qy2(@JvmField val a: ArrayList<*>) {
    override fun equals(other: Any?): Boolean = this === other || (other is qy2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledSegments(segments=$a)"
}
