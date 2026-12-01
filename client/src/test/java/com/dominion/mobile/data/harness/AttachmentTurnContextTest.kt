package com.dominion.mobile.data.harness

import com.dominion.mobile.data.model.*
import org.junit.Assert.*
import org.junit.Test

class AttachmentTurnContextTest {
    private fun file(id:String,name:String,room:String="r",status:MessageStatus=MessageStatus.SENT)=
        Message("m"+id,room,MessageSender.USER,status=status,attachmentIds=listOf(id),
            attachments=listOf(MessageAttachment(id,name,"text/plain",10)))
    private fun ask(text:String,room:String="r")=Message("question",room,MessageSender.USER,text)
    private fun room(vararg messages:Message)=Conversation("r","persona",messages=messages.toList())
    @Test fun namedAndDeicticFollowupReopenOnlyAuthorizedFiles(){
        val older=file("a","Engine.kt")
        val newer=file("b","Voice.kt")
        val q=ask("아까 그 함수 설명해 줘")
        assertEquals(listOf("b"),AttachmentTurnContext.select(room(older,newer,q),q).map{it.id})
        val named=ask("Engine.kt 다시 봐")
        assertEquals(listOf("a"),AttachmentTurnContext.select(room(older,newer,named),named).map{it.id})
        val unrelated=ask("오늘 날씨는?")
        assertTrue(AttachmentTurnContext.select(room(older,newer,unrelated),unrelated).isEmpty())
    }
    @Test fun excludesOtherRoomFailedAndFutureFiles(){
        val q=ask("그 파일 설명")
        assertTrue(AttachmentTurnContext.select(room(file("a","a.kt","other"),file("b","b.kt",status=MessageStatus.FAILED),q,file("c","c.kt")),q).isEmpty())
    }
    @Test fun multiFileMetadataAndNewVersionAreNotConfused(){
        val a=file("a","Engine.kt")
        val b=file("b","Engine.kt")
        val q=ask("Engine.kt 수정해")
        assertEquals("b",AttachmentTurnContext.select(room(a,b,q),q).single().id)
        val legacy=Message("old","r",MessageSender.USER,card=MessageCard(CardKind.IMAGE,"photo.jpg"),attachmentIds=listOf("x","y"))
        val followup=ask("그 자료")
        val refs=AttachmentTurnContext.select(room(legacy,followup),followup)
        assertTrue(refs.all{it.name=="unnamed attachment"&&!it.image})
    }
    @Test fun sourceExcerptFindsNamedSymbolAndRespectsUtf8Budget(){
        val raw=("comment\n".repeat(5000)+"fun targetedSymbol() = 42\n").toByteArray()
        val excerpt=AttachmentTurnContext.excerpt(raw,"targetedSymbol 함수",1000)
        assertTrue(excerpt.contains("targetedSymbol()"))
        assertTrue(excerpt.contains("not a whole-file guarantee"))
        assertTrue(AttachmentTurnContext.bytes(excerpt)<=1000)
        assertEquals("한😀",AttachmentTurnContext.bounded("한😀글",7))
    }
    @Test fun sourceFormatsRecognizedWithoutClaimingBinarySupport(){
        assertTrue(com.dominion.mobile.data.local.DeviceDocumentText.readable("application/octet-stream","Engine.kt"))
        assertTrue(com.dominion.mobile.data.local.DeviceDocumentText.readable("","main.rs"))
        assertFalse(com.dominion.mobile.data.local.DeviceDocumentText.readable("application/pdf","file.pdf"))
    }
}
