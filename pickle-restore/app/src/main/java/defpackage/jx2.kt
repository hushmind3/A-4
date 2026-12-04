package defpackage

class jx2(@JvmField val a: Boolean) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is jx2 && a == other.a)
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "Bool(value=$a)"
}
