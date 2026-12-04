package defpackage

class sf8(@JvmField val a: String) : wf8() {
    override fun equals(other: Any?): Boolean = this === other || (other is sf8 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Key(name=$a)"
}
