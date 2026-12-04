package defpackage

/** Original accepted plan verification result (crb.java / Smali). */
class crb(@JvmField val a: String?, @JvmField val b: Int) : frb {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is crb) return false
        return a!!.equals(other.a) && b == other.b
    }

    override fun hashCode(): Int = a!!.hashCode() * 31 + b

    override fun toString(): String = "Accepted(plan=$a, rank=$b)"
}
