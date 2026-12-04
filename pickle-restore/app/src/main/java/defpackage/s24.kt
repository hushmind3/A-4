package defpackage

class s24(@JvmField val a: String?) : u24 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is s24 && this.a!!.equals(other.a)
    }

    override fun hashCode(): Int = this.a!!.hashCode()

    override fun toString(): String = "Interim(text=${this.a})"
}
