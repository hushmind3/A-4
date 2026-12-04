package defpackage

class cy2(@JvmField val a: ly2) : hy2() {
    override fun equals(other: Any?): Boolean = this === other || (other is cy2 && a == other.a)
    override fun hashCode(): Int = a.a.hashCode()
    override fun toString(): String = "Runs(value=$a)"
}
