package defpackage
/** Original transcript format enum, w24.java. */
enum class w24 {
    TOKENS, SEGMENTS;
    companion object {
        @JvmField val a = TOKENS
        @JvmField val b = SEGMENTS
        @JvmField val c = arrayOf(TOKENS, SEGMENTS)
    }
}
