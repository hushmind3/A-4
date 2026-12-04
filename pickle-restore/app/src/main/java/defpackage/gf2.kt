package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatReplyRef")
data class gf2(@SerialName("target_id") @JvmField val a:String?=null,@SerialName("part") @JvmField val b:Int?=null,
               @SerialName("text") @JvmField val c:String?=null,@SerialName("role") @JvmField val d:String?=null,
               @SerialName("name") @JvmField val e:String?=null,@SerialName("target_seq") @JvmField val f:Int?=null,
               @SerialName("resume_seq") @JvmField val g:Int?=null,@SerialName("kind") @JvmField val h:String?=null,
               @SerialName("path") @JvmField val i:String?=null) {
    override fun toString()="ChatReplyRef(targetId=$a, part=$b, text=$c, role=$d, name=$e, targetSeq=$f, resumeSeq=$g, kind=$h, path=$i)"
    companion object {
        @JvmStatic fun a(v:gf2,name:String,mine:Boolean?,userName:String?,explicitName:String?,mask:Int):String {
            val own=if(mask and 2!=0)null else mine
            val user=if(mask and 4!=0)null else userName
            val explicit=if(mask and 8!=0)null else explicitName
            val self=r20("Reply to me","나에게 답장","自分に返信")
            fun reply(n:String)=r20("Reply to $n","${n}에게 답장","${n}に返信")
            val label=when{
                explicit!=null -> reply(if(own==true)name else explicit)
                own==true -> self
                !v.e.isNullOrEmpty() -> reply(v.e)
                v.d=="user" -> if(own!=false||user==null)self else reply(user)
                else -> reply(name)
            }
            return label.b(y10.c)!!
        }
    }
}
