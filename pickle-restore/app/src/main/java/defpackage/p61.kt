package defpackage

// Source: src/sources/defpackage/p61.java (JADX enum initializer)
enum class p61 {
    IDLE, CONNECTING, ACTIVE;

    companion object {
        @JvmField val a = IDLE
        @JvmField val b = CONNECTING
        @JvmField val c = ACTIVE
        @JvmField val d: Array<p61> = values()
    }
}
