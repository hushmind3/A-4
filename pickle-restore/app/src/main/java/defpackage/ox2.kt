package defpackage

class ox2(@JvmField val a: bw2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is ox2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "Destinations(value=$a)"
}
