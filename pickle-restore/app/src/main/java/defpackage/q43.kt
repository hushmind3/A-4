package defpackage

// Original q43.java: enum names, ordinals and optimized field aliases.
enum class q43 {
    CONNECTING, FAILED, CONNECTED, UPDATE_REQUIRED;
    companion object {
        @JvmField val a = CONNECTING
        @JvmField val b = FAILED
        @JvmField val c = CONNECTED
        @JvmField val d = UPDATE_REQUIRED
        @JvmField val e = values()
    }
}
