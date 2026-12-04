package defpackage

/** Original src/sources/defpackage/wy.java: room selection/sync callbacks. */
class wy(@JvmField val b: a82, @JvmField val a: Int) : b75 {
    override fun invoke(): Any? = when (a) {
        0 -> b.h()
        else -> {
            b.p(false, false)
            Unit
        }
    }
}
