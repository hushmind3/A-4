package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.SocialListedProfile")
data class pua(
    @SerialName("user_id") @JvmField val a: String = "",
    @SerialName("handle") @JvmField val b: String = "",
    @SerialName("display_name") @JvmField val c: String = "",
    @SerialName("avatar_url") @JvmField val d: String = "",
    @SerialName("character_avatar_url") @JvmField val e: String? = null,
    @SerialName("character_name") @JvmField val f: String? = null,
    @SerialName("character_level") @JvmField val g: Int? = null,
    @SerialName("requested_at") @JvmField val h: String? = null,
    @SerialName("since") @JvmField val i: String? = null,
    @SerialName("relation_label") @JvmField val j: String? = null,
    @SerialName("speech_style") @JvmField val k: String? = null
) {
    override fun toString() = "SocialListedProfile(userId=$a, handle=$b, displayName=$c, avatarUrl=$d, characterAvatarUrl=$e, characterName=$f, characterLevel=$g, requestedAt=$h, since=$i, relationLabel=$j, speechStyle=$k)"

}
