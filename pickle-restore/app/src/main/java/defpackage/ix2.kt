package defpackage

class ix2(@JvmField val a: nv2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ix2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "AssetName(value=$a)"
}
