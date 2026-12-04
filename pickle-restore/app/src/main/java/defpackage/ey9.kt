package defpackage

// Original ey9.java.
class ey9(@JvmField val b: String, @JvmField val c: String?, @JvmField val d: String?, @JvmField val e: Boolean) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ey9 && b == other.b && c == other.c && d == other.d && e == other.e)
    override fun hashCode(): Int = (((b.hashCode()) * 31 + (c?.hashCode() ?: 0)) * 31 + (d?.hashCode() ?: 0)) * 31 + java.lang.Boolean.hashCode(e)
    override fun toString(): String = "ScheduledActionDetail(name=$b, title=$c, headerTitle=$d, active=$e)"
}
