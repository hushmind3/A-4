package defpackage

interface uga {
    fun getName(): String {
        if (equals(oga.a)) return "idle"
        if (equals(sga.a)) return "suspended"
        if (equals(qga.a)) return "standby"
        if (equals(tga.a)) return "waiting_for_network"
        if (equals(pga.a)) return "requesting"
        if (equals(mga.a)) return "connecting"
        if (equals(kga.a)) return "backing_off"
        if (equals(iga.a)) return "awaiting_agent"
        if (equals(nga.a)) return "established"
        if (equals(jga.a)) return "awaiting_removal_reason"
        if (equals(rga.a)) return "superseded"
        if (this !is lga) throw NoWhenBranchMatchedException()
        return when (a.ordinal) {
            0 -> "blocked_update_required"
            1 -> "blocked_onboarding_required"
            else -> throw NoWhenBranchMatchedException()
        }
    }
}
