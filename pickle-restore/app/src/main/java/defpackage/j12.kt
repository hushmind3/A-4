package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatImageMeta")
data class j12(@SerialName("w") @JvmField val a:Int,@SerialName("h") @JvmField val b:Int,
               @SerialName("blurhash") @JvmField val c:String?=null,@SerialName("animated") @JvmField val d:Boolean?=null) {
    constructor(w:Int,h:Int,animated:Boolean?):this(w,h,null,animated)
    override fun toString()="ChatImageMeta(w=$a, h=$b, blurhash=$c, animated=$d)"
}
