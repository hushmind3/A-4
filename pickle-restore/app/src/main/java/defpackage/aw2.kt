package defpackage

class aw2(@JvmField val a: ny2?, @JvmField val b: yw2, @JvmField val c: Boolean) {
    override fun equals(other: Any?): Boolean = this === other || (other is aw2 && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = (((a?.hashCode() ?: 0)) * 31 + b.hashCode()) * 31 + java.lang.Boolean.hashCode(c)
    override fun toString(): String = "CompiledDestination(data=$a, tree=$b, takesParams=$c)"
}
