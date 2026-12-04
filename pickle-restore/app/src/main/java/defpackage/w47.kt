package defpackage

// Original: src/sources/defpackage/w47.java.
class w47(@JvmField val a: String?) : x47 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is w47 && a!!.equals(other.a))

    override fun hashCode(): Int = a!!.hashCode()

    override fun toString(): String = "PhoneVerificationRequired(identityTicket=$a)"
}
