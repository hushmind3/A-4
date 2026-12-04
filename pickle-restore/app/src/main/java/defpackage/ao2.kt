package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.chat.ChatSyncReaction")
data class ao2(@SerialName("seq") @JvmField val a:Int,@SerialName("target_id") @JvmField val b:String,
               @SerialName("part") @JvmField val c:Int,@SerialName("actor") @JvmField val d:String,
               @SerialName("emoji") @JvmField val e:String,@SerialName("at") @JvmField val f:Double) {
    override fun toString()="ChatSyncReaction(seq=$a, targetId=$b, part=$c, actor=$d, emoji=$e, at=$f)"
}
