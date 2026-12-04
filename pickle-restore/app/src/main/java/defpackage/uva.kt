package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.SocialUserLookup")
data class uva(@SerialName("user") @JvmField val a:qd2?=null,@SerialName("relationship") @JvmField val b:String="",
               @SerialName("character_chat") @JvmField val c:String?=null,@SerialName("chat") @JvmField val d:xva?=null,
               @SerialName("contact_id") @JvmField val e:String?=null) {
    override fun toString()="SocialUserLookup(user=$a, relationship=$b, characterChat=$c, chat=$d, contactId=$e)"
}
