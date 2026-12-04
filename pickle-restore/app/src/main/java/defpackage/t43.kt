package defpackage

// Original t43: 67 ordered fields and all three optimized copy masks.
data class t43(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: Boolean,
    @JvmField val d: String,
    @JvmField val e: Int,
    @JvmField val f: Map<*,*>,
    @JvmField val g: Map<*,*>,
    @JvmField val h: Boolean,
    @JvmField val i: List<*>,
    @JvmField val j: String?,
    @JvmField val k: tg3?,
    @JvmField val l: String,
    @JvmField val m: qp1?,
    @JvmField val n: Boolean,
    @JvmField val o: String,
    @JvmField val p: String?,
    @JvmField val q: String,
    @JvmField val r: kp1,
    @JvmField val s: String,
    @JvmField val t: String,
    @JvmField val u: String,
    @JvmField val v: String,
    @JvmField val w: String,
    @JvmField val x: String,
    @JvmField val y: Int,
    @JvmField val z: Int?,
    @JvmField val A: String,
    @JvmField val B: Double,
    @JvmField val C: Double,
    @JvmField val D: Double,
    @JvmField val E: Int?,
    @JvmField val F: Boolean,
    @JvmField val G: Int?,
    @JvmField val H: q66?,
    @JvmField val I: Int,
    @JvmField val J: String,
    @JvmField val K: String,
    @JvmField val L: String,
    @JvmField val M: Boolean,
    @JvmField val N: Boolean,
    @JvmField val O: Boolean,
    @JvmField val P: Boolean,
    @JvmField val Q: Boolean,
    @JvmField val R: Boolean,
    @JvmField val S: Boolean,
    @JvmField val T: List<v96>,
    @JvmField val U: Boolean,
    @JvmField val V: List<*>,
    @JvmField val W: Map<*,*>,
    @JvmField val X: Set<*>,
    @JvmField val Y: List<*>,
    @JvmField val Z: String,
    @JvmField val a0: List<*>,
    @JvmField val b0: z38,
    @JvmField val c0: String,
    @JvmField val d0: String?,
    @JvmField val e0: String?,
    @JvmField val f0: String?,
    @JvmField val g0: String,
    @JvmField val h0: String?,
    @JvmField val i0: List<*>,
    @JvmField val j0: x61?,
    @JvmField val k0: Boolean,
    @JvmField val l0: m4c?,
    @JvmField val m0: i27?,
    @JvmField val n0: String,
    @JvmField val o0: String
) {
    fun b(): v96 = T.firstOrNull { it.h("reconsent_required")?.f() == true } ?: r96.a

    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any?>(b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v,w,x,y,z,A,B,C,D,E,F,G,H,I,J,K,L,M,N,O,P,Q,R,S,T,U,V,W,X,Y,Z,a0,b0,c0,d0,e0,f0,g0,h0,i0,j0,k0,l0,m0,n0,o0)) result = 31 * result + (value?.hashCode() ?: 0)
        return result
    }

    override fun toString(): String =
        "SessionValues(" +
        "sessionId=$a" +
        ", room=$b" +
        ", testerEligible=$c" +
        ", plan=$d" +
        ", planRank=$e" +
        ", plans=$f" +
        ", consumables=$g" +
        ", planReceived=$h" +
        ", storeProductIds=$i" +
        ", storeAccountToken=$j" +
        ", credits=$k" +
        ", characterName=$l" +
        ", characterStatus=$m" +
        ", characterStatusReceived=$n" +
        ", characterAvatarUrl=$o" +
        ", critterAvatarUrl=$p" +
        ", characterVoice=$q" +
        ", characterBodyKind=$r" +
        ", characterJaumGlyph=$s" +
        ", characterJaumMaterial=$t" +
        ", characterJaumColor=$u" +
        ", characterSolidColor=$v" +
        ", characterCritterSpeciesName=$w" +
        ", characterCritterDrawnAt=$x" +
        ", characterJarsRemaining=$y" +
        ", characterJaumPortraitVersion=$z" +
        ", characterMapVisibility=$A" +
        ", characterRoamRadiusM=$B" +
        ", characterRoamRadiusMi=$C" +
        ", characterOutingRadiusM=$D" +
        ", energyPct=$E" +
        ", energyExhausted=$F" +
        ", jellyCount=$G" +
        ", jellyRewards=$H" +
        ", subagentsRunning=$I" +
        ", activeTaskTitle=$J" +
        ", activeTaskKind=$K" +
        ", market=$L" +
        ", consentScreenRecorded=$M" +
        ", marketChangeConsentSheetEnabled=$N" +
        ", locationConsentRequired=$O" +
        ", locationConsentEnforced=$P" +
        ", locationTermsConsented=$Q" +
        ", locationTermsWithdrawn=$R" +
        ", locationConsentNudgesEnabled=$S" +
        ", legalDocuments=$T" +
        ", legalUpdatesPending=$U" +
        ", reconsentRequiredKinds=$V" +
        ", flags=$W" +
        ", seenFlags=$X" +
        ", nameSuggestions=$Y" +
        ", firstMeetingGreeting=$Z" +
        ", firstMeetingGreetingLines=$a0" +
        ", onboardingFlow=$b0" +
        ", firstDiaryPath=$c0" +
        ", displayName=$d0" +
        ", handle=$e0" +
        ", profileAvatarUrl=$f0" +
        ", bio=$g0" +
        ", profileUrl=$h0" +
        ", links=$i0" +
        ", callEntrySound=$j0" +
        ", callExitSettling=$k0" +
        ", videoAttachmentPolicy=$l0" +
        ", locationOverride=$m0" +
        ", characterBubbleTint=$n0" +
        ", characterBodyTintDark=$o0)"

    companion object {
        @JvmStatic fun a(
            old: t43,
            a: String?,
            b: String?,
            c: Boolean,
            d: String?,
            e: Int,
            f: Map<*,*>?,
            g: Map<*,*>?,
            i: List<*>?,
            j: String?,
            k: tg3?,
            l: String?,
            m: qp1?,
            o: String?,
            p: String?,
            q: String?,
            r: kp1?,
            s: String?,
            t: String?,
            u: String?,
            v: String?,
            w: String?,
            x: String?,
            y: Int,
            z: Int?,
            A: String?,
            B: Double,
            C: Double,
            D: Double,
            E: Int?,
            F: Boolean,
            G: Int?,
            H: q66?,
            I: Int,
            J: String?,
            K: String?,
            L: String?,
            M: Boolean,
            N: Boolean,
            O: Boolean,
            P: Boolean,
            Q: Boolean,
            R: Boolean,
            S: Boolean,
            T: List<v96>?,
            U: Boolean,
            V: List<*>?,
            W: Map<*,*>?,
            X: LinkedHashSet<*>?,
            Y: List<*>?,
            Z: String?,
            a0: List<*>?,
            b0: z38?,
            c0: String?,
            d0: String?,
            e0: String?,
            f0: String?,
            g0: String?,
            h0: String?,
            i0: List<*>?,
            j0: x61?,
            k0: Boolean,
            l0: m4c?,
            m0: i27?,
            n0: String?,
            o0: String?,
            mask1: Int, mask2: Int, mask3: Int
        ): t43 = t43(
            if (mask1 and 1 != 0) old.a else a!!,
            if (mask1 and 2 != 0) old.b else b!!,
            if (mask1 and 4 != 0) old.c else c,
            if (mask1 and 8 != 0) old.d else d!!,
            if (mask1 and 16 != 0) old.e else e,
            if (mask1 and 32 != 0) old.f else f!!,
            if (mask1 and 64 != 0) old.g else g!!,
            if (mask1 and 128 != 0) old.h else true,
            if (mask1 and 256 != 0) old.i else i!!,
            if (mask1 and 512 != 0) old.j else j,
            if (mask1 and 1024 != 0) old.k else k,
            if (mask1 and 2048 != 0) old.l else l!!,
            if (mask1 and 4096 != 0) old.m else m,
            if (mask1 and 8192 != 0) old.n else true,
            if (mask1 and 16384 != 0) old.o else o!!,
            if (mask1 and 32768 != 0) old.p else p,
            if (mask1 and 65536 != 0) old.q else q!!,
            if (mask1 and 131072 != 0) old.r else r!!,
            if (mask1 and 262144 != 0) old.s else s!!,
            if (mask1 and 524288 != 0) old.t else t!!,
            if (mask1 and 1048576 != 0) old.u else u!!,
            if (mask1 and 2097152 != 0) old.v else v!!,
            if (mask1 and 4194304 != 0) old.w else w!!,
            if (mask1 and 8388608 != 0) old.x else x!!,
            if (mask1 and 16777216 != 0) old.y else y,
            if (mask1 and 33554432 != 0) old.z else z,
            if (mask1 and 67108864 != 0) old.A else A!!,
            if (mask1 and 134217728 != 0) old.B else B,
            if (mask1 and 268435456 != 0) old.C else C,
            if (mask1 and 536870912 != 0) old.D else D,
            if (mask1 and 1073741824 != 0) old.E else E,
            if (mask1 and Int.MIN_VALUE != 0) old.F else F,
            if (mask2 and 1 != 0) old.G else G,
            if (mask2 and 2 != 0) old.H else H,
            if (mask2 and 4 != 0) old.I else I,
            if (mask2 and 8 != 0) old.J else J!!,
            if (mask2 and 16 != 0) old.K else K!!,
            if (mask2 and 32 != 0) old.L else L!!,
            if (mask2 and 64 != 0) old.M else M,
            if (mask2 and 128 != 0) old.N else N,
            if (mask2 and 256 != 0) old.O else O,
            if (mask2 and 512 != 0) old.P else P,
            if (mask2 and 1024 != 0) old.Q else Q,
            if (mask2 and 2048 != 0) old.R else R,
            if (mask2 and 4096 != 0) old.S else S,
            if (mask2 and 8192 != 0) old.T else T!!,
            if (mask2 and 16384 != 0) old.U else U,
            if (mask2 and 32768 != 0) old.V else V!!,
            if (mask2 and 65536 != 0) old.W else W!!,
            if (mask2 and 131072 != 0) old.X else X!!,
            if (mask2 and 262144 != 0) old.Y else Y!!,
            if (mask2 and 524288 != 0) old.Z else Z!!,
            if (mask2 and 1048576 != 0) old.a0 else a0!!,
            if (mask2 and 2097152 != 0) old.b0 else b0!!,
            if (mask2 and 4194304 != 0) old.c0 else c0!!,
            if (mask2 and 8388608 != 0) old.d0 else d0,
            if (mask2 and 16777216 != 0) old.e0 else e0,
            if (mask2 and 33554432 != 0) old.f0 else f0,
            if (mask2 and 67108864 != 0) old.g0 else g0!!,
            if (mask2 and 134217728 != 0) old.h0 else h0,
            if (mask2 and 268435456 != 0) old.i0 else i0!!,
            if (mask2 and 536870912 != 0) old.j0 else j0,
            if (mask2 and 1073741824 != 0) old.k0 else k0,
            if (mask2 and Int.MIN_VALUE != 0) old.l0 else l0,
            if (mask3 and 1 != 0) old.m0 else m0,
            if (mask3 and 2 != 0) old.n0 else n0!!,
            if (mask3 and 4 != 0) old.o0 else o0!!
        )
    }
}
