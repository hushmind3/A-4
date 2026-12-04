package defpackage

/** Accepted purchase verification result (o09.java / o09.smali). */
class o09(@JvmField val a: Boolean) : r09 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is o09 && a == other.a)

    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)

    override fun toString(): String = "Accepted(applied=$a)"
}
