package defpackage

/**
 * Telecom session attachment lifecycle states.
 */
public enum class le0 {
    NONE,
    PENDING,
    ATTACHED,
    FAILED,
    ENDED;

    public companion object {
        @JvmField
        public val a: le0 = NONE

        @JvmField
        public val b: le0 = PENDING

        @JvmField
        public val c: le0 = ATTACHED

        @JvmField
        public val d: le0 = FAILED

        @JvmField
        public val e: le0 = ENDED
    }
}
