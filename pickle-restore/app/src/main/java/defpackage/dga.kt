package defpackage

// Exact singleton contract from src/sources/defpackage/dga.java.
class dga : gga {
    companion object { @JvmField val a = dga() }
    override fun equals(other: Any?): Boolean = this === other || other is dga
    override fun hashCode(): Int = -1632090605
    override fun toString(): String = "TransportDead"
}
