package defpackage

/**
 * Social snapshot scope keys used for server refresh and local cache rows.
 */
public enum class tm2(
    @JvmField
    public val a: String,
) {
    FRIENDS("friends"),
    REQUESTS_IN("requests_in"),
    REQUESTS_OUT("requests_out"),
    BLOCKED("blocked");

    public companion object {
        @JvmField
        public val b: iue = iue(18)

        @JvmField
        public val X: hn4 = hn4(values())
    }
}
