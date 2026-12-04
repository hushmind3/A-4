package defpackage

class zv2(@JvmField val a: qw2) {
    override fun equals(other: Any?): Boolean = this === other || (other is zv2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledDataRef(path=$a)"
}
