package defpackage

/**
 * Shared Android telecom events emitted by both Telecom V2 and legacy callbacks.
 */
public enum class d81 {
    NEW,
    DIALING,
    RINGING,
    ACTIVE,
    INACTIVE,
    DISCONNECTED,
    GLOBAL_MUTED,
    GLOBAL_UNMUTE;

    public companion object {
        @JvmField
        public val a: d81 = DIALING

        @JvmField
        public val b: d81 = ACTIVE

        @JvmField
        public val c: d81 = INACTIVE

        @JvmField
        public val d: d81 = DISCONNECTED

        @JvmField
        public val e: d81 = GLOBAL_MUTED

        @JvmField
        public val f: d81 = GLOBAL_UNMUTE
    }
}
