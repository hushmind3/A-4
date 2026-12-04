package defpackage

/**
 * Provider selected for chat dictation sessions.
 */
public enum class g24(
    @JvmField
    public val a: String,
) {
    SONIOX("soniox"),
    DEEPGRAM("deepgram"),
    NATIVE("native");

    public companion object {
        @JvmField
        public val b: e2f = e2f(22)
    }
}
