package defpackage
class q14(@JvmField val a: h24?) : t14 {
    override fun equals(other: Any?): Boolean = this === other || (other is q14 && a!!.equals(other.a))
    override fun hashCode(): Int = a!!.hashCode()
    override fun toString(): String = "Granted(grant=$a)"
}
