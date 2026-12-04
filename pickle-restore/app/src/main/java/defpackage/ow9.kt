package defpackage

// Original ow9.java.
class ow9(@JvmField val b: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ow9 && b == other.b)
    override fun hashCode(): Int = b.hashCode()
    override fun toString(): String = "BrowserLiveView(requestId=$b)"
}
