package defpackage

class qf8(@JvmField val a: qw2) : wf8() {
    override fun equals(other: Any?): Boolean = this === other || (other is qf8 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Dynamic(expression=$a)"
}
