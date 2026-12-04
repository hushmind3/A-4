package defpackage

data class hfa(@JvmField val a: Boolean) : kfa {
    override fun hashCode(): Int = java.lang.Boolean.hashCode(a)
    override fun toString(): String = "RoomAdmitted(reconnect=" + a + ")"
}
