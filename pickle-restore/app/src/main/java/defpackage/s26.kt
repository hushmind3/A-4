package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.app.auth.IssuedLoginSession")
class `s26`(
    @SerialName("userId") @JvmField val `a`: String,
    @SerialName("loginSessionToken") @JvmField val `b`: String,
    @SerialName("loginSessionJwt") @JvmField val `c`: String,
    @SerialName("expiresAt") @JvmField val `d`: String
) {
    override fun equals(other: Any?): Boolean = this===other || (other is `s26` && `a`==other.`a` && `b`==other.`b` && `c`==other.`c` && `d`==other.`d`)
    override fun hashCode(): Int = (((`a`.hashCode())*31+`b`.hashCode())*31+`c`.hashCode())*31+`d`.hashCode()
    override fun toString(): String = "IssuedLoginSession(userId=${`a`}, loginSessionToken=${`b`}, loginSessionJwt=${`c`}, expiresAt=${`d`})"
}
