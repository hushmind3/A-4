package defpackage

/** Original src/sources/defpackage/wq8.java: protobuf preference key. */
class wq8(@JvmField val a: String) {
    override fun equals(other: Any?): Boolean = other is wq8 && a == other.a

    override fun hashCode(): Int = a.hashCode()

    override fun toString(): String = a
}
