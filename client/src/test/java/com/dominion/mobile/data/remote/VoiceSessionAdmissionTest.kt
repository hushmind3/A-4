package com.dominion.mobile.data.remote

import com.google.gson.JsonObject
import org.junit.Assert.*
import org.junit.Test

class VoiceSessionAdmissionTest {
    private val grant = RealtimeAdmissionGrant("00000000-0000-0000-0000-000000000001",
        "00000000-0000-0000-0000-000000000002", "n".repeat(43), "mobile-00000000-0000-0000")
    private fun payload() = JsonObject().apply {
        addProperty("state", "admitted"); addProperty("session_id", grant.sessionId)
        addProperty("channel_epoch", grant.channelEpoch); addProperty("nonce", grant.nonce)
        addProperty("participant_sid", "PA_mobile"); addProperty("agent_sid", "PA_agent")
    }

    @Test fun connectedPeerNeedsSessionAndSidBoundAdmission() {
        val gate = VoiceSessionAdmission(grant, "agent")
        assertFalse(gate.allows("PA_mobile", "PA_agent"))
        gate.authorize("agent", "PA_mobile", "PA_agent", payload().toString())
        assertTrue(gate.allows("PA_mobile", "PA_agent"))
        assertFalse(gate.allows("PA_mobile", "PA_other"))
        assertFalse(gate.allows("PA_other", "PA_agent"))
    }

    @Test fun wrongCallerOrAnyBindingMismatchCannotAdmit() {
        for (key in listOf("state", "session_id", "channel_epoch", "nonce", "participant_sid", "agent_sid")) {
            val gate = VoiceSessionAdmission(grant, "agent")
            val value = payload().apply { addProperty(key, "different") }
            assertTrue(key, runCatching { gate.authorize("agent", "PA_mobile", "PA_agent", value.toString()) }.isFailure)
            assertFalse(gate.allows("PA_mobile", "PA_agent"))
        }
        val gate = VoiceSessionAdmission(grant, "agent")
        assertTrue(runCatching { gate.authorize("other", "PA_mobile", "PA_agent", payload().toString()) }.isFailure)
        assertTrue(runCatching { gate.authorize("agent", null, "PA_agent", payload().toString()) }.isFailure)
    }

    @Test fun reconnectRequiresReadmissionEvenWhenSidsAreUnchanged() {
        val gate = VoiceSessionAdmission(grant, "agent")
        gate.authorize("agent", "PA_mobile", "PA_agent", payload().toString())
        gate.invalidate()
        assertFalse(gate.allows("PA_mobile", "PA_agent"))
        gate.authorize("agent", "PA_mobile", "PA_agent", payload().toString())
        assertTrue(gate.allows("PA_mobile", "PA_agent"))
    }

    @Test fun previousSessionOrEpochPacketsCannotChangeConversation() {
        val gate = VoiceSessionAdmission(grant, "agent")
        val value = gate.envelope(JsonObject().apply { addProperty("type", "transcript") })
        assertTrue(gate.matchesEnvelope(value))
        assertFalse(gate.matchesEnvelope(value.deepCopy().apply { addProperty("channel_epoch", "old") }))
        assertFalse(gate.matchesEnvelope(value.deepCopy().apply { addProperty("voice_session_id", "old") }))
        assertFalse(gate.matchesEnvelope(JsonObject()))
    }
}
