package defpackage

/** Original p44.java LiveKit disconnect reasons (ordinal and static names preserved). */
enum class p44 {
    UNKNOWN_REASON, CLIENT_INITIATED, DUPLICATE_IDENTITY, SERVER_SHUTDOWN,
    PARTICIPANT_REMOVED, ROOM_DELETED, STATE_MISMATCH, JOIN_FAILURE,
    MIGRATION, SIGNAL_CLOSE, ROOM_CLOSED, USER_UNAVAILABLE,
    USER_REJECTED, SIP_TRUNK_FAILURE, CONNECTION_TIMEOUT, MEDIA_FAILURE;

    companion object {
        @JvmField val a = UNKNOWN_REASON
        @JvmField val b = CLIENT_INITIATED
        @JvmField val c = DUPLICATE_IDENTITY
        @JvmField val d = SERVER_SHUTDOWN
        @JvmField val e = PARTICIPANT_REMOVED
        @JvmField val f = ROOM_DELETED
        @JvmField val g = STATE_MISMATCH
        @JvmField val X = JOIN_FAILURE
        @JvmField val Y = MIGRATION
        @JvmField val Z = SIGNAL_CLOSE
        @JvmField val y1 = ROOM_CLOSED
        @JvmField val z1 = USER_UNAVAILABLE
        @JvmField val A1 = USER_REJECTED
        @JvmField val B1 = SIP_TRUNK_FAILURE
        @JvmField val C1 = CONNECTION_TIMEOUT
        @JvmField val D1 = MEDIA_FAILURE
        @JvmField val E1 = values()
    }
}
