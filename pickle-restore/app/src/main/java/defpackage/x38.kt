package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("com.pickle.client.protocol.wire.OnboardingFactsDto")
data class x38(
    @SerialName("region_name") @JvmField val a: String = "",
    @SerialName("region_waitlist_joined") @JvmField val b: Boolean = false,
    @SerialName("region_waitlist_phone") @JvmField val c: String = "",
    @SerialName("region_waitlist_place") @JvmField val d: String = "",
    @SerialName("invite_waitlist_joined") @JvmField val e: Boolean = false,
    @SerialName("character_named") @JvmField val f: Boolean = false,
    @SerialName("character_name") @JvmField val g: String = "",
    @SerialName("display_name") @JvmField val h: String = "",
    @SerialName("bio") @JvmField val i: String = "",
    @SerialName("profile_avatar_present") @JvmField val j: Boolean = false,
    @SerialName("suspension_reason") @JvmField val k: String = "",
    @SerialName("birthday") @JvmField val l: String = "",
    @SerialName("consented") @JvmField val m: Boolean = false,
    @SerialName("consent_marketing") @JvmField val n: Boolean = false,
    @SerialName("consent_screen_recorded") @JvmField val o: Boolean = false,
    @SerialName("location_terms_consented") @JvmField val p: Boolean = false,
    @SerialName("location_terms_withdrawn") @JvmField val q: Boolean = false,
    @SerialName("model_training_consented") @JvmField val r: Boolean = false,
    @SerialName("model_training_consent_recorded") @JvmField val s: Boolean = false,
    @SerialName("jaum_glyph") @JvmField val t: String = "",
    @SerialName("name_suggestions") @JvmField val u: List<nt7> = emptyList()
) {
    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any?>(b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u)) result = 31 * result + (value?.hashCode() ?: 0)
        return result
    }
    override fun toString() = "OnboardingFactsDto(regionName=$a, regionWaitlistJoined=$b, regionWaitlistPhone=$c, regionWaitlistPlace=$d, inviteWaitlistJoined=$e, characterNamed=$f, characterName=$g, displayName=$h, bio=$i, profileAvatarPresent=$j, suspensionReason=$k, birthday=$l, consented=$m, consentMarketing=$n, consentScreenRecorded=$o, locationTermsConsented=$p, locationTermsWithdrawn=$q, modelTrainingConsented=$r, modelTrainingConsentRecorded=$s, jaumGlyph=$t, nameSuggestions=$u)"
}
