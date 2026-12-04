package defpackage

// Original lifecycle effect, event and establishment status classes.
class uea : kfa {
    override fun equals(other: Any?) = other is uea
    override fun hashCode() = 411773278
    override fun toString() = "CancelAllTimers"
    companion object { @JvmField val a = uea() }
}
class xea : kfa {
    override fun equals(other: Any?) = other is xea
    override fun hashCode() = -490587506
    override fun toString() = "DisconnectRoom"
    companion object { @JvmField val a = xea() }
}
class rn4 : wn4 {
    override fun equals(other: Any?) = other is rn4
    override fun hashCode() = 496991069
    override fun toString() = "Attached"
    companion object { @JvmField val a = rn4() }
}
class sn4(@JvmField val a: Double) : wn4 {
    override fun equals(other: Any?) = other is sn4 && java.lang.Double.compare(a, other.a) == 0
    override fun hashCode() = java.lang.Double.hashCode(a)
    override fun toString() = "Failed(retryAfter=$a)"
}
class tn4 : wn4 {
    override fun equals(other: Any?) = other is tn4
    override fun hashCode() = -1301732165
    override fun toString() = "NotProgressing"
    companion object { @JvmField val a = tn4() }
}
class un4 : wn4 {
    override fun equals(other: Any?) = other is un4
    override fun hashCode() = -1308228036
    override fun toString() = "Progressing"
    companion object { @JvmField val a = un4() }
}
class vn4 : wn4 {
    override fun equals(other: Any?) = other is vn4
    override fun hashCode() = 683643761
    override fun toString() = "Unknown"
    companion object { @JvmField val a = vn4() }
}
