package defpackage

// Exact singleton contract from src/sources/defpackage/bga.java.
class bga : gga {
    companion object { @JvmField val a = bga() }
    override fun equals(other: Any?): Boolean = this === other || other is bga
    override fun hashCode(): Int = 389575260
    override fun toString(): String = "Stop"
}
