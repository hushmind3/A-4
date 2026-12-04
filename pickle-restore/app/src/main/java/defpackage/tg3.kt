package defpackage

import java.time.Instant
import java.time.OffsetDateTime

data class tg3(
    @JvmField val a: Int, @JvmField val b: Int, @JvmField val c: Int,
    @JvmField val d: String, @JvmField val e: Int?, @JvmField val f: Boolean?,
    @JvmField val g: Int?, @JvmField val h: Int?, @JvmField val i: Map<*, *>?,
    @JvmField val j: Boolean?, @JvmField val k: String?, @JvmField val l: Int?,
    @JvmField val m: Boolean?, @JvmField val n: String?, @JvmField val o: String?,
    @JvmField val p: Boolean?, @JvmField val q: Int?, @JvmField val r: Int?,
    @JvmField val s: Boolean?, @JvmField val t: Boolean?, @JvmField val u: Int?,
    @JvmField val v: Int?
) {
    @JvmField val w: Long? = (runCatching { Instant.parse(d) }.getOrNull()
        ?: runCatching { OffsetDateTime.parse(d).toInstant() }.getOrNull())?.toEpochMilli()

    override fun hashCode(): Int {
        var result = a
        for (value in arrayOf<Any?>(b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v))
            result = 31 * result + (value?.hashCode() ?: 0)
        return result
    }
    override fun toString() =
        "CreditsState(allowance=$a, used=$b, remaining=$c, resetAt=$d, bonus=$e, exhausted=$f, ticketCredits=$g, tickets=$h, ticketsByKind=$i, ticketAutoUse=$j, period=$k, balance=$l, creditAutoUse=$m, autoUseOrder=$n, ticketOrder=$o, creditSpending=$p, inviteReward=$q, friendsReward=$r, inviteCodeClaimable=$s, friendsRewardClaimable=$t, allowanceFree=$u, allowancePlus=$v)"
}
