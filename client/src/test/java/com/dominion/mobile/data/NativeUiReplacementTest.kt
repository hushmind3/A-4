package com.dominion.mobile.data

import com.google.gson.JsonPrimitive
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class NativeUiReplacementTest {
    private fun scene(abort:String="[]")="""{"schema":"a4-screen/v1","route":"test/screen","revision":"1","title":"Test",
      "runtime":[],"locals":{"busy":{"type":"bool","initial":false},"cued":{"type":"bool","initial":false},"done":{"type":"bool","initial":false}},
      "body":{"id":"screen","atom":"screen","children":[{"id":"run","atom":"button","children":[{"id":"label","atom":"text","props":{"content":"Run"}}],
      "events":{"tap":[{"action":"sequence","steps":[{"action":"system_action","kind":"test.await","params":{},"busy_local":"busy",
      "on_cue":[{"action":"set_local","name":"cued","value":true}],"on_success":[{"action":"set_local","name":"done","value":true}]}],"on_abort":$abort}]}}]}}"""
    @Test fun cancellationClearsBusyAndRejectsLateCue()=runBlocking {
        val entered=CompletableDeferred<Unit>()
        var late:(suspend ()->Unit)?=null
        val host=object:NativeUiHost{
            override val actions=setOf("system_action")
            override val systemKinds=setOf("test.await")
            override suspend fun execute(opcode:String,arguments:com.google.gson.JsonObject,onCue:suspend ()->Unit):UiActionResult{
                late=onCue;entered.complete(Unit);awaitCancellation()
            }
        }
        val screen=NativeUiCompiler.compile(scene(),host.actions,host.systemKinds)
        val runtime=NativeUiRuntime(CoroutineScope(SupervisorJob()+Dispatchers.Unconfined),screen,host,emptyMap())
        try{
            val actions=screen.body.children.single().events.getValue("tap")
            assertTrue(runtime.dispatch("tap",actions));withTimeout(1000){entered.await()}
            assertFalse(runtime.dispatch("tap",actions));assertTrue(runtime.state.value.local.getValue("busy").asBoolean)
            runtime.cancel("tap");yield();requireNotNull(late).invoke()
            assertFalse(runtime.state.value.local.getValue("busy").asBoolean)
            assertFalse(runtime.state.value.local.getValue("cued").asBoolean)
            assertFalse(runtime.state.value.local.getValue("done").asBoolean)
        }finally{runtime.close()}
    }
    @Test fun abortCannotLaunchAnExternalAction(){
        assertTrue(runCatching{NativeUiCompiler.compile(scene("""[{"action":"system_action","kind":"test.await","params":{}}]"""),setOf("system_action"),setOf("test.await"))}.isFailure)
    }
    @Test fun bothBundledDefinitionsCompileAgainstRealHostCapabilities(){
        val root=java.io.File(System.getProperty("user.dir"))
        val directory=root.resolve("cloud-relay").takeIf{it.isDirectory}?:root.parentFile.resolve("cloud-relay")
        for(file in listOf("ui_autonomy_screen.js","ui_service_account_screen.js")){
            val json=directory.resolve(file).readText().trim().removePrefix("export default ").removeSuffix(";")
            val screen=NativeUiCompiler.compile(json,setOf("system_action","push_screen"),
                setOf("a4.autonomy.set","a4.connection.authorize","a4.connection.disconnect","a4.connection.refresh"))
            assertTrue(screen.fingerprint.matches(Regex("[a-f0-9]{64}")))
        }
    }
    @Test fun dictationCredentialCannotRedirectToAnotherHost(){
        val id="00000000-0000-0000-0000-000000000001"
        val grant=com.dominion.mobile.data.remote.DictationGrant(id,"deepgram",20,"a".repeat(43),16000,System.currentTimeMillis()+90000,
            com.dominion.mobile.data.remote.DictationConnection("wss://attacker.example/v1/voice/dictation/stream/"+id))
        assertTrue(runCatching{grant.checked()}.isFailure)
        assertFalse(grant.toString().contains("a".repeat(43)))
    }
}
