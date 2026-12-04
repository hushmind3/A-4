package defpackage

data class u43(
    @JvmField val a: q43,
    @JvmField val b: on4,
    @JvmField val c: uga,
    @JvmField val d: Boolean,
    @JvmField val e: Boolean,
    @JvmField val f: Boolean,
    @JvmField val g: Boolean,
    @JvmField val h: Boolean,
    @JvmField val i: s43,
    @JvmField val j: Boolean,
    @JvmField val k: x48,
    @JvmField val l: t43
) {
    constructor(firstMeeting: Boolean, mask: Int) : this(
        q43.a,on4.a,oga.a,false,false,false,false,
        if (mask and 128 != 0) false else firstMeeting,
        s43.a,false,x48.CHAT_ROOM,t43(
            "", "", false, "", 0, emptyMap<Any?, Any?>(), emptyMap<Any?, Any?>(), false,
            emptyList<Nothing>(), null, null, "", null, false, "", null,
            "", kp1.fromWire(null), "", "", "", "", "", "",
            0, null, "", 0.0, 0.0, 0.0, null, false,
            null, null, 0, "", "", "", false, true,
            false, false, false, false, false, emptyList<Nothing>(), false, emptyList<Nothing>(),
            emptyMap<Any?, Any?>(), emptySet<Nothing>(), emptyList<Nothing>(), "", emptyList<Nothing>(), z38(), "", null,
            null, null, "", null, emptyList<Nothing>(), null, false, null,
            null, "", ""
        )
    )

    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any>(b,c,d,e,f,g,h,i,j,k,l)) result = 31 * result + value.hashCode()
        return result
    }
    override fun toString() = "State(bootPhase=$a, establishmentDisplay=$b, establishmentPhase=$c, agentRejoinWaiting=$d, sessionSuperseded=$e, networkPathUnavailable=$f, roomConnected=$g, firstMeetingActive=$h, firstReplyState=$i, firstMeetingHandover=$j, firstMeetingLanding=$k, session=$l)"
    companion object {
        @JvmStatic fun a(old: u43, a: q43?, b: on4?, c: uga?, d: Boolean,
                         e: Boolean, f: Boolean, g: Boolean, i: s43?, j: Boolean,
                         k: x48?, l: t43?, mask: Int): u43 = u43(
            if (mask and 1 != 0) old.a else a!!,
            if (mask and 2 != 0) old.b else b!!,
            if (mask and 4 != 0) old.c else c!!,
            if (mask and 8 != 0) old.d else d,
            if (mask and 16 != 0) old.e else e,
            if (mask and 32 != 0) old.f else f,
            if (mask and 64 != 0) old.g else g,
            if (mask and 128 != 0) old.h else false,
            if (mask and 256 != 0) old.i else i!!,
            if (mask and 512 != 0) old.j else j,
            if (mask and 1024 != 0) old.k else k!!,
            if (mask and 2048 != 0) old.l else l!!
        )
    }
}
