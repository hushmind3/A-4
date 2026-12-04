package defpackage

class rf8(@JvmField val a: Long) : wf8() {
    override fun equals(other: Any?): Boolean = this === other || (other is rf8 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Index(index=$a)"
}
