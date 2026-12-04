package defpackage

class t24(@JvmField val a: Int) : u24 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is t24 && this.a == other.a
    }

    override fun hashCode(): Int = java.lang.Integer.hashCode(this.a)

    override fun toString(): String = "ProcessedAudio(throughMs=${this.a})"
}
