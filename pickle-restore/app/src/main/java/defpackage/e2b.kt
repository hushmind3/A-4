package defpackage

// Original src/sources/defpackage/e2b.java enum names, order and field aliases.
enum class e2b {
    SUCCEEDED, NO_SCENE, UNAVAILABLE;
    companion object {
        @JvmField val a = SUCCEEDED
        @JvmField val b = NO_SCENE
        @JvmField val c = UNAVAILABLE
        @JvmField val d = arrayOf(SUCCEEDED, NO_SCENE, UNAVAILABLE)
    }
}
