package defpackage

/** Original: src/sources/defpackage/zx5.java */
class zx5(
    @JvmField val b: String,
    @JvmField val c: Map<*, *>?,
    @JvmField val a: Boolean
) {
    companion object {
        @JvmField val d: e2f = e2f(28)
        @JvmField val e: zx5 = zx5("", null, true)
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is zx5) return false
        return a == other.a && java.util.Objects.equals(b, other.b) && java.util.Objects.equals(c, other.c)
    }

    override fun hashCode(): Int {
        val base = (b.hashCode() + java.lang.Boolean.hashCode(a) * 31) * 31
        return base + (c?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "InterpreterActionResult(success=" + a + ", errorCode=" + b + ", data=" + c + ")"
}
