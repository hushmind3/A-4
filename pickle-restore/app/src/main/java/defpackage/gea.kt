package defpackage

/** Original PlayPurchaseProof value contract (gea.java / gea.smali). */
class gea(purchaseToken: String?, productId: String?) {
    @JvmField val a: String? = purchaseToken
    @JvmField val b: String = productId!!

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is gea) return false
        return a!!.equals(other.a) && b == other.b
    }

    override fun hashCode(): Int = (a!!.hashCode() * 31 + b.hashCode()) * 31

    override fun toString(): String = "PlayPurchaseProof(purchaseToken=$a, productId=$b, expiresAt=null)"
}
