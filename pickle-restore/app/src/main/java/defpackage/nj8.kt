package defpackage

enum class nj8 {
    NOT_AN_IMAGE, LOAD_FAILED, DECODE_FAILED, TOO_LARGE;
    companion object {
        @JvmField val a = NOT_AN_IMAGE
        @JvmField val b = LOAD_FAILED
        @JvmField val c = DECODE_FAILED
        @JvmField val d = TOO_LARGE
        @JvmField val e = values()
    }
}
