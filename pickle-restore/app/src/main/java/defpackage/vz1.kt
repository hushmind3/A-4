package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatFileMeta")
data class vz1(@SerialName("name") @JvmField val a:String,@SerialName("size") @JvmField val b:Long?=null,
               @SerialName("pages") @JvmField val c:Int?=null) {
    override fun toString()="ChatFileMeta(name=$a, size=$b, pages=$c)"
}
