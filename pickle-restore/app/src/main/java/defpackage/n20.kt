package defpackage

// Original n20.java and n20.smali.
enum class n20 {
    LOADED, UNAVAILABLE, FAILED;

    companion object {
        @JvmField val a: n20 = LOADED
        @JvmField val b: n20 = UNAVAILABLE
        @JvmField val c: n20 = FAILED
        @JvmField val d: Array<n20> = arrayOf(LOADED, UNAVAILABLE, FAILED)
    }
}
