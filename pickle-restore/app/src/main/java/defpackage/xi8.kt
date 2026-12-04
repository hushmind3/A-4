package defpackage

/**
 * Kotlin restoration of the traced phone transcript model.
 * Source and branch18 snapshot SHA: 3eccd18efe14feebbaf25f3d613ef2f5e947c9de.
 * Nullable string parameters preserve the original Java constructor contract;
 * equals/hashCode retain its original null-sensitive dereferences.
 */
class xi8(
    @JvmField val a: String?,
    @JvmField val b: Int?,
    @JvmField val c: String?,
    @JvmField val d: String?,
    @JvmField val e: String?,
    @JvmField val f: Boolean,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is xi8) return false
        return a!!.equals(other.a) && b == other.b &&
            c!!.equals(other.c) && d!!.equals(other.d) && e!!.equals(other.e) && f == other.f
    }

    override fun hashCode(): Int {
        var result = a!!.hashCode() * 31
        result += b?.hashCode() ?: 0
        result *= 31
        result = (c!!.hashCode() + result) * 31
        result = (d!!.hashCode() + result) * 31
        result = (e!!.hashCode() + result) * 31
        return result + if (f) 1231 else 1237
    }

    override fun toString(): String =
        "PhoneTranscriptMessage(callId=$a, seq=$b, speaker=$c, text=$d, keys=$e, final=$f)"
}
