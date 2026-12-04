package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.protocol.wire.TaskProgressLiveDisplay")
class `cfb`(
    @SerialName("display_id") @JvmField val `a`: String,
    @SerialName("stamp") @JvmField val `b`: Long,
    @SerialName("content") @JvmField val `c`: zeb
) {
    override fun equals(other: Any?): Boolean = this===other || (other is `cfb` && `a`==other.`a` && `b`==other.`b` && `c`==other.`c`)
    override fun hashCode(): Int = ((`a`.hashCode())*31+`b`.hashCode())*31+`c`.hashCode()
    override fun toString(): String = "TaskProgressLiveDisplay(displayId=${`a`}, stamp=${`b`}, content=${`c`})"
}
