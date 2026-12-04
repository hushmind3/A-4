package defpackage

/** Original p51.java: cached statement lease; SQL operations delegate to its statement. */
class p51(@JvmField val a: ho9) : ho9 by a {
    @JvmField var b: Boolean = false

    override fun close() {
        b = false
        try {
            a.reset()
        } catch (_: Throwable) {
        }
        try {
            a.j0()
        } catch (_: Throwable) {
        }
    }
}
