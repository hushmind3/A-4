package com.dominion.mobile.data.remote

import com.google.gson.JsonObject

/** SSE is only an invalidation signal; native room/memory GETs supply authoritative data. */
data class EngineChange(val roomId:String?=null,val sessionId:String?=null,val memory:Boolean=false,val catalog:Boolean=false)

internal fun engineChange(event:JsonObject):EngineChange? {
    fun target(row:JsonObject?,room:String?=null):EngineChange? {
        if(row==null)return null
        val session=row.string("sessionId")?:row.string("session_id")
        val id=room?:row.string("roomId")?:row.obj("metadata")?.string("roomId")?:row.obj("input")?.string("roomId")
        return if(!id.isNullOrBlank()||!session.isNullOrBlank())EngineChange(id,session)else null
    }
    return when(event.string("type")){
        "message"->target(event.obj("message"))
        "approval"->target(event.obj("approval"))
        "record"->when(event.string("kind")){
            "room","agent","provider","owner_profile"->EngineChange(catalog=true)
            "memory"->EngineChange(memory=true)
            "job","execution","execution_operation"->target(event.obj("record"))
            else->null
        }
        else->null
    }
}
