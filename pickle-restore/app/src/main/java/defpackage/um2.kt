package defpackage

/**
 * Social friend data copied from server snapshots into the local social cache.
 */
public final class um2 {
    @JvmField
    public val a: qd2?

    @JvmField
    public val b: Double?

    @JvmField
    public val c: Double?

    @JvmField
    public val d: String?

    @JvmField
    public val e: String?

    public constructor(
        qd2Var: qd2?,
        requestedAt: Double?,
        sinceAt: Double?,
        relationLabel: String?,
        speechStyle: String?,
    ) {
        this.a = qd2Var
        this.b = requestedAt
        this.c = sinceAt
        this.d = relationLabel
        this.e = speechStyle
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is um2) {
            return false
        }
        return this.a!!.equals(other.a) &&
            this.b == other.b &&
            this.c == other.c &&
            this.d!!.equals(other.d) &&
            this.e!!.equals(other.e)
    }

    override fun hashCode(): Int {
        val profileHash = this.a!!.hashCode() * 31
        val requestedHash = (profileHash + (this.b?.hashCode() ?: 0)) * 31
        val sinceHash = (requestedHash + (this.c?.hashCode() ?: 0)) * 31
        val relationHash = (this.d!!.hashCode() + sinceHash) * 31
        return this.e!!.hashCode() + relationHash
    }

    override fun toString(): String =
        "ChatSocialUser(profile=$a, requestedAt=$b, sinceAt=$c, relationLabel=$d, speechStyle=$e)"
}
