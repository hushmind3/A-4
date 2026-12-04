package defpackage

class wy2(@JvmField val a: String) {
    override fun equals(other: Any?): Boolean = this === other || (other is wy2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledWritePath(path=$a)"
}
