package defpackage

class p24(startMs: Int?, endMs: Int?, text: String?) : u24 {
    @JvmField val a: String? = text
    @JvmField val b: Int? = startMs
    @JvmField val c: Int? = endMs

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is p24) return false
        return this.a!!.equals(other.a) &&
            (this.b == other.b) &&
            (this.c == other.c)
    }

    override fun hashCode(): Int {
        val first = this.a!!.hashCode() * 31
        val second = (first + (this.b?.hashCode() ?: 0)) * 31
        return second + (this.c?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "Final(text=${this.a}, startMs=${this.b}, endMs=${this.c})"
}
