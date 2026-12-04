package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ConnectionsCardSource")
data class z83(
    @SerialName("source") @JvmField val a: String,
    @SerialName("label") @JvmField val b: String? = null,
    @SerialName("icon_asset") @JvmField val c: String? = null,
    @SerialName("auth_kind") @JvmField val d: String? = null,
    @SerialName("icon_image") @JvmField val e: String? = null,
    @SerialName("label_ko") @JvmField val f: String? = null
) {
    override fun toString() = "ConnectionsCardSource(source=$a, label=$b, iconAsset=$c, authKind=$d, iconImage=$e, labelKo=$f)"

}
