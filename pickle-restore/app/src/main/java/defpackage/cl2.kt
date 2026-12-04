package defpackage

/**
 * Original src/sources/defpackage/cl2.java: a chat anchor captured from a
 * pending selection. c is the System.nanoTime() stamp taken in the constructor.
 */
class cl2(
    @JvmField val a: String,
    @JvmField val b: Int,
) {
    @JvmField
    val c: Long = System.nanoTime()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is cl2) {
            return false
        }
        return a.equals(other.a) && b == other.b && c == other.c
    }

    override fun hashCode(): Int {
        val partial = (Integer.hashCode(b) + a.hashCode() * 31) * 31
        return java.lang.Long.hashCode(c) + partial
    }

    override fun toString(): String = "Anchor(roomId=$a, seq=$b, id=$c)"
}
