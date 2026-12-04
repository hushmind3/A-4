package defpackage

/**
 * Language values used by localized call status text.
 */
public enum class y10(
    @JvmField
    public val a: String,
) {
    KO("ko"),
    EN("en"),
    JA("ja");

    public companion object {
        @JvmField
        public val b: x10 = x10()

        @Volatile
        @JvmField
        public var c: y10 = EN

        @Volatile
        @JvmField
        public var d: y10? = null
    }
}
