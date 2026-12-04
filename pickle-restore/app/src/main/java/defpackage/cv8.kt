package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ProfileLinkDto")
data class cv8(@SerialName("kind") @JvmField val a:String,@SerialName("label") @JvmField val b:String,
               @SerialName("value") @JvmField val c:String,@SerialName("url") @JvmField val d:String) {
    override fun toString()="ProfileLinkDto(kind=$a, label=$b, value=$c, url=$d)"
}
