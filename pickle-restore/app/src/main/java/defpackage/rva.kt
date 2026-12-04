package defpackage

/**
 * Social snapshot scope names and their server wire values.
 */
public enum class rva(
    @JvmField
    public val a: String,
) {
    FRIENDS("friends"),
    BLOCKED("blocked"),
    INVITE("invite"),
    ACTIVITY("activity"),
    REQUESTS("requests");

    public companion object {
        @JvmField
        public val Y: hn4 = hn4(rva.values())

        @JvmField
        public val b: fu6 = fu6(9)
    }
}
