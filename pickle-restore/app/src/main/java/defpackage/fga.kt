package defpackage

// Exact singleton contract from src/sources/defpackage/fga.java.
class fga : gga {
    companion object { @JvmField val a = fga() }
    override fun equals(other: Any?): Boolean = this === other || other is fga
    override fun hashCode(): Int = -1996297341
    override fun toString(): String = "UserRetry"
}
