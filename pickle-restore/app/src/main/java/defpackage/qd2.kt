package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Transient

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatPublicProfile")
data class qd2(
    @SerialName("user_id") @JvmField val a:String="",
    @SerialName("handle") @JvmField val b:String="",
    @SerialName("display_name") @JvmField val c:String="",
    @SerialName("avatar_url") @JvmField val d:String="",
    @SerialName("character_avatar_url") @JvmField val e:String="",
    @SerialName("character_name") @JvmField val f:String="",
    @SerialName("character_level") @JvmField val g:Int=0,
    @SerialName("joined_at") @JvmField val h:String="",
    @Transient @JvmField val i:String="",
    @SerialName("links") @JvmField val j:List<cv8> = emptyList()
) {
    constructor(a:String?,b:String?,c:String?,d:String?,e:String?,f:String?,g:Int,bio:String?,mask:Int):this(
        if(mask and 1!=0)"" else a!!,if(mask and 2!=0)"" else b!!,if(mask and 4!=0)"" else c!!,
        if(mask and 8!=0)"" else d!!,if(mask and 16!=0)"" else e!!,if(mask and 32!=0)"" else f!!,
        if(mask and 64!=0)0 else g,"",if(mask and 256!=0)"" else bio!!,emptyList())
    override fun toString()="ChatPublicProfile(userId=$a, handle=$b, displayName=$c, avatarUrl=$d, characterAvatarUrl=$e, characterName=$f, characterLevel=$g, joinedAt=$h, bio=$i, links=$j)"
}
