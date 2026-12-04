package defpackage

// Source: src/sources/defpackage/hg9.java (JADX decompiled enum initializer)
enum class hg9 {
    CONNECTING, CONNECTED, DISCONNECTED, RECONNECTING;

    companion object {
        @JvmField val a = CONNECTING
        @JvmField val b = CONNECTED
        @JvmField val c = DISCONNECTED
        @JvmField val d = RECONNECTING
        @JvmField val e: Array<hg9> = values()
    }
}
