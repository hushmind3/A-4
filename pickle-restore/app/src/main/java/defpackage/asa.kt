package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.protocol.wire.SocialActivityUnreadResponse")
class `asa`(
    @SerialName("unread") @JvmField val `a`: Int = 0
) {
    override fun equals(other: Any?): Boolean = this===other || (other is `asa` && `a`==other.`a`)
    override fun hashCode(): Int = `a`.hashCode()
    override fun toString(): String = "SocialActivityUnreadResponse(unread=${`a`})"
}
