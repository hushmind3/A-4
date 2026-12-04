package defpackage

/** Original u7/s7/t7: account entry state. */
interface u7
class s7(@JvmField val a: String) : u7 {
    override fun equals(other: Any?) = this === other || (other is s7 && a == other.a)
    override fun hashCode() = a.hashCode()
    override fun toString() = "Flow(step=$a)"
}
class t7 : u7 {
    companion object { @JvmField val a = t7() }
    override fun equals(other: Any?) = this === other || other is t7
    override fun hashCode() = -1476239128
    override fun toString() = "Session"
}

/** Original u38.java and u0f.c: all 22 onboarding facts. */
data class u38(
    @JvmField val a: String = "",
    @JvmField val b: Boolean = false,
    @JvmField val c: String = "",
    @JvmField val d: String = "",
    @JvmField val e: Boolean = false,
    @JvmField val f: Boolean = false,
    @JvmField val g: String = "",
    @JvmField val h: String = "",
    @JvmField val i: String = "",
    @JvmField val j: Boolean = false,
    @JvmField val k: String = "",
    @JvmField val l: String = "",
    @JvmField val m: Boolean = false,
    @JvmField val n: Boolean = false,
    @JvmField val o: Boolean = false,
    @JvmField val p: Boolean = false,
    @JvmField val q: Boolean = false,
    @JvmField val r: List<String> = emptyList(),
    @JvmField val s: Boolean = false,
    @JvmField val t: Boolean = false,
    @JvmField val u: String = "",
    @JvmField val v: List<String> = emptyList()
) {
    constructor(
        region: String?, waitlisted: Boolean, phone: String?, place: String?,
        invite: Boolean, named: Boolean, character: String?, display: String?, bio: String?,
        avatar: Boolean, suspension: String?, birthday: String?, consent: Boolean,
        marketing: Boolean, screen: Boolean, location: Boolean, withdrawn: Boolean,
        training: Boolean, trainingRecorded: Boolean, glyph: String?,
        suggestions: ArrayList<String>?, mask: Int
    ) : this(
        if (mask and 1 != 0) "" else region!!,
        mask and 2 == 0 && waitlisted,
        if (mask and 4 != 0) "" else phone!!,
        if (mask and 8 != 0) "" else place!!,
        mask and 16 == 0 && invite,
        mask and 32 == 0 && named,
        if (mask and 64 != 0) "" else character!!,
        if (mask and 128 != 0) "" else display!!,
        if (mask and 256 != 0) "" else bio!!,
        mask and 512 == 0 && avatar,
        if (mask and 1024 != 0) "" else suspension!!,
        if (mask and 2048 != 0) "" else birthday!!,
        mask and 4096 == 0 && consent,
        mask and 8192 == 0 && marketing,
        mask and 16384 == 0 && screen,
        mask and 32768 == 0 && location,
        mask and 65536 == 0 && withdrawn,
        emptyList(),
        mask and 262144 == 0 && training,
        mask and 524288 == 0 && trainingRecorded,
        if (mask and 1048576 != 0) "" else glyph!!,
        if (mask and 2097152 != 0) emptyList() else suggestions!!
    )
    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in listOf(b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v)) {
            result = 31 * result + value.hashCode()
        }
        return result
    }
    override fun toString() = "OnboardingFacts(regionName=$a, regionWaitlistJoined=$b, regionWaitlistPhone=$c, regionWaitlistPlace=$d, inviteWaitlistJoined=$e, characterNamed=$f, characterName=$g, displayName=$h, bio=$i, profileAvatarPresent=$j, suspensionReason=$k, birthday=$l, consented=$m, consentMarketing=$n, consentScreenRecorded=$o, locationTermsConsented=$p, locationTermsWithdrawn=$q, reconsentRequiredKinds=$r, modelTrainingConsented=$s, modelTrainingConsentRecorded=$t, jaumGlyph=$u, nameSuggestions=$v)"
}

/** Original k8.java and i1c.d: validated account snapshot. */
data class k8(
    @JvmField val a: String,
    @JvmField val b: Long?,
    @JvmField val c: Int,
    @JvmField val d: u7,
    @JvmField val e: u38,
    @JvmField val f: String?,
    @JvmField val g: String
) {
    override fun toString() = "AccountStateSnapshot(userId=$a, accountLineage=$b, accountRev=$c, entry=$d, facts=$e, market=$f, characterRoomId=$g)"
}

object AccountStateSnapshotDecoder {
    @JvmStatic fun facts(fields: Map<String, v96>): u38 {
        fun text(key: String) = fields[key]?.e() ?: ""
        fun flag(key: String) = fields[key]?.f() ?: false
        return u38(
            text("region_name"), flag("region_waitlist_joined"), text("region_waitlist_phone"),
            text("region_waitlist_place"), flag("invite_waitlist_joined"), flag("character_named"),
            text("character_name"), text("display_name"), text("bio"), flag("profile_avatar_present"),
            text("suspension_reason"), text("birthday"), flag("consented"), flag("consent_marketing"),
            flag("consent_screen_recorded"), flag("location_terms_consented"), flag("location_terms_withdrawn"),
            fields["reconsent_required_kinds"]?.b()?.mapNotNull { it.e() } ?: emptyList(),
            flag("model_training_consented"), flag("model_training_consent_recorded"),
            text("jaum_glyph"),
            fields["name_suggestions"]?.b()?.mapNotNull { it.h("name")?.e() } ?: emptyList()
        )
    }

    @JvmStatic fun decode(value: v96?): k8? {
        val fields = value?.d() ?: return null
        val user = fields["user_id"]?.e()?.takeIf { it.isNotEmpty() } ?: return null
        val revision = fields["account_rev"]?.c()?.toInt() ?: return null
        val rawEntry = fields["entry"]?.e() ?: return null
        val entry = when {
            rawEntry == "session" -> t7.a
            rawEntry.startsWith("flow:") && rawEntry.length > 5 -> s7(rawEntry.removePrefix("flow:"))
            else -> return null
        }
        val onboarding = fields["onboarding"]?.d() ?: return null
        return k8(user, fields["account_lineage"]?.c()?.toLong(), revision, entry,
            facts(onboarding), fields["market"]?.e(), fields["character_room_id"]?.e() ?: "")
    }
}
