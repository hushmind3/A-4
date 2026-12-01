package com.dominion.mobile.data.remote

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class PhoneTransportModulesTest {
    private val id="00000000-0000-4000-8000-000000000001"
    private val call=PhoneBridgeCall(id,"+82212345678","영업시간 문의")
    private class Fake:PhoneTransportModule {
        override suspend fun health(config:PhoneBridgeConfig)=PhoneBridgeHealth("ok",1)
        override suspend fun instruction(config:PhoneBridgeConfig,call:PhoneBridgeCall,text:String)=true
        override suspend fun request(config:PhoneBridgeConfig,call:PhoneBridgeCall,method:String)=PhoneBridgeReceipt(call.id,"queued")
    }
    @Test fun recordedProviderDoesNotFollowNewSelection(){
        val old=Fake();val next=Fake()
        val modules=PhoneTransportModules("next",mapOf("old" to old,"next" to next))
        assertEquals("next",modules.selected())
        assertSame(old,modules.resolve("old"))
        assertSame(next,modules.resolve("next"))
        assertNotSame(next,modules.resolve(null))
        assertTrue(runCatching{modules.resolve("removed")}.isFailure)
        assertTrue(runCatching{PhoneTransportModules("missing")}.isFailure)
    }
    @Test fun hostRejectsWrongReceiptAndUnapprovedCall(){
        PhoneTransportContract.checkCall(call)
        assertTrue(runCatching{PhoneTransportContract.checkCall(call.copy(approved=false))}.isFailure)
        assertTrue(runCatching{PhoneTransportContract.checkReceipt(call,"start",null)}.isFailure)
        assertNull(PhoneTransportContract.checkReceipt(call,"status",null))
        assertTrue(runCatching{PhoneTransportContract.checkReceipt(call,"status",PhoneBridgeReceipt("other","queued"))}.isFailure)
        assertTrue(runCatching{PhoneTransportContract.checkReceipt(call,"status",PhoneBridgeReceipt(id,"fake"))}.isFailure)
        assertTrue(runCatching{PhoneTransportContract.checkReceipt(call,"status",PhoneBridgeReceipt(id,"reported",consent=2))}.isFailure)
        assertEquals("queued",PhoneTransportContract.checkReceipt(call,"start",PhoneBridgeReceipt(id,"queued"))?.status)
    }
}
