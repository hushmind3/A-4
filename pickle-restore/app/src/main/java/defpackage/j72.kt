package defpackage

/** Original j72.java: ChatMirrorRoomInfo with the 15 original value fields. */
data class j72(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: String,
    @JvmField val d: qd2?,
    @JvmField val e: Int,
    @JvmField val f: Int,
    @JvmField val g: String,
    @JvmField val h: Double?,
    @JvmField val i: Boolean,
    @JvmField val j: Boolean,
    @JvmField val k: Double?,
    @JvmField val l: String,
    @JvmField val m: String,
    @JvmField val n: Double?,
    @JvmField val o: Boolean
) {
    /** Original j72.b: direct room categories only. */
    fun b(): Boolean = b == "direct" || b == "character_direct" || b == "character_pair"

    companion object {
        /** Original j72.a synthetic copy helper, mask bits 32/128/512/1024. */
        @JvmStatic fun a(source: j72, muted: Boolean, pinnedAt: Double?, mask: Int): j72 =
            j72(
                source.a, source.b, source.c, source.d, source.e,
                if (mask and 32 != 0) source.f else 0,
                source.g,
                if (mask and 128 != 0) source.h else null,
                source.i,
                if (mask and 512 != 0) source.j else muted,
                if (mask and 1024 != 0) source.k else pinnedAt,
                source.l, source.m, source.n, source.o
            )
    }

    override fun toString(): String =
        "ChatMirrorRoomInfo(roomId=$a, kind=$b, title=$c, peer=$d, memberCount=$e, lastSeq=$f, role=$g, lastEventAt=$h, observer=$i, muted=$j, pinnedAt=$k, requestId=$l, requestRole=$m, peerJoinedAt=$n, extraConversationUnread=$o)"
}
