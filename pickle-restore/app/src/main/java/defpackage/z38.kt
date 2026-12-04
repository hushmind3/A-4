package defpackage

data class z38(
    @JvmField val a: Boolean,
    @JvmField val b: Boolean,
    @JvmField val c: Boolean,
    @JvmField val d: Boolean,
    @JvmField val e: Boolean,
    @JvmField val f: Boolean,
    @JvmField val g: Boolean,
    @JvmField val h: Boolean,
    @JvmField val i: Boolean,
    @JvmField val j: Boolean,
    @JvmField val k: Boolean
) {
    constructor() : this(false, false, false, false, false, true, false, true, false, false, false)

    override fun hashCode(): Int {
        var result = java.lang.Boolean.hashCode(a)
        for (value in booleanArrayOf(b,c,d,e,f,g,h,i,j,k)) result = 31 * result + java.lang.Boolean.hashCode(value)
        return result
    }
    override fun toString() =
        "OnboardingFlowControls(takeoffTripod=$a, takeoffOrbit=$b, takeoff=$c, floatingSpeech=$d, landOnWorld=$e, welcomeChatAtMemory=$f, welcomeChatAtClaim=$g, worldTourSkip=$h, worldTourFeedCamera=$i, claimOpensChat=$j, stageBootWait=$k)"
}
