package defpackage

/**
 * Original: src/sources/defpackage/g20.java
 * AppProof(signature, keyTicket, counter, challenge, requestPublicKey).
 * The only public constructor preserves the original 4/8/16 bitmask ABI.
 */
class g20(
    signature: String?,
    keyTicket: String,
    counter: Long?,
    challenge: String?,
    requestPublicKey: String?,
    mask: Int
) {
    @JvmField val a: String? = signature
    @JvmField val b: String = keyTicket
    @JvmField val c: Long? = if (mask and 4 != 0) null else counter
    @JvmField val d: String? = if (mask and 8 != 0) null else challenge
    @JvmField val e: String? = if (mask and 16 != 0) null else requestPublicKey

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is g20) return false
        return a!!.equals(other.a) &&
            b == other.b && c == other.c && d == other.d && e == other.e
    }

    override fun hashCode(): Int {
        val first = (a!!.hashCode() * 31 + b.hashCode()) * 31
        val second = (first + (c?.hashCode() ?: 0)) * 31
        val third = (second + (d?.hashCode() ?: 0)) * 31
        return third + (e?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "AppProof(signature=$a, keyTicket=$b, counter=$c, challenge=$d, requestPublicKey=$e)"
}
