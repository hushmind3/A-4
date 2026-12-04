package defpackage

/**
 * Original src/sources/defpackage/kx1.java: a pending room/draft pair.
 * The constructor intentionally performs no null checks, matching the APK.
 */
class kx1(
    @JvmField val a: String,
    @JvmField val b: jx1,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is kx1) {
            return false
        }
        return a.equals(other.a) && b.equals(other.b)
    }

    override fun hashCode(): Int = b.hashCode() + (a.hashCode() * 31)

    override fun toString(): String = "Pending(room=$a, draft=$b)"
}
