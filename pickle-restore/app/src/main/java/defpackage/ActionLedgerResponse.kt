package defpackage

import java.util.UUID

/** Original bb.java: action ledger acknowledgement or settled result. */
interface bb

/** Original ab.java: terminal action result. */
class ab(@JvmField val a: kcb) : bb {
    override fun equals(other: Any?): Boolean =
        this === other || (other is ab && a == other.a)
    override fun hashCode(): Int = a.hashCode()
    override fun toString(): String = "Settled(result=$a)"
}

/** Original za.java: accepted/running action, with optional server timeout. */
class za(@JvmField val a: Int?) : bb {
    override fun equals(other: Any?): Boolean =
        this === other || (other is za && a == other.a)
    override fun hashCode(): Int = a?.hashCode() ?: 0
    override fun toString(): String = "Accepted(timeoutMs=$a)"
}

/**
 * App-owned gr2.w(Map) and p9.b(byte[]) wire branches.
 * gr2 is an R8 mixed SDK class; only the application-owned decoder is extracted.
 */
object ActionLedgerResponse {
    @JvmStatic
    fun w(fields: Map<String, v96>): bb? =
        when (val status = fields["status"]?.e()) {
            "accepted", "running" -> za(fields["timeout_ms"]?.c()?.toInt())
            "ok", "error" -> ab(kcb(
                status,
                fields["error"]?.e(),
                fields["message"]?.e(),
                fields["data"]?.d()
            ))
            "lost" -> ab(kcb("error", "lost", null, 12))
            else -> null
        }

    /**
     * The event's action_id is parsed before any dispatch.
     * The caller owns its pending-action map and synchronization, just as p9 does.
     * Cue events cannot settle an action, and nonterminal states are ignored.
     */
    @JvmStatic
    fun dispatch(
        bytes: ByteArray,
        onCue: (UUID, Double) -> Unit,
        onSettled: (UUID, kcb) -> Unit
    ) {
        val fields = q96.c(bytes)?.d() ?: return
        val idText = fields["action_id"]?.e() ?: return
        val id = runCatching { UUID.fromString(idText) }.getOrNull() ?: return
        if (fields["status"]?.e() == "cue") {
            val seconds = fields["playout_s"]?.c() ?: return
            onCue(id, seconds)
            return
        }
        val result = w(fields) as? ab ?: return
        onSettled(id, result.a)
    }
}
