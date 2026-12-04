package defpackage

data class wea(@JvmField val a: Boolean) : kfa {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "ConnectRoom(reconnect=" + a + ")"
}
