package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.chat.ChatSyncCardState")
data class hn2(
    @SerialName("seq") @JvmField val a: Int,
    @SerialName("id") @JvmField val b: String,
    @SerialName("state") @JvmField val c: String,
    @SerialName("option_id") @JvmField val d: String? = null,
    @SerialName("screenshot") @JvmField val e: String? = null,
    @SerialName("option_ids") @JvmField val f: List<String>? = null,
    @SerialName("answer_message") @JvmField val g: sm2? = null
) {
    override fun toString() = "ChatSyncCardState(seq=$a, id=$b, state=$c, optionId=$d, screenshot=$e, optionIds=$f, answerMessage=$g)"

}
