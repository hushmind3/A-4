package defpackage
class dw2 : gw2 {
    override fun equals(other: Any?): Boolean = this === other || other is dw2
    override fun hashCode(): Int = 837463828
    override fun toString(): String = "Absent"
    companion object { @JvmField val a = dw2() }
}
