package defpackage

// Original p90.java and p90.smali.
enum class p90 {
    ORIGINAL, THUMBNAIL, ANIMATION;

    companion object {
        @JvmField val a: p90 = ORIGINAL
        @JvmField val b: p90 = THUMBNAIL
        @JvmField val c: p90 = ANIMATION
        @JvmField val d: Array<p90> = arrayOf(ORIGINAL, THUMBNAIL, ANIMATION)
    }
}
