package com.dominion.mobile.data
import com.dominion.mobile.data.model.*
import org.junit.Assert.*
import org.junit.Test

class VoiceContinuityTest {
    private val call=CallSession("r","a",false)
    private val room=Conversation("r","a",sessionId="s",messages=listOf(Message("m","r",MessageSender.USER,"사업 준비")))
    private val state=AppState(conversations=listOf(room,Conversation("other","a",messages=listOf(Message("x","other",MessageSender.USER,"다른 방")))),call=call)
    @Test fun contextIsScopedToOriginalRoomAndSession(){
        val packet=VoiceContinuity.context(state,"r","s","nonce")
        assertEquals(1,packet.getAsJsonArray("messages").size())
        assertTrue(packet.toString().contains("사업 준비"))
        assertFalse(packet.toString().contains("다른 방"))
        assertEquals(0,VoiceContinuity.context(state,"r","old","nonce").getAsJsonArray("messages").size())
    }
    @Test fun selectedPersonaFollowsOriginalRoomOnly(){
        val selected=state.copy(characters=listOf(Character("a","테오",bio="업무 비서",voice=VoiceTone.CALM,relation="업무 파트너"),Character("b","다른 캐릭터")))
        val packet=VoiceContinuity.context(selected,"r","s","nonce")
        val persona=packet.getAsJsonObject("persona")
        assertEquals("테오",persona.get("name").asString)
        assertEquals("CALM",persona.get("tone").asString)
        assertEquals("업무 파트너",persona.get("relationship").asString)
        assertFalse(VoiceContinuity.context(selected,"r","old","nonce").has("persona"))
        assertFalse(packet.toString().contains("다른 캐릭터"))
    }
    @Test fun transcriptIsIdempotentAndFenced(){
        val next=VoiceContinuity.transcript(state,"r","s",call.sessionId,"n","assistant","이어서 할까요")
        assertEquals(2,next.conversation("r")!!.messages.size)
        assertEquals(next,VoiceContinuity.transcript(next,"r","s",call.sessionId,"n","assistant","이어서 할까요"))
        assertEquals(state,VoiceContinuity.transcript(state,"r","old",call.sessionId,"n","assistant","old"))
        assertEquals(state,VoiceContinuity.transcript(state,"r","s","wrong","n","assistant","old"))
    }
}
