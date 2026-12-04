package defpackage

/** Rejected purchase verification result (p09.java / p09.smali). */
class p09(code: String?) : r09 {
    @JvmField val a: String = code!!

    override fun equals(other: Any?): Boolean =
        this === other || (other is p09 && a == other.a)

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = "Rejected(code=$a)"
}
