package defpackage

class kz1(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: Boolean
) : rz1 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is kz1) return false
        return java.util.Objects.equals(this.a, other.a) && java.util.Objects.equals(this.b, other.b) && this.c == other.c
    }

    override fun hashCode(): Int {
        val first = this.a?.hashCode() ?: 0
        val second = this.b?.hashCode() ?: 0
        return java.lang.Boolean.hashCode(this.c) + (((first * 31) + second) * 31)
    }

    override fun toString(): String = "Activity(state=${this.a}, label=${this.b}, typing=${this.c})"
}
