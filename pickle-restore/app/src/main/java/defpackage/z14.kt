package defpackage

// Original: src/sources/defpackage/z14.java.
enum class z14 {
    NONE, PENDING, NATIVE, STREAM;

    companion object {
        @JvmField val a = NONE
        @JvmField val b = PENDING
        @JvmField val c = NATIVE
        @JvmField val d = STREAM
        @JvmField val e: Array<z14> = values()
    }
}
