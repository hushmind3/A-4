package defpackage

// Original: src/sources/defpackage/m37.java — Refreshed result.
// No constructor defaults or extra null guards were added.
class m37(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: String?,
    @JvmField val d: fc9?,
    @JvmField val e: Double
) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is m37 &&
            a!!.equals(other.a) && b!!.equals(other.b) &&
            c == other.c && d == other.d &&
            java.lang.Double.compare(e, other.e) == 0)

    override fun hashCode(): Int {
        val prefix = (a!!.hashCode() * 31 + b!!.hashCode()) * 31
        val withToken = (prefix + (c?.hashCode() ?: 0)) * 31
        return (withToken + (d?.hashCode() ?: 0)) * 31 +
            java.lang.Double.hashCode(e)
    }

    override fun toString(): String =
        "Refreshed(loginSessionJwt=$a, expiresAt=$b, loginSessionToken=$c, requestKey=$d, sentAt=$e)"
}
