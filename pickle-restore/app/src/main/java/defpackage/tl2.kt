package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatSendContext")
data class tl2(
    @SerialName("kind") @JvmField val a:String,@SerialName("id") @JvmField val b:String,
    @SerialName("option_id") @JvmField val c:String?=null,
    @SerialName("button_index") @JvmField val d:Int?=null,@SerialName("item_index") @JvmField val e:Int?=null,
    @SerialName("item_path") @JvmField val f:List<Int>?=null,
    @SerialName("label") @JvmField val g:String?=null,@SerialName("origin") @JvmField val h:String?=null,
    @SerialName("quote") @JvmField val i:String?=null
) {
    constructor(a:String,b:String,c:String?,d:Int?,e:Int?,f:List<Int>?,g:String?,h:String?,i:String?,mask:Int):this(
        a,b,if(mask and 4!=0)null else c,if(mask and 8!=0)null else d,if(mask and 16!=0)null else e,
        if(mask and 32!=0)null else f,if(mask and 64!=0)null else g,if(mask and 128!=0)null else h,if(mask and 256!=0)null else i)
    override fun toString()="ChatSendContext(kind=$a, id=$b, optionId=$c, buttonIndex=$d, itemIndex=$e, itemPath=$f, label=$g, origin=$h, quote=$i)"
}
