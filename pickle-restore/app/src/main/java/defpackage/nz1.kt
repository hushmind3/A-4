package defpackage

class nz1(@JvmField val a: String?) : rz1 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is nz1 && this.a!!.equals(other.a)
    }

    override fun hashCode(): Int = this.a!!.hashCode()

    override fun toString(): String = "AssistantPartialRetracted(id=${this.a})"
}
