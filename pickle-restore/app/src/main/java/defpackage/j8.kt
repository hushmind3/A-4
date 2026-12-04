package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("com.pickle.client.protocol.wire.AccountStateDto")
data class j8(
    @SerialName("user_id") @JvmField val a: String,
    @SerialName("account_lineage") @JvmField val b: Long? = null,
    @SerialName("account_rev") @JvmField val c: Int,
    @SerialName("entry") @JvmField val d: String,
    @SerialName("onboarding") @JvmField val e: x38 = x38(),
    @SerialName("market") @JvmField val f: String? = null,
    @SerialName("character_room_id") @JvmField val g: String
) {
    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any?>(b,c,d,e,f,g)) result = 31 * result + (value?.hashCode() ?: 0)
        return result
    }
    override fun toString() = "AccountStateDto(userId=$a, accountLineage=$b, accountRev=$c, entry=$d, onboarding=$e, market=$f, characterRoomId=$g)"
    companion object {
        @JvmStatic fun a(snapshot: k8): j8 = i8.a(snapshot)
    }
}
