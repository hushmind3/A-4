package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.chat.ChatSnapshot")
data class om2(
    @SerialName("v") @JvmField val a: Int,
    @SerialName("read_seq") @JvmField val b: Int? = null,
    @SerialName("messages") @JvmField val c: List<sm2>,
    @SerialName("reactions") @JvmField val d: List<ao2>? = null,
    @SerialName("card_states") @JvmField val e: List<hn2>? = null,
    @SerialName("window_max_seq") @JvmField val f: Int? = null,
    @SerialName("log_epoch") @JvmField val g: String? = null,
    @SerialName("projection_version") @JvmField val h: Int? = null
) {
    override fun toString() = "ChatSnapshot(v=$a, readSeq=$b, messages=$c, reactions=$d, cardStates=$e, windowMaxSeq=$f, logEpoch=$g, projectionVersion=$h)"

}
