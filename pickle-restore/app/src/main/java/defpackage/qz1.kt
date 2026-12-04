package defpackage

class qz1(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: Double,
    @JvmField val d: List<*>?,
    @JvmField val e: List<*>?,
    @JvmField val f: String?,
    @JvmField val g: gf2?
) : rz1 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is qz1) return false
        return this.a!!.equals(other.a) &&
            this.b!!.equals(other.b) &&
            java.lang.Double.compare(this.c, other.c) == 0 &&
            this.d!!.equals(other.d) &&
            this.e!!.equals(other.e) &&
            java.util.Objects.equals(this.f, other.f) &&
            java.util.Objects.equals(this.g, other.g)
    }

    override fun hashCode(): Int {
        var hash = (this.a!!.hashCode() * 31 + this.b!!.hashCode()) * 31
        hash = (hash + java.lang.Double.hashCode(this.c)) * 31
        hash = (hash + this.d!!.hashCode()) * 31
        hash = (hash + this.e!!.hashCode()) * 31
        hash = (hash + (this.f?.hashCode() ?: 0)) * 31
        return hash + (this.g?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "User(id=${this.a}, text=${this.b}, at=${this.c}, attachments=${this.d}, files=${this.e}, channel=${this.f}, replyTo=${this.g})"
}
