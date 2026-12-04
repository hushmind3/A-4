package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.AgentRequestOption")
data class fh(
    @SerialName("id") @JvmField val a: String,
    @SerialName("label") @JvmField val b: String,
    @SerialName("icon_image") @JvmField val c: String? = null,
    @SerialName("icon_asset") @JvmField val d: String? = null,
    @SerialName("icon") @JvmField val e: String? = null,
    @SerialName("action") @JvmField val f: String? = null,
    @SerialName("emoji") @JvmField val g: String? = null,
    @SerialName("label_text") @JvmField val h: String? = null
) {
    override fun toString() = "AgentRequestOption(id=$a, label=$b, iconImage=$c, iconAsset=$d, icon=$e, action=$f, emoji=$g, labelText=$h)"

}
