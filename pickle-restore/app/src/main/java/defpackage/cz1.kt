package defpackage

/**
 * Original cz1.java ChatFeedEntry.
 * All 38 stored fields, both constructors, copy-mask helper and query methods.
 * az1 markdown/part parser is an independent original dependency still awaiting restoration.
 */
data class cz1(
    @JvmField val a: String,
    @JvmField val b: bz1,
    @JvmField val c: String,
    @JvmField val d: Double,
    @JvmField val e: Int,
    @JvmField val f: Boolean?,
    @JvmField val g: qd2?,
    @JvmField val h: co2?,
    @JvmField val i: Int?,
    @JvmField val j: String?,
    @JvmField val k: List<*>,
    @JvmField val l: List<*>,
    @JvmField val m: List<*>,
    @JvmField val n: List<*>?,
    @JvmField val o: Map<*, *>,
    @JvmField val p: Map<*, *>,
    @JvmField val q: Map<*, *>,
    @JvmField val r: Map<*, *>,
    @JvmField val s: Map<*, *>,
    @JvmField val t: Map<*, *>,
    @JvmField val u: Map<*, *>?,
    @JvmField val v: gf2?,
    @JvmField val w: tl2?,
    @JvmField val x: Boolean,
    @JvmField val y: Boolean?,
    @JvmField val z: List<*>,
    @JvmField val A: Set<*>,
    @JvmField val B: Boolean,
    @JvmField val C: bh?,
    @JvmField val D: String,
    @JvmField val E: String?,
    @JvmField val F: List<*>,
    @JvmField val G: String?,
    @JvmField val H: g72,
    @JvmField val I: String?,
    @JvmField val J: String?,
    @JvmField val K: u5b?,
    @JvmField val L: Boolean
) {
    /**
     * Original synthetic 26-argument entry constructor.
     * The R8 bit masks govern only fields listed in the original Java/Smali.
     */
    constructor(
        id: String, role: bz1, text: String, at: Double, duration: Int,
        mine: Boolean?, sender: qd2?, system: co2?, seq: Int?, channel: String?,
        attachments: ArrayList<*>?, files: ArrayList<*>?, pages: List<*>?,
        partTexts: ArrayList<*>?,
        inlineImages: Map<*, *>?, inlineFiles: Map<*, *>?, inlinePages: Map<*, *>?,
        appReferenceTitles: Map<*, *>?, appReferenceCards: Map<*, *>?,
        imageMeta: Map<*, *>?, disclosure: Map<*, *>?,
        replyTo: gf2?, context: tl2?, request: bh?, subagent: u5b?,
        mask: Int, mask2: Int
    ) : this(
        id, role, text, at,
        if (mask and 16 != 0) 0 else duration,
        if (mask and 32 != 0) null else mine,
        if (mask and 64 != 0) null else sender,
        if (mask and 128 != 0) null else system,
        seq, channel,
        if (mask and 1024 != 0) emptyList<Any>() else requireNotNull(attachments),
        if (mask and 2048 != 0) emptyList<Any>() else requireNotNull(files),
        if (mask and 4096 != 0) emptyList<Any>() else requireNotNull(pages),
        if (mask and 8192 != 0) null else partTexts,
        if (mask and 16384 != 0) emptyMap<Any, Any>() else requireNotNull(inlineImages),
        if (mask and 32768 != 0) emptyMap<Any, Any>() else requireNotNull(inlineFiles),
        if (mask and 65536 != 0) emptyMap<Any, Any>() else requireNotNull(inlinePages),
        if (mask and 131072 != 0) emptyMap<Any, Any>() else requireNotNull(appReferenceTitles),
        if (mask and 262144 != 0) emptyMap<Any, Any>() else requireNotNull(appReferenceCards),
        if (mask and 524288 != 0) emptyMap<Any, Any>() else requireNotNull(imageMeta),
        if (mask and 1048576 != 0) null else disclosure,
        if (mask and 2097152 != 0) null else replyTo,
        if (mask and 4194304 != 0) null else context,
        false, null, emptyList<Any>(), emptySet<Any>(), false,
        if (mask and 268435456 != 0) null else request,
        "pending", null, emptyList<Any>(), null,
        g72.SYNC, null, null,
        if (mask2 and 16 != 0) null else subagent,
        false
    )

    /** True when this entry is a user message. Original cz1.e(). */
    fun e(): Boolean = b == bz1.USER

    /** Original cz1.d(). */
    fun d(): Boolean = e() && f == false

    /** Original cz1.b(): hides only action parts that remain undisclosed. */
    fun b(): Boolean {
        if ((b.a != "call" && b.a != "agent_request" && j != "chat") || B) return false
        if (A.isEmpty()) return true
        val parts = az1.a(this)
        if (parts.isEmpty()) return false
        return parts.any { !az1.b(this, it as zy1) }
    }

    /** Original cz1.c(): counts the actual rendered parts for each role. */
    fun c(): Int {
        if (b.a == "call" || b.a == "agent_request" || j == "chat") {
            when (b) {
                bz1.ASSISTANT -> return az1.a(this).size
                bz1.AGENT_REQUEST -> return 1
                bz1.USER -> if (f == false) {
                    return (if (c.isNotEmpty()) 1 else 0) +
                        (if (k.isNotEmpty() || l.isNotEmpty()) 1 else 0)
                }
                else -> Unit
            }
        }
        return 0
    }

    companion object {
        /** Original cz1.a two-mask synthetic copy helper. */
        @JvmStatic fun a(
            original: cz1, sender: qd2?, appReferenceCards: Map<*, *>?,
            replyQuotesMine: Boolean?, reactions: List<*>?, hiddenParts: Set<*>?,
            requestState: String?, optionId: String?, optionIds: List<*>?,
            answerScreenshot: String?, origin: g72?,
            sendState: String?, sendError: String?, mask: Int, mask2: Int
        ): cz1 = cz1(
            original.a, original.b, original.c, original.d, original.e,
            original.f,
            if (mask and 64 != 0) original.g else sender,
            original.h, original.i, original.j,
            original.k, original.l, original.m, original.n,
            original.o, original.p, original.q, original.r,
            if (mask and 262144 != 0) original.s else requireNotNull(appReferenceCards),
            original.t, original.u, original.v, original.w,
            if (mask and 8388608 != 0) original.x else true,
            if (mask and 16777216 != 0) original.y else replyQuotesMine,
            if (mask and 33554432 != 0) original.z else requireNotNull(reactions),
            if (mask and 67108864 != 0) original.A else requireNotNull(hiddenParts),
            if (mask and 134217728 != 0) original.B else true,
            original.C,
            if (mask and 536870912 != 0) original.D else requireNotNull(requestState),
            if (mask and 1073741824 != 0) original.E else optionId,
            if (mask and Int.MIN_VALUE != 0) original.F else requireNotNull(optionIds),
            if (mask2 and 1 != 0) original.G else answerScreenshot,
            if (mask2 and 2 != 0) original.H else requireNotNull(origin),
            if (mask2 and 4 != 0) original.I else sendState,
            if (mask2 and 8 != 0) original.J else sendError,
            original.K,
            if (mask2 and 32 != 0) original.L else true
        )
    }

    override fun toString(): String =
        "ChatFeedEntry(id=$a, role=$b, text=$c, at=$d, durationS=$e, mine=$f, sender=$g, system=$h, seq=$i, channel=$j, attachments=$k, files=$l, pages=$m, partTexts=$n, inlineImages=$o, inlineFiles=$p, inlinePages=$q, appReferenceTitles=$r, appReferenceCards=$s, imageMeta=$t, disclosure=$u, replyTo=$v, context=$w, replyQuoteHidden=$x, replyQuotesMine=$y, reactions=$z, hiddenParts=$A, hidden=$B, request=$C, requestState=$D, optionId=$E, optionIds=$F, answerScreenshot=$G, origin=$H, sendState=$I, sendError=$J, subagent=$K, partial=$L)"
}
