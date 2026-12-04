package defpackage

class pw2(@JvmField val a: ArrayList<wf8>) : qw2() {
    override fun equals(other: Any?): Boolean = this === other || (other is pw2 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Path(segments=$a)"
}
