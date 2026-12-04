package defpackage

class lga(@JvmField val a: rda) : uga {
    override fun equals(other: Any?) = this === other || (other is lga && a === other.a)
    override fun hashCode() = a.hashCode()
    override fun toString() = "Blocked(reason=$a)"
}
