package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.SocialUserLookupChat")
data class xva(@SerialName("state") @JvmField val a:String="",
               @SerialName("room_id") @JvmField val b:String?=null,@SerialName("role") @JvmField val c:String?=null) {
    override fun toString()="SocialUserLookupChat(state=$a, roomId=$b, role=$c)"
}
