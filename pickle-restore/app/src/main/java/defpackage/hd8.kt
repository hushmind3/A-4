package defpackage

enum class hd8 {
    AGENT, STANDARD, INGRESS, EGRESS, SIP, CONNECTOR, BRIDGE, UNKNOWN;

    companion object {
        @JvmField val b = AGENT
        @JvmField val c = STANDARD
        @JvmField val d = INGRESS
        @JvmField val e = EGRESS
        @JvmField val f = SIP
        @JvmField val g = CONNECTOR
        @JvmField val X = BRIDGE
        @JvmField val Y = UNKNOWN
        @JvmField val Z = values()
        @JvmField val a = fu6(4)
    }
}
