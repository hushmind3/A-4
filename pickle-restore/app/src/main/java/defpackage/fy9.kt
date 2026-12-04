package defpackage

// Original fy9.java.
class fy9(@JvmField val b: String, @JvmField val c: String) : ry9 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is fy9 && b == other.b && c == other.c)
    override fun hashCode(): Int = (b.hashCode()) * 31 + c.hashCode()
    override fun toString(): String = "ScheduledActionResult(actionName=$b, runId=$c)"
}
