package defpackage

data class efa(@JvmField val a: Map<*, *>) : kfa {
    override fun hashCode(): Int = a.hashCode() + 1107394335
    override fun toString(): String = "Record(name=session_lifecycle, fields=" + a + ")"
}
