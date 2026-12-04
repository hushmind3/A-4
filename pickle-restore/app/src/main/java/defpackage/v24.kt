package defpackage
/** Original Anchor, src/sources/defpackage/v24.java. */
class v24(@JvmField val a: String, @JvmField val b: Int, @JvmField val c: Boolean) {
    constructor(): this("", 0, false)
    override fun equals(other: Any?): Boolean = this === other ||
        (other is v24 && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = (a.hashCode() * 31 + b) * 31 + java.lang.Boolean.hashCode(c)
    override fun toString(): String = "Anchor(text=$a, bytes=$b, wordStart=$c)"
}
