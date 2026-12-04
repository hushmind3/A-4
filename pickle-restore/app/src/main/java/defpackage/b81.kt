package defpackage

// Original: src/sources/defpackage/b81.java.
enum class b81 {
    NONE, ACCEPTED, FAILED;

    companion object {
        @JvmField val a = NONE
        @JvmField val b = ACCEPTED
        @JvmField val c = FAILED
        @JvmField val d: Array<b81> = values()
    }
}
