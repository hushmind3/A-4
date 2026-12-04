package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.chat.ChatHistoryDelta")
data class j02(
    @SerialName("v") @JvmField val a: Int,
    @SerialName("items") @JvmField val b: List<sm2>,
    @SerialName("reactions") @JvmField val c: List<ao2>,
    @SerialName("card_states") @JvmField val d: List<hn2>,
    @SerialName("next_after") @JvmField val e: Int,
    @SerialName("has_more") @JvmField val f: Boolean,
    @SerialName("head_seq") @JvmField val g: Int,
    @SerialName("log_epoch") @JvmField val h: String? = null,
    @SerialName("projection_version") @JvmField val i: Int,
    @SerialName("read_seq") @JvmField val j: Int? = null
) {
    override fun toString() = "ChatHistoryDelta(v=$a, items=$b, reactions=$c, cardStates=$d, next_after=$e, has_more=$f, head_seq=$g, log_epoch=$h, projection_version=$i, read_seq=$j)"

}
