package defpackage

class ww2(@JvmField val a: jn7) {
    override fun equals(other: Any?): Boolean = this === other || (other is ww2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "CompiledMotionRef(curve=$a)"
}
