package defpackage

import java.util.Locale
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Original q7.l/o request contract. The authenticated e6 request implementation
 * is supplied by the account layer; no alternative authentication is introduced.
 */
interface ActionLedgerTransport {
    suspend fun o(id: UUID, kind: String, payload: Map<*, *>?): ByteArray
    suspend fun l(id: UUID): ByteArray
}

/** Original m80.java, shared in-call state. */
class m80 {
    @JvmField val a: AtomicBoolean
    constructor() { a = AtomicBoolean(false) }
    constructor(inCall: Boolean) { a = AtomicBoolean(inCall) }
}

class ActionLedgerHttpTransport(
    private val request: suspend (method: String, path: String, body: ByteArray?) -> ByteArray,
    private val callState: m80
) : ActionLedgerTransport {
    override suspend fun o(id: UUID, kind: String, payload: Map<*, *>?): ByteArray {
        val values = LinkedHashMap<String, v96>()
        for ((key, value) in payload!!) {
            values[key as String] = value as v96
        }
        val body = t96(linkedMapOf(
            "action_id" to u96(id.toString().lowercase(Locale.ROOT)),
            "kind" to u96(kind),
            "payload" to t96(values),
            "in_call" to p96(callState.a.get())
        )).a()
        return request("POST", "api/actions", body)
    }

    override suspend fun l(id: UUID): ByteArray =
        request("GET", "api/actions/" + id.toString().lowercase(Locale.ROOT), null)
}
