package defpackage

/** Original rejected plan verification result (drb.java / Smali). */
class drb(code: String?) : frb {
    @JvmField val a: String = code!!

    override fun equals(other: Any?): Boolean =
        this === other || (other is drb && a == other.a)

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = "Rejected(code=$a)"
}
