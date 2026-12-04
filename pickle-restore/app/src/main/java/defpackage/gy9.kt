package defpackage

// Original gy9.java.
class gy9(@JvmField val b: String, @JvmField val c: String, @JvmField val d: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is gy9 && b == other.b && c == other.c && d == other.d)
    override fun hashCode(): Int = ((b.hashCode()) * 31 + c.hashCode()) * 31 + d.hashCode()
    override fun toString(): String = "ScheduledActionRunLog(actionName=$b, runId=$c, dateText=$d)"
}
