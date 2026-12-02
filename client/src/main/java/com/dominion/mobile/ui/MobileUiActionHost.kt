package com.dominion.mobile.ui

import android.content.Context
import com.dominion.mobile.data.NativeUiHost
import com.dominion.mobile.data.UiActionResult
import com.dominion.mobile.data.model.AutonomyLevel
import com.dominion.mobile.data.model.CallPhase
import com.dominion.mobile.platform.audio.CallForegroundService
import com.google.gson.JsonObject
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeout

interface NativeUiNavigation {
    fun push(route:String,params:JsonObject,replace:Boolean=false):Boolean
    fun pop(toRoot:Boolean=false):Boolean
}
private typealias NativeHandler = suspend (JsonObject, suspend () -> Unit) -> UiActionResult

/** One native dispatcher shared by server-driven screens. Scene context binds
 * conversation commands to the existing room/session; it never creates another
 * assistant or grants permissions on behalf of the inference model. */
class MobileUiActionHost(private val context:Context, private val vm:AppViewModel,
    private val navigation:NativeUiNavigation, private val roomId:String?=null) : NativeUiHost {
    private val roomSession=roomId?.let { vm.state.value.conversation(it)?.sessionId }
    private fun room():String {
        val id=requireNotNull(roomId)
        check(roomSession!=null && vm.state.value.conversation(id)?.sessionId==roomSession)
        return id
    }
    private fun call()=requireNotNull(vm.state.value.call).also { check(it.conversationId==room()) }
    private fun text(row:JsonObject,key:String,max:Int):String {
        val value=requireNotNull(row.get(key))
        require(value.isJsonPrimitive && value.asJsonPrimitive.isString)
        return value.asString.also { require(it.isNotBlank()&&it.length<=max) }
    }
    private fun navigationResult(accepted:Boolean)=UiActionResult(accepted,if(accepted)"" else "navigation_unavailable")
    private val systems:Map<String,NativeHandler> = mapOf(
        "a4.autonomy.set" to { params,_ ->
            require(params.keySet()==setOf("level"))
            val level=params.get("level")
            require(level.isJsonPrimitive&&level.asJsonPrimitive.isNumber)
            val index=level.asBigDecimal.intValueExact()
            require(index in AutonomyLevel.entries.indices)
            vm.applyNativeAutonomyLevel(AutonomyLevel.entries[index])
            UiActionResult(true)
        }
    )
    private val natives:Map<String,NativeHandler> = buildMap {
        put("push_screen") { params,_ -> navigationResult(navigation.push(text(params,"route",120),params)) }
        put("replace_top") { params,_ -> navigationResult(navigation.push(text(params,"route",120),params,true)) }
        put("pop") { _,_ -> navigationResult(navigation.pop()) }
        put("pop_to_root") { _,_ -> navigationResult(navigation.pop(true)) }
        put("open_url") { params,_ ->
            vm.openServiceWebsite(text(params,"url",2048))
            UiActionResult(true,data=JsonObject().apply { addProperty("opened",true) })
        }
        if(roomId!=null&&roomSession!=null){
            put("send_text") { params,_ ->
                val id=vm.sendMessage(room(),text(params,"text",4000))
                UiActionResult(id!=null,if(id==null)"message_not_started" else "",JsonObject().apply {
                    addProperty("accepted",id!=null);id?.let { addProperty("message_id",it) }
                })
            }
            put("enter_voice_call") { params,_ ->
                val video=params.get("with_video")?.let { require(it.isJsonPrimitive&&it.asJsonPrimitive.isBoolean);it.asBoolean } ?: false
                val accepted=if(video)vm.startCall(room(),true).also { if(it)vm.requestOpenCall() } else vm.beginVoice(room())
                UiActionResult(accepted,if(accepted)"" else "call_not_started",JsonObject().apply { addProperty("accepted",accepted) })
            }
            put("hang_up_call") { _,_ -> val current=call();vm.endCall(current.sessionId);CallForegroundService.end(context,current.sessionId);UiActionResult(true) }
            put("toggle_call_mute") { _,_ ->
                val current=call();check(current.phase in setOf(CallPhase.PEER_PRESENT,CallPhase.WAITING_PEER))
                vm.toggleCallMute(current.sessionId)
                UiActionResult(true,data=JsonObject().apply { addProperty("muted",vm.state.value.call?.muted==true) })
            }
            put("toggle_call_speaker") { _,cue ->
                val current=call()
                val media=CallForegroundService.mediaState.value
                check(media.sessionId==current.sessionId&&current.phase==CallPhase.PEER_PRESENT)
                val speaker=!media.speaker
                CallForegroundService.speaker(context,speaker,current.sessionId);cue()
                val applied=withTimeout(4000L){CallForegroundService.mediaState.first {
                    it.sessionId!=current.sessionId||it.speaker==speaker||it.error!=null
                }}
                UiActionResult(applied.sessionId==current.sessionId&&applied.speaker==speaker,
                    if(applied.speaker==speaker)"" else "output_unavailable")
            }
            put("minimize_call") { _,_ ->
                val current=call();vm.minimizeCall(true,current.sessionId)
                navigation.push("conversation",JsonObject().apply{addProperty("room",current.conversationId)})
                UiActionResult(true)
            }
            put("expand_call") { _,_ -> val current=call();vm.minimizeCall(false,current.sessionId);vm.requestOpenCall();UiActionResult(true) }
        }
    }
    override val actions=natives.keys+"system_action"
    override val systemKinds=systems.keys
    override suspend fun execute(opcode:String,arguments:JsonObject,onCue:suspend ()->Unit):UiActionResult {
        currentCoroutineContext().ensureActive()
        if(roomId!=null)room()
        val params=arguments.get("params")?.let { require(it.isJsonObject);it.asJsonObject } ?: JsonObject()
        val handler=if(opcode=="system_action")systems[text(arguments,"kind",80)] else natives[opcode]
        return handler?.invoke(params,onCue) ?: UiActionResult(false,"unprovided")
    }
}
