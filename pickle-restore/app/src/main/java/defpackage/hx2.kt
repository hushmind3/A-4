package defpackage

/** Action-list style attribute, original hx2.java. */
class hx2(@JvmField val a: ArrayList<*>) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is hx2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Actions(value=$a)"
}
