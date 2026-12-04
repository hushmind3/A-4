package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.app.auth.EnrollmentRejection")
class `nm4`(
    @SerialName("publicKey") @JvmField val `a`: String,
    @SerialName("rejectedAt") @JvmField val `b`: Double
) {
    constructor(`d`: Double, `str`: String) : this(`str`, `d`)
    override fun equals(other: Any?): Boolean = this===other || (other is `nm4` && `a`==other.`a` && java.lang.Double.compare(`b`, other.`b`)==0)
    override fun hashCode(): Int = (`a`.hashCode())*31+`b`.hashCode()
    override fun toString(): String = "EnrollmentRejection(publicKey=${`a`}, rejectedAt=${`b`})"
}
