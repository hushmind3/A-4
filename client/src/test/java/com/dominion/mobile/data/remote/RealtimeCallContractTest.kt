package com.dominion.mobile.data.remote

import org.junit.Assert.*
import org.junit.Test

class RealtimeCallContractTest {
    @Test fun grantsAreBoundToAccountRoomSessionAndCall() {
        val request = RealtimeCallRequest("owner","room","session","call",true)
        val grant = RealtimeCallGrant("owner","room","session","call","agent",true,
            CallTokenResponse("rtc-room","signed","wss://rtc.example.org",Long.MAX_VALUE),
            RealtimeAdmissionGrant("00000000-0000-0000-0000-000000000001",
                "00000000-0000-0000-0000-000000000002", "n".repeat(43), "mobile-00000000-0000-0000"))
        assertEquals(grant,grant.verified(request))
        assertTrue(runCatching { grant.copy(sessionId="different").verified(request) }.isFailure)
        assertTrue(runCatching { grant.copy(videoAllowed=false).verified(request) }.isFailure)
        assertTrue(runCatching { grant.copy(agentIdentity=null).verified(request) }.isFailure)
        assertTrue(runCatching { grant.copy(admission=null).verified(request) }.isFailure)
    }
    @Test fun onlyExpectedAgentMayReceiveMedia() {
        assertTrue(RealtimeCallGrant.matchesParticipants("agent",emptyList(),false))
        assertFalse(RealtimeCallGrant.matchesParticipants("agent",emptyList(),true))
        assertTrue(RealtimeCallGrant.matchesParticipants("agent",listOf("agent"),true))
        assertFalse(RealtimeCallGrant.matchesParticipants("agent",listOf("agent","other"),true))
        assertFalse(RealtimeCallGrant.matchesParticipants("agent",listOf("other"),false))
    }
}
