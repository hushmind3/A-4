package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatPageRef")
data class da2(@SerialName("path") @JvmField val a:String,@SerialName("title") @JvmField val b:String) {
    fun a():String=if(b.isNotEmpty())b else a.substringAfterLast('/').removeSuffix(".md")
    override fun toString()="ChatPageRef(path=$a, title=$b)"
}
