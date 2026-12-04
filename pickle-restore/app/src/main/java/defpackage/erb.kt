package defpackage

/** Original singleton TransportFailure plan result (erb.java / Smali). */
class erb : frb {
    companion object { @JvmField val a = erb() }

    override fun equals(other: Any?): Boolean =
        this === other || other is erb

    override fun hashCode(): Int = 36405277

    override fun toString(): String = "TransportFailure"
}
