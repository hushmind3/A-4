package defpackage
class s14(@JvmField val a: String) : t14 {
    override fun equals(other: Any?): Boolean = this === other || (other is s14 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Verdict(code=$a)"
}
