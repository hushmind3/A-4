package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Sources: src/sources/defpackage/ssa.java and qsa.java
@Serializable
@SerialName("com.pickle.client.protocol.wire.SocialFriendsResponse")
data class ssa(
    @SerialName("friends") @JvmField val a: List<pua> = emptyList(),
    @SerialName("birthdays_this_week") @JvmField val b: List<psa>? = null,
    @SerialName("friends_reward_granted") @JvmField val c: Boolean? = null
) {
    override fun toString(): String =
        "SocialFriendsResponse(friends=$a, birthdaysThisWeek=$b, friendsRewardGranted=$c)"
}
