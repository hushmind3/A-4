package defpackage

/**
 * APK source: src/sources/defpackage/gfb.java
 * TaskProgressMessage. Seven fields in exact constructor order.
 * No optional parameters or added default values.
 */
class gfb(
    @JvmField val a: String?,
    @JvmField val b: String,
    @JvmField val c: Boolean,
    @JvmField val d: Long,
    @JvmField val e: zeb,
    @JvmField val f: Boolean,
    @JvmField val g: Long
) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is gfb &&
            a == other.a && b == other.b && c == other.c && d == other.d &&
            e == other.e && f == other.f && g == other.g)

    override fun hashCode(): Int {
        var result = a?.hashCode() ?: 0
        result = result * 31 + b.hashCode()
        result = result * 31 + java.lang.Boolean.hashCode(c)
        result = result * 31 + java.lang.Long.hashCode(d)
        result = result * 31 + e.hashCode()
        result = result * 31 + java.lang.Boolean.hashCode(f)
        result = result * 31 + java.lang.Long.hashCode(g)
        return result
    }

    override fun toString(): String =
        "TaskProgressMessage(account=$a, displayId=$b, ended=$c, stamp=$d, content=$e, alert=$f, dismissAfterMs=$g)"
}
