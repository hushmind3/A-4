package defpackage

class bw2(@JvmField val a: LinkedHashMap<String, aw2>) {
    override fun equals(other: Any?): Boolean = this === other || (other is bw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledDestinations(destinations=$a)"
}
