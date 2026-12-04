package defpackage

import java.util.ArrayList

data class q66(
    @JvmField val a: String, @JvmField val b: Boolean,
    @JvmField val c: Int, @JvmField val d: Int,
    @JvmField val e: ArrayList<*>, @JvmField val f: Int,
    @JvmField val g: String, @JvmField val h: ArrayList<*>,
    @JvmField val i: Boolean, @JvmField val j: List<*>,
    @JvmField val k: Int, @JvmField val l: Int
) {
    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any>(b,c,d,e,f,g,h,i,j,k,l)) result = 31 * result + value.hashCode()
        return result
    }
    override fun toString() =
        "JellyRewards(day=$a, checkinAvailable=$b, checkinAmount=$c, talkSeconds=$d, talkMilestones=$e, talkClaimable=$f, friendsRewardDay=$g, notices=$h, purchaseGranted=$i, levelMilestones=$j, nextLevelRewardLevel=$k, nextLevelRewardAmount=$l)"
}
