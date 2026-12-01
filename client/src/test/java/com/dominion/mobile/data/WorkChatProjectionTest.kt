package com.dominion.mobile.data

import com.dominion.mobile.data.harness.MobileActionRecord
import com.dominion.mobile.data.model.*
import com.dominion.mobile.data.remote.*
import com.google.gson.JsonObject
import org.junit.Assert.*
import org.junit.Test

class WorkChatProjectionTest {
    private val id="12345678-1234-1234-1234-123456789abc"
    private val action=MobileActionRecord("a","chat","session","request","assistant","browser.task",JsonObject(),"digest","completed")
    private val task=TaskItem(TaskDispatch.delegatedId(action.id),"업무","assistant",engineRoomId="work:"+id,engineJobId="work:"+id)
    private val room=Conversation("chat","assistant",sessionId="session",messages=listOf(
        Message("request","chat",MessageSender.USER,"해줘",jobStatus="queued")))
    private val state=AppState(conversations=listOf(room),tasks=listOf(task),mobileActions=listOf(action))
    @Test fun actualStatusAndResultAreMirroredOnce(){
        val running=CloudWork(id,"browser","업무","running",updatedAt=100)
        val progress=WorkChatProjection.merge(state,task,running)
        assertEquals("running",progress.conversation("chat")!!.messages.single().jobStatus)
        val done=running.copy(status="done",result="검증 결과",updatedAt=101)
        val finished=WorkChatProjection.merge(progress,task,done)
        assertEquals("completed",finished.conversation("chat")!!.messages.first().jobStatus)
        assertEquals("검증 결과",finished.conversation("chat")!!.messages.last().text)
        assertEquals("request",finished.conversation("chat")!!.messages.last().replyTo)
        assertEquals(finished,WorkChatProjection.merge(finished,task,done))
    }
    @Test fun replacedSessionCannotReceiveOldWork(){
        val reset=state.copy(conversations=listOf(room.copy(sessionId="new-session")))
        assertEquals(reset,WorkChatProjection.merge(reset,task,CloudWork(id,"browser","업무","done",result="old")))
    }
    @Test fun wrongJobAndUnapprovedActionCannotProject(){
        val work=CloudWork(id,"browser","업무","done",result="result")
        assertEquals(state,WorkChatProjection.merge(state,task.copy(engineJobId="work:other"),work))
        val unapproved=state.copy(mobileActions=listOf(action.copy(status="pending")))
        assertEquals(unapproved,WorkChatProjection.merge(unapproved,task,work))
    }
    @Test fun initialTerminalAndFailedAssetRequireObservation(){
        val detail=Conversation("work:"+id,"assistant",sessionId="work:"+id)
        assertTrue(TaskDispatch.needsCloudRefresh(task.copy(engineStatus="done"),detail))
        assertTrue(TaskDispatch.needsCloudRefresh(task.copy(engineStatus="done",workObservedAt=1,workAssetsPending=true),detail))
        assertFalse(TaskDispatch.needsCloudRefresh(task.copy(engineStatus="done",workObservedAt=1),detail))
    }
}
