package defpackage

data class a93(@JvmField val a: Boolean, @JvmField val b: String?, @JvmField val c: String?, @JvmField val d: Int?) {
    companion object { @JvmField val e = a93(false, null, null, null) }
    override fun hashCode(): Int = (((java.lang.Boolean.hashCode(a) * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0))
    override fun toString(): String = "ConnectionsOauthOutcome(connected=$a, errorCode=$b, connectionId=$c, reward=$d)"
}
