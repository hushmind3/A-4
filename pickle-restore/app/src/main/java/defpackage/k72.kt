package defpackage

// Restored from original src/sources/defpackage/k72.java
// Ownership evidence: existing client execution evidence
class k72(str: String?, num: Int?, i: Int, num2: Int?, z: Boolean, i2: Int) {
    @JvmField val a: String? = str
    @JvmField val b: Int? = num
    @JvmField val c: Int = i
    @JvmField val d: Int? = num2
    @JvmField val e: Boolean = z
    @JvmField val f: Int = i2

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is k72) return false
        return java.util.Objects.equals(a, other.a) && java.util.Objects.equals(b, other.b) && c == other.c && java.util.Objects.equals(d, other.d) && e == other.e && f == other.f
    }

    override fun hashCode(): Int {
        var result = (a?.hashCode() ?: 0)
        result = result * 31 + (b?.hashCode() ?: 0)
        result = result * 31 + java.lang.Integer.hashCode(c)
        result = result * 31 + (d?.hashCode() ?: 0)
        result = result * 31 + java.lang.Boolean.hashCode(e)
        result = result * 31 + java.lang.Integer.hashCode(f)
        return result
    }

    override fun toString(): String = buildString {
        append("ChatMirrorRoomState(logEpoch=")
        append(a)
        append(", projectionVersion=")
        append(b)
        append(", cursorSeq=")
        append(c)
        append(", backfillSeq=")
        append(d)
        append(", backfillDone=")
        append(e)
        append(", readSeq=")
        append(f)
        append(")")
    }
}
