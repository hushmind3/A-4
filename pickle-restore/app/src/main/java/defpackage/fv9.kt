package defpackage
class fv9(@JvmField val a: ry9) : gv9 {
    override fun equals(other: Any?): Boolean = this === other || (other is fv9 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Route(route=$a)"
}
