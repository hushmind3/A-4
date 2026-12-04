package defpackage

class vx2(@JvmField val a: xw2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is vx2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "NavLanding(value=$a)"
}
