package com.dominion.mobile.data.harness

import com.dominion.mobile.data.remote.CloudCompletion
import com.dominion.mobile.data.remote.EngineTool
import com.google.gson.JsonObject
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class MobileHarnessStrategyTest {
    private fun args(vararg values: Pair<String,String>) = JsonObject().apply {
        values.forEach { (k,v) -> addProperty(k,v) }
    }
    private val tools = listOf(
        EngineTool("public.search","search",source="mobile"),
        EngineTool("korea.lookup","lookup",source="mobile"),
        EngineTool("web.read","read",source="mobile"),
        EngineTool("browser.read","read",source="cloud"),
        EngineTool("phone.inquire","call",approval=true,source="mobile")
    )

    @Test fun defaultStrategyPreservesExplicitSearchAndPrivateQueryGuard() {
        val strategy = DefaultMobileHarnessStrategyFactory.create()
        val query = "서울 날씨 웹 검색해"
        val candidate = requireNotNull(strategy.initialRead(query,tools.mapNotNull{it.name}.toSet()))
        assertNotNull(MobileStrategyGuard.readCandidate(candidate,tools,query))
        assertNull(MobileStrategyGuard.readCandidate(candidate,tools,"내 주소 웹 검색해"))
        assertNull(MobileStrategyGuard.readCandidate(HarnessReadCandidate("phone.inquire",args()),tools,query))
    }

    @Test fun recoveryCannotChangeTargetOrRequestAWrite() {
        val failed = args("url" to "https://example.org/page")
        val candidate = HarnessReadCandidate("browser.read",failed)
        assertNotNull(MobileStrategyGuard.recoveryCandidate(candidate,tools,"read","web.read",failed))
        assertNull(MobileStrategyGuard.recoveryCandidate(
            HarnessReadCandidate("browser.read",args("url" to "https://other.example/page")),
            tools,"read","web.read",failed))
        assertNull(MobileStrategyGuard.recoveryCandidate(
            HarnessReadCandidate("phone.inquire",args()),tools,"read","web.read",failed))
    }

    @Test fun inferenceIsSingleUseAndCannotBeRetainedAfterTurn() = runBlocking {
        var calls = 0
        val gate = SingleTurnInference { calls++; CloudCompletion("model","answer") }
        assertEquals("answer",gate.complete().content)
        assertTrue(runCatching { gate.complete() }.isFailure)
        gate.close()
        assertEquals(1,calls)
        val unused = SingleTurnInference { error("must not run") }
        unused.close()
        assertTrue(runCatching { unused.complete() }.isFailure)
    }

    @Test fun answerContractRejectsInvalidModelAndOversizedCandidate() {
        assertEquals("answer",MobileStrategyGuard.answer(CloudCompletion("model","answer"),"model").content)
        assertTrue(runCatching { MobileStrategyGuard.answer(CloudCompletion("other","answer"),"model") }.isFailure)
        assertTrue(runCatching { MobileStrategyGuard.answer(CloudCompletion("model","x".repeat(16001)),"model") }.isFailure)
    }
}
