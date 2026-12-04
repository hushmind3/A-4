package defpackage

class pz1(@JvmField val a: Boolean) : rz1 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is pz1 && this.a == other.a
    }

    override fun hashCode(): Int = java.lang.Boolean.hashCode(this.a)

    override fun toString(): String = "Pending(on=${this.a})"
}
