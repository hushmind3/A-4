package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.chat.ChatHistoryPage")
data class m02(
    @SerialName("v") @JvmField val a: Int,
    @SerialName("messages") @JvmField val b: List<sm2>,
    @SerialName("has_more") @JvmField val c: Boolean,
    @SerialName("reactions") @JvmField val d: List<ao2>? = null,
    @SerialName("card_states") @JvmField val e: List<hn2>? = null,
    @SerialName("next_before") @JvmField val f: Int? = null
) {
    override fun toString() = "ChatHistoryPage(v=$a, messages=$b, has_more=$c, reactions=$d, card_states=$e, next_before=$f)"

}
