package defpackage

class tv2(@JvmField val a: hob) {
    override fun equals(other: Any?): Boolean = this === other || (other is tv2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledColor(color=$a)"
}
