package com.dominion.mobile.data.remote

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class MobileExecutionModulesTest {
    private val job = "00000000-0000-4000-8000-000000000001"
    private val nonce = "00000000-0000-4000-8000-000000000002"
    private class Replacement(private val job: String) : WorkSessionModule {
        var calls = 0
        var onCall: () -> Unit = {}
        var returnedId = job
        override suspend fun create(clientId: String, kind: String, title: String, request: String,
            metadata: Map<String, String>): CloudWork {
            calls++; onCall()
            return CloudWork(id=returnedId, kind=kind, title=title, status="queued")
        }
        override suspend fun get(id: String): CloudWork {
            calls++; onCall()
            return CloudWork(id=returnedId, kind="research", title="test", status="running")
        }
        override suspend fun asset(workId: String, assetId: String): ByteArray = byteArrayOf(1)
        override suspend fun message(id: String, text: String, clientId: String) = true
        override suspend fun cancel(id: String) = true
    }

    @Test fun documentAndImageUseExistingWorkContract() = runBlocking {
        val provider = Replacement(job)
        val sessions = CheckedWorkSessions(provider) { "account" }
        for(kind in listOf("document","image")){
            assertEquals(kind,sessions.create(nonce,kind,"test","body").kind)
        }
        assertEquals(job,sessions.get(job).id)
        assertTrue(sessions.cancel(job))
    }

    @Test fun invalidInputAndWrongReceiptAreRejected() = runBlocking {
        val provider = Replacement(job)
        val sessions = CheckedWorkSessions(provider) { "account" }
        assertTrue(runCatching { sessions.get("invalid") }.isFailure)
        assertEquals(0,provider.calls)
        provider.returnedId = nonce
        assertTrue(runCatching { sessions.get(job) }.isFailure)
    }

    @Test fun accountChangeRejectsWorkAndRealtimeGrant() = runBlocking {
        var account = "a"
        val provider = Replacement(job)
        provider.onCall = { account = "b" }
        assertTrue(runCatching { CheckedWorkSessions(provider){account}.get(job) }.isFailure)
        var called = false
        val rooms = CheckedRealtimeRooms(RealtimeRoomModule { called=true; RealtimeCallGrant() }) { account }
        assertTrue(runCatching { rooms.open(RealtimeCallRequest("a","room","session","call",false)) }.isFailure)
        assertFalse(called)
        assertTrue(runCatching { rooms.open(RealtimeCallRequest("b","room","session","call",false)) }.isFailure)
        assertTrue(called)
    }
}
