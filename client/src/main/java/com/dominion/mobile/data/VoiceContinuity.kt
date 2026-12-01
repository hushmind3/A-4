package com.dominion.mobile.data

import com.dominion.mobile.data.model.*
import com.google.gson.JsonArray
import com.google.gson.JsonObject

/** The originating native room is the only source of call context. */
object VoiceContinuity {
    private fun privateRoom(state:AppState,room:String)=state.tasks.any{it.engineRoomId==room&&
        (it.phonePrivateRead!=null||it.phoneTransaction?.let{scope->PhoneTransactions.deviceOnly(scope.kind)}==true)}
    fun context(state:AppState,roomId:String,session:String,nonce:String):JsonObject=JsonObject().apply{
        addProperty("type","context");addProperty("id",nonce)
        val rows=JsonArray()
        val room=state.conversation(roomId)
        if(room?.sessionId==session&&!privateRoom(state,roomId)){
            state.character(room.characterId)?.let{character->
                // The active call already validates session, room and peer identity.
                // Do not forward personal memories or private-task content here.
                add("persona",AssistantPersona.profile(character,Lang.KO))
            }
            room.messages.filter{it.sender in setOf(MessageSender.USER,MessageSender.ASSISTANT)&&
                it.kind in setOf(MessageKind.TEXT,MessageKind.TASK,MessageKind.VOICE)&&
                it.status==MessageStatus.SENT&&it.text.isNotBlank()&&it.attachmentIds.orEmpty().isEmpty()&&
                it.attachments.orEmpty().isEmpty()}.takeLast(8).forEach{
                rows.add(JsonObject().apply{addProperty("role",if(it.sender==MessageSender.USER)"user" else "assistant")
                    addProperty("text",it.text.take(400))})
            }
            state.tasks.filter{it.engineJobId?.startsWith("work:")==true&&
                com.dominion.mobile.data.remote.TaskDispatch.sourceAction(state,it)?.roomId==roomId}.take(2).forEach{task->
                rows.add(JsonObject().apply{addProperty("role","assistant")
                    addProperty("text","최근 기록된 업무 상태 (최신 조회 아님): "+task.title.take(120)+" · "+task.engineStatus.orEmpty())})
            }
        }
        add("messages",rows)
    }
    fun workIds(state:AppState,roomId:String,session:String):List<String>{
        val room=state.conversation(roomId)?:return emptyList()
        if(room.sessionId!=session||privateRoom(state,roomId))return emptyList()
        return state.tasks.filter{task->task.engineJobId?.startsWith("work:")==true&&
            com.dominion.mobile.data.remote.TaskDispatch.sourceAction(state,task)?.let{it.roomId==roomId&&it.session==session}==true}
            .sortedByDescending{it.createdAt}.take(3).map{it.id}
    }
    fun workStatus(state:AppState,roomId:String,session:String,nonce:String,refreshed:Set<String>):JsonObject=JsonObject().apply{
        addProperty("type","work_status");addProperty("id",nonce)
        val rows=JsonArray()
        workIds(state,roomId,session).forEach{id->
            val task=state.tasks.single{it.id==id}
            rows.add(JsonObject().apply{
                addProperty("title",task.title.take(120))
                addProperty("status",task.engineStatus.orEmpty())
                addProperty("refreshed",id in refreshed)
                addProperty("observedAt",task.workObservedAt?:0)
                // Only the originating room's own completed public result, not arbitrary private records.
                if(id in refreshed&&task.engineStatus=="done"){
                    val detail=state.conversation(task.engineRoomId.orEmpty())
                    detail?.messages?.lastOrNull{it.sender==MessageSender.ASSISTANT&&it.id.startsWith("work-event:")}?.let{
                        addProperty("result",it.text.take(600))
                    }
                }
            })
        }
        add("works",rows)
    }
    fun transcript(state:AppState,roomId:String,session:String,callId:String,nonce:String,role:String,text:String):AppState{
        val room=state.conversation(roomId)?:return state
        if(room.sessionId!=session||state.call?.sessionId!=callId||privateRoom(state,roomId)||
            role !in setOf("user","assistant")||text.isBlank())return state
        val id="voice:"+callId+":"+nonce
        if(room.messages.any{it.id==id})return state
        val sender=if(role=="user")MessageSender.USER else MessageSender.ASSISTANT
        val line=Message(id,roomId,sender,text.take(2000),kind=MessageKind.VOICE,
            authorAgentId=if(sender==MessageSender.ASSISTANT)room.characterId else null)
        return state.copy(conversations=state.conversations.map{if(it.id==roomId)
            room.copy(messages=room.messages+line,updatedAt=line.createdAt)else it})
    }
}
