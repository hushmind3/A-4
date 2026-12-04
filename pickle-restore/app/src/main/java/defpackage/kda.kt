package defpackage

class kda(
    @JvmField val a: String?,
    @JvmField val b: String?
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is kda) return false
        return this.a!!.equals(other.a) && this.b!!.equals(other.b)
    }

    override fun hashCode(): Int = this.b!!.hashCode() + (this.a!!.hashCode() * 31)

    override fun toString(): String = "Frame(event=${this.a}, data=${this.b})"
}
