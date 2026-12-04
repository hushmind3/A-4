package defpackage

/** Original kn2.java: reaction variant in chat sync envelope. */
class kn2(@JvmField val a: ao2) : ln2 {
    override fun equals(other: Any?): Boolean = this === other || (other is kn2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString() = "Reaction(reaction=$a)"
}
