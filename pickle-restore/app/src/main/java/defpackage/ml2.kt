package defpackage

/** Original ml2.java: remove the photo bounds when the remembered owner leaves. */
class ml2(@JvmField val a: ll2) : androidx.compose.runtime.RememberObserver {
    override fun onAbandoned() { a.a.remove(this) }
    override fun onForgotten() { a.a.remove(this) }
    override fun onRemembered() {}
}
