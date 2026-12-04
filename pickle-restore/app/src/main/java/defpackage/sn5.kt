package defpackage

// Original: src/sources/defpackage/sn5.java.
class sn5(@JvmField val a: String?) : un5 {
    override fun equals(other: Any?): Boolean =
        this === other || (other is sn5 && a!!.equals(other.a))

    override fun hashCode(): Int = a!!.hashCode()

    override fun toString(): String = "PhoneVerificationRequired(identityTicket=$a)"
}
