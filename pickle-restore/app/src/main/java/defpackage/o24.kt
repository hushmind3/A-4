package defpackage

class o24(
    @JvmField val a: String?,
    @JvmField val b: Boolean
) : u24 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is o24) return false
        return this.a!!.equals(other.a) && this.b == other.b
    }

    override fun hashCode(): Int =
        java.lang.Boolean.hashCode(this.b) + (this.a!!.hashCode() * 31)

    override fun toString(): String = "Failure(reason=${this.a}, retryable=${this.b})"
}
