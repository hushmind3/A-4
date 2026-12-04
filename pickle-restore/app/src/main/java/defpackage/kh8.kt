package defpackage

class kh8(
    @JvmField val a: Boolean,
    @JvmField val b: Boolean
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is kh8) return false
        return this.a == other.a && this.b == other.b
    }

    override fun hashCode(): Int =
        java.lang.Boolean.hashCode(this.b) + (java.lang.Boolean.hashCode(this.a) * 31)

    override fun toString(): String =
        "PermissionOutcome(granted=${this.a}, prompted=${this.b})"
}
