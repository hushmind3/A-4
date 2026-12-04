package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatVideoMeta")
data class io2(@SerialName("duration_s") @JvmField val a:Double,@SerialName("w") @JvmField val b:Int,
               @SerialName("h") @JvmField val c:Int,@SerialName("blurhash") @JvmField val d:String?=null) {
    constructor(w:Int,h:Int,duration:Double):this(duration,w,h,null)
    override fun toString()="ChatVideoMeta(durationS=$a, w=$b, h=$c, blurhash=$d)"
}
