package defpackage

class oz1(
    @JvmField val a: Int,
    @JvmField val b: String?
) : rz1 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is oz1) return false
        return this.a == other.a && this.b!!.equals(other.b)
    }

    override fun hashCode(): Int = this.b!!.hashCode() + (java.lang.Integer.hashCode(this.a) * 31)

    override fun toString(): String = "Delta(seg=${this.a}, text=${this.b})"
}
