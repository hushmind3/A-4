package defpackage

// Exact singleton contract from src/sources/defpackage/xfa.java.
class xfa : gga {
    companion object { @JvmField val a = xfa() }
    override fun equals(other: Any?): Boolean = this === other || other is xfa
    override fun hashCode(): Int = -2029736085
    override fun toString(): String = "RoomRemoved"
}
