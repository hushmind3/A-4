package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.protocol.wire.SocialFriendBirthday")
class `psa`(
    @SerialName("user_id") @JvmField val `a`: String = "",
    @SerialName("label") @JvmField val `b`: String = ""
) {
    override fun equals(other: Any?): Boolean = this===other || (other is `psa` && `a`==other.`a` && `b`==other.`b`)
    override fun hashCode(): Int = (`a`.hashCode())*31+`b`.hashCode()
    override fun toString(): String = "SocialFriendBirthday(userId=${`a`}, label=${`b`})"
}
