package defpackage

// Source: src/sources/defpackage/rg9.java
class rg9(
    @JvmField val a: p44?,
    @JvmField val b: Int,
    @JvmField val c: String?
) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is rg9 && a === other.a && b == other.b && c!!.equals(other.c))

    override fun hashCode(): Int = ((a?.hashCode() ?: 0) * 31 + b) * 31 + c!!.hashCode()

    override fun toString(): String = "DisconnectObservation(reason=$a, seq=$b, sessionId=$c)"
}
