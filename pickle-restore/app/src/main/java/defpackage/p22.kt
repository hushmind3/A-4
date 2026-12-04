package defpackage

class p22(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: Int?,
    @JvmField val d: ln2?,
    @JvmField val e: Int?
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is p22) return false
        return this.a!!.equals(other.a) &&
            java.util.Objects.equals(this.b, other.b) &&
            java.util.Objects.equals(this.c, other.c) &&
            java.util.Objects.equals(this.d, other.d) &&
            java.util.Objects.equals(this.e, other.e)
    }

    override fun hashCode(): Int {
        val first = this.a!!.hashCode() * 31
        val second = (first + (this.b?.hashCode() ?: 0)) * 31
        val third = (second + (this.c?.hashCode() ?: 0)) * 31
        val fourth = (third + (this.d?.hashCode() ?: 0)) * 31
        return fourth + (this.e?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "ChatLiveMessage(kind=${this.a}, channel=${this.b}, seq=${this.c}, element=${this.d}, prevSeq=${this.e})"
}
