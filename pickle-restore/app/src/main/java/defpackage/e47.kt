package defpackage

// Original: src/sources/defpackage/e47.java; local token snapshot.
// Original constructor has no null guard on the session reference.
class e47(
    @JvmField val a: s26?,
    @JvmField val b: Long,
    @JvmField val c: Double?,
    @JvmField val d: Boolean
) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is e47 &&
            a == other.a && b == other.b && c == other.c && d == other.d)

    override fun hashCode(): Int {
        val generation = ((a?.hashCode() ?: 0) * 31 + java.lang.Long.hashCode(b)) * 31
        return (generation + (c?.hashCode() ?: 0)) * 31 + java.lang.Boolean.hashCode(d)
    }

    override fun toString(): String =
        "TokenSnapshot(tokens=$a, generation=$b, jwtExpiresAt=$c, fileRead=$d)"
}
