package defpackage

class mz1(@JvmField val a: sm2?) : rz1 {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        return other is mz1 && this.a!!.equals(other.a)
    }

    override fun hashCode(): Int = this.a!!.hashCode()

    override fun toString(): String = "AssistantPartial(item=${this.a})"
}
