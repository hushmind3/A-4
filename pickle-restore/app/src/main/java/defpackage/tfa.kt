package defpackage

// Exact singleton contract from src/sources/defpackage/tfa.java.
class tfa : gga {
    companion object { @JvmField val a = tfa() }
    override fun equals(other: Any?): Boolean = this === other || other is tfa
    override fun hashCode(): Int = -911211374
    override fun toString(): String = "RoomConnectFailed"
}
