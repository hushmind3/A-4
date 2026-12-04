package defpackage

class w14(
    @JvmField val a: String,
    @JvmField val b: Boolean,
    @JvmField val c: Boolean
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is w14) return false
        return this.a == other.a && this.b == other.b && this.c == other.c
    }

    override fun hashCode(): Int =
        java.lang.Boolean.hashCode(this.c) + (this.a.hashCode() * 31 + java.lang.Boolean.hashCode(this.b)) * 31

    override fun toString(): String =
        "DictationLinkEnd(reason=${this.a}, retryable=${this.b}, clean=${this.c})"
}
