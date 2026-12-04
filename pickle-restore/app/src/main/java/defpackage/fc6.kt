package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.app.auth.KeyTicketRecord")
class `fc6`(
    @SerialName("keyTicket") @JvmField val `a`: String,
    @SerialName("receivedAt") @JvmField val `b`: Double,
    @SerialName("expiresIn") @JvmField val `c`: Int,
    @SerialName("publicKey") @JvmField val `d`: String,
    @SerialName("counter") @JvmField val `e`: Long
) {
    override fun equals(other: Any?): Boolean = this===other || (other is `fc6` && `a`==other.`a` && java.lang.Double.compare(`b`, other.`b`)==0 && `c`==other.`c` && `d`==other.`d` && `e`==other.`e`)
    override fun hashCode(): Int = ((((`a`.hashCode())*31+`b`.hashCode())*31+`c`.hashCode())*31+`d`.hashCode())*31+`e`.hashCode()
    override fun toString(): String = "KeyTicketRecord(keyTicket=${`a`}, receivedAt=${`b`}, expiresIn=${`c`}, publicKey=${`d`}, counter=${`e`})"
}
