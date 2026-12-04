package defpackage

/**
 * Original dz1.java: immutable conversation projection (22 fields) and masked copy.
 * Model-backed by original j72/cz1/ez1/eq1 classes, not a placeholder.
 */
data class dz1(
    @JvmField val a: String,
    @JvmField val b: String?,
    @JvmField val c: j72?,
    @JvmField val d: String?,
    @JvmField val e: List<cz1>,
    @JvmField val f: Boolean,
    @JvmField val g: Boolean,
    @JvmField val h: Int?,
    @JvmField val i: Int,
    @JvmField val j: Int,
    @JvmField val k: Int,
    @JvmField val l: Double?,
    @JvmField val m: Boolean,
    @JvmField val n: Boolean,
    @JvmField val o: ez1?,
    @JvmField val p: Boolean,
    @JvmField val q: Boolean?,
    @JvmField val r: eq1?,
    @JvmField val s: cz1?,
    @JvmField val t: Map<*, *>,
    @JvmField val u: Boolean,
    @JvmField val v: String
) {
    /** Original synthetic state constructor, preserving networkAvailable=true. */
    constructor(characterName: String, creditsPeriod: String?, mask: Int) : this(
        characterName, null, null, null, emptyList(), false, false, null,
        0, 0, 0, null, false, true, null, false, null, null, null,
        emptyMap<Any, Any>(), false,
        if (mask and 2097152 != 0) "" else requireNotNull(creditsPeriod)
    )

    companion object {
        /** Original dz1.a copy helper for every field and its exact bit index. */
        @JvmStatic fun a(
            original: dz1,
            characterName: String?, roomId: String?, roomInfo: j72?,
            characterRoomId: String?, messages: List<cz1>?,
            hasOlderInMirror: Boolean, olderRowsHidden: Boolean, maxKnownSeq: Int?,
            readSeq: Int, unreadCount: Int, peerReadSeq: Int, peerReadAt: Double?,
            deliveryStalled: Boolean, networkAvailable: Boolean, streaming: ez1?,
            typingVisible: Boolean, typingMine: Boolean?, activity: eq1?,
            partialEntry: cz1?, deliveryLabels: Map<*, *>?,
            announcedRowsPending: Boolean, creditsPeriod: String?, mask: Int
        ): dz1 = dz1(
            if (mask and 1 != 0) original.a else requireNotNull(characterName),
            if (mask and 2 != 0) original.b else roomId,
            if (mask and 4 != 0) original.c else roomInfo,
            if (mask and 8 != 0) original.d else characterRoomId,
            if (mask and 16 != 0) original.e else requireNotNull(messages),
            if (mask and 32 != 0) original.f else hasOlderInMirror,
            if (mask and 64 != 0) original.g else olderRowsHidden,
            if (mask and 128 != 0) original.h else maxKnownSeq,
            if (mask and 256 != 0) original.i else readSeq,
            if (mask and 512 != 0) original.j else unreadCount,
            if (mask and 1024 != 0) original.k else peerReadSeq,
            if (mask and 2048 != 0) original.l else peerReadAt,
            if (mask and 4096 != 0) original.m else deliveryStalled,
            if (mask and 8192 != 0) original.n else networkAvailable,
            if (mask and 16384 != 0) original.o else streaming,
            if (mask and 32768 != 0) original.p else typingVisible,
            if (mask and 65536 != 0) original.q else typingMine,
            if (mask and 131072 != 0) original.r else activity,
            if (mask and 262144 != 0) original.s else partialEntry,
            if (mask and 524288 != 0) original.t else requireNotNull(deliveryLabels),
            if (mask and 1048576 != 0) original.u else announcedRowsPending,
            if (mask and 2097152 != 0) original.v else requireNotNull(creditsPeriod)
        )
    }

    override fun toString(): String =
        "State(characterName=$a, roomId=$b, roomInfo=$c, characterRoomId=$d, messages=$e, hasOlderInMirror=$f, olderRowsHidden=$g, maxKnownSeq=$h, readSeq=$i, unreadCount=$j, peerReadSeq=$k, peerReadAt=$l, deliveryStalled=$m, networkAvailable=$n, streaming=$o, typingVisible=$p, typingMine=$q, activity=$r, partialEntry=$s, deliveryLabels=$t, announcedRowsPending=$u, creditsPeriod=$v)"
}
