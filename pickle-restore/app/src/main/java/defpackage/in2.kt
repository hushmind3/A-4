package defpackage

/** Original in2.java: card-state variant in chat sync envelope. */
class in2(@JvmField val a: hn2) : ln2 {
    override fun equals(other: Any?): Boolean = this === other || (other is in2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString() = "CardState(state=$a)"
}
