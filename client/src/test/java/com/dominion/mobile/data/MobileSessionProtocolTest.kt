package com.dominion.mobile.data

import com.dominion.mobile.data.remote.CLOUD_ORIGIN
import com.dominion.mobile.data.remote.MobileSessionProtocol
import org.junit.Assert.*
import org.junit.Test

class MobileSessionProtocolTest {
    @Test fun allFourProvidersUseValidatedMobileChallenges() {
        val id="a".repeat(43)
        assertEquals("$CLOUD_ORIGIN/mobile/sign-in?code=$id",MobileSessionProtocol.browserLoginUrl(id,"google"))
        for(provider in listOf("kakao","naver","apple"))
            assertEquals("$CLOUD_ORIGIN/v1/auth/$provider/start?app_code=$id",MobileSessionProtocol.browserLoginUrl(id,provider))
        assertTrue(runCatching{MobileSessionProtocol.browserLoginUrl(id,"other")}.isFailure)
        assertTrue(runCatching{MobileSessionProtocol.browserLoginUrl("invalid&app_code=other","apple")}.isFailure)
    }

    @Test fun renamedSessionPreservesExistingEncryptedRecordPayload() {
        val payload="""{"id":"${"a".repeat(43)}","token":"dapp_${"b".repeat(43)}","verificationUrl":"old-stored-url","verifiedAccountId":"google:existing"}"""
        val session=com.google.gson.Gson().fromJson(payload,com.dominion.mobile.data.remote.MobileSession::class.java)
        assertEquals("google:existing",session.verifiedAccountId)
        assertTrue(MobileSessionProtocol.validToken(session.token))
        assertEquals("$CLOUD_ORIGIN/mobile/sign-in?code=${session.id}",MobileSessionProtocol.loginUrl(session.id))
    }
    @Test fun generatesValidUniqueBearerAndHash() {
        val token = MobileSessionProtocol.token()
        assertTrue(MobileSessionProtocol.validToken(token))
        assertNotEquals(token, MobileSessionProtocol.token())
        assertTrue(MobileSessionProtocol.hash(token).matches(Regex("[A-Za-z0-9_-]{43}")))
    }

    @Test fun acceptsExactApprovalUrl() {
        val id = "a".repeat(43)
        assertEquals("$CLOUD_ORIGIN/mobile/sign-in?code=$id",
            MobileSessionProtocol.approvalUrl(id, "$CLOUD_ORIGIN/mobile/sign-in?code=$id"))
    }

    @Test fun derivesLoginUrlFromValidatedId() {
        val id = "a".repeat(43)
        assertEquals("$CLOUD_ORIGIN/mobile/sign-in?code=$id",MobileSessionProtocol.loginUrl(id))
        assertTrue(runCatching { MobileSessionProtocol.loginUrl("invalid") }.isFailure)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsForeignOrigin() {
        MobileSessionProtocol.approvalUrl("a".repeat(43), "https://example.test/connect")
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsExtraQuery() {
        val id = "a".repeat(43)
        MobileSessionProtocol.approvalUrl(id, "$CLOUD_ORIGIN/mobile/sign-in?code=$id&other=1")
    }
}
