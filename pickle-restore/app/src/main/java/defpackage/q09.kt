package defpackage

/** Original singleton TransportFailure purchase result (q09.java / Smali). */
class q09 : r09 {
    companion object { @JvmField val a = q09() }

    override fun equals(other: Any?): Boolean =
        this === other || other is q09

    override fun hashCode(): Int = -1316973596

    override fun toString(): String = "TransportFailure"
}
