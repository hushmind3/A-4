package defpackage

class dn7(@JvmField val a: String) {
    fun a(): String?=when(a) {
        "move_trailing_fade" -> "trailing"
        "move_top_fade" -> "top"
        "move_leading_fade" -> "leading"
        "move_bottom_fade","move_bottom" -> "bottom"
        else -> null
    }
    companion object { @JvmField val b=dn7("fade"); @JvmField val c=dn7("move_bottom") }
    override fun equals(other: Any?) = this === other || (other is dn7 && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString() = "MotionTransition(name=$a)"
}
