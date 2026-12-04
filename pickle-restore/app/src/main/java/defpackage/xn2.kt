package defpackage

/**
 * Persistence source for chat message batches.
 */
public enum class xn2 {
    LIVE,
    SYNC;

    public companion object {
        @JvmField
        public val a: xn2 = LIVE

        @JvmField
        public val b: xn2 = SYNC
    }
}
