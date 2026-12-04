package defpackage

// Restored from original src/sources/defpackage/k27.java
// Ownership evidence: first-party import src/sources/com/pickle/client/platform/location/a.java
class k27(str: String?, str2: String?, z: Boolean) {
    @JvmField val a: String? = str
    @JvmField val b: Boolean = z
    @JvmField val c: String? = str2

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is k27) return false
        return a!!.equals(other.a) && b == other.b && java.util.Objects.equals(c, other.c)
    }

    override fun hashCode(): Int {
        var result = a!!.hashCode()
        result = result * 31 + java.lang.Boolean.hashCode(b)
        result = result * 31 + (c?.hashCode() ?: 0)
        return result
    }

    override fun toString(): String = buildString {
        append("LocationReportResult(observationId=")
        append(a)
        append(", accepted=")
        append(b)
        append(", reason=")
        append(c)
        append(")")
    }
}
