package defpackage

class l34(
    @JvmField val a: String?,
    @JvmField val b: Boolean
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is l34) return false
        return this.a!!.equals(other.a) && this.b == other.b
    }

    override fun hashCode(): Int =
        java.lang.Boolean.hashCode(this.b) + (this.a!!.hashCode() * 31)

    override fun toString(): String =
        "DictationTranscript(text=${this.a}, complete=${this.b})"

    companion object {
        @JvmField val c = l34("", false)
    }
}
