package com.dominion.mobile.data.remote

import com.dominion.mobile.data.model.*

/** Mirror server-reported work state into the exact original request. The detail
 * room remains the canonical event/asset archive; no duplicate file storage. */
internal object WorkChatProjection {
    fun merge(state:AppState,task:TaskItem,work:CloudWork):AppState {
        if(task.engineJobId!="work:"+work.id || task.engineRoomId!=task.engineJobId)return state
        val action=TaskDispatch.sourceAction(state,task)?:return state
        val room=state.conversation(action.roomId)?:return state
        val status=TaskDispatch.chatStatus(work.status)
        val at=work.updatedAt.takeIf{it>0}?.times(1000)?:task.workObservedAt?:task.createdAt
        val result=when(work.status){
            "done"->work.result?.trim()?.takeIf{it.isNotBlank()}?.let{
                it+if(work.assets.orEmpty().isNotEmpty()) "\n\n산출물 "+work.assets.orEmpty().size+"개 · 작업 카드의 상세 화면에서 확인하세요." else ""
            }?: "서버에서 업무 종료를 보고했지만 결과 내용은 아직 없습니다. 상세 기록을 확인해 주세요."
            "waiting","failed","cancelled"->work.events.orEmpty().lastOrNull{it.role=="assistant"}?.text?.takeIf{it.isNotBlank()}
                ?: when(work.status){
                    "waiting"->"업무에 추가 확인이 필요합니다. 작업 상세를 열어 주세요."
                    "failed"->"업무를 완료하지 못했습니다. 상세 기록을 확인해 주세요."
                    else->"업무가 중단되었습니다."
                }
            else->null
        }
        val rows=room.messages.map{if(it.id==action.messageId)it.copy(jobStatus=status)else it}.toMutableList()
        if(result!=null){
            val id="work-return:"+work.id+":"+work.status+":"+at
            if(rows.none{it.id==id})rows.add(Message(id,room.id,MessageSender.ASSISTANT,result,
                createdAt=at,replyTo=action.messageId,authorAgentId=task.characterId,
                jobId=task.engineJobId,jobStatus=status))
        }
        if(rows==room.messages)return state
        return state.copy(conversations=state.conversations.map{if(it.id==room.id)
            room.copy(messages=rows,updatedAt=maxOf(room.updatedAt,at))else it})
    }
}
