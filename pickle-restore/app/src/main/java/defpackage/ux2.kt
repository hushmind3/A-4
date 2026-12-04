package defpackage

class ux2(@JvmField val a: ww2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ux2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "MotionRef(value=$a)"
}
