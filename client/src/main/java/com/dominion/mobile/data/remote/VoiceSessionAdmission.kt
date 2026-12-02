package com.dominion.mobile.data.remote

import com.google.gson.JsonObject
import com.google.gson.JsonParser

/** Socket connection and a matching display identity do not admit a voice peer.
 * Reconnect invalidates SID-bound admission before any media is published again.
 * Mirrors the recovered session/participant/agent/nonce/epoch boundaries, using
 * our own server protocol. It does not implement Pickle's encrypted PKD1 wire. */
class VoiceSessionAdmission(private val grant: RealtimeAdmissionGrant, private val agent: String) {
    private var admittedSids: Pair<String, String>? = null

    init { grant.verified(); require(agent.isNotBlank()) }

    @Synchronized fun invalidate() { admittedSids = null }

    @Synchronized fun allows(localSid: String?, agentSid: String?): Boolean =
        !localSid.isNullOrBlank() && !agentSid.isNullOrBlank() && admittedSids == (localSid to agentSid)

    @Synchronized fun authorize(caller: String, localSid: String?, agentSid: String?, payload: String): String {
        check(caller == agent && !localSid.isNullOrBlank() && !agentSid.isNullOrBlank())
        require(payload.length <= 4096)
        val value = JsonParser.parseString(payload).asJsonObject
        fun matches(name: String, expected: String) = value.get(name)?.let {
            it.isJsonPrimitive && it.asJsonPrimitive.isString && it.asString == expected
        } == true
        check(matches("state", "admitted") && matches("session_id", grant.sessionId) &&
            matches("participant_sid", localSid) && matches("agent_sid", agentSid) &&
            matches("nonce", grant.nonce) && matches("channel_epoch", grant.channelEpoch))
        admittedSids = localSid to agentSid
        return JsonObject().apply {
            addProperty("state", "admitted")
            addProperty("session_id", grant.sessionId)
            addProperty("channel_epoch", grant.channelEpoch)
        }.toString()
    }

    fun envelope(value: JsonObject): JsonObject = value.deepCopy().apply {
        addProperty("voice_session_id", grant.sessionId)
        addProperty("channel_epoch", grant.channelEpoch)
    }

    fun matchesEnvelope(value: JsonObject): Boolean =
        value.get("voice_session_id")?.let { it.isJsonPrimitive && it.asJsonPrimitive.isString && it.asString == grant.sessionId } == true &&
            value.get("channel_epoch")?.let { it.isJsonPrimitive && it.asJsonPrimitive.isString && it.asString == grant.channelEpoch } == true
}
