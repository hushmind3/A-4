package defpackage

class ly2(@JvmField val a: ArrayList<*>) {
    override fun equals(other: Any?): Boolean = this === other || (other is ly2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledRuns(elements=$a)"
}
