package defpackage

class nv2(@JvmField val a: sy2) {
    override fun equals(other: Any?): Boolean = this === other || (other is nv2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "CompiledAssetName(template=$a)"
}
