package com.dominion.mobile.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import kotlinx.coroutines.delay
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.dominion.mobile.DominionApplication
import com.dominion.mobile.data.model.Lang
import com.dominion.mobile.data.model.MessageSender
import com.dominion.mobile.data.model.MessageStatus
import com.dominion.mobile.platform.audio.VoicePlaybackSession
import com.dominion.mobile.platform.audio.DeviceRecognitionUnavailable
import com.dominion.mobile.platform.audio.DeviceSpeechAvailability
import com.dominion.mobile.platform.audio.EngineVoiceAudio
import com.dominion.mobile.platform.audio.CloudVoicePlayback
import com.dominion.mobile.platform.audio.VoiceDelivery
import com.dominion.mobile.platform.audio.VoiceTtsMode
import com.dominion.mobile.ui.AppViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicBoolean

/** No on-device speech model: 16 kHz mic WAV -> Cloud STT -> existing
 * mobile message/harness/approval -> Cloud TTS MP3 -> hardware playback.
 * Recording is explicitly user-started and never persists on-device or cloud.
 * This is turn-based voice, not a full duplex WebSocket session. */
@Composable
fun MobileVoiceConversationDialog(vm:AppViewModel,roomId:String,onDismiss:()->Unit){
    val context=LocalContext.current
    val container=remember(context){(context.applicationContext as DominionApplication).container}
    val cloud=container.cloudAccount
    val voice=container.voiceModules
    val hosted=container.hostedVoice
    val state by vm.state.collectAsState()
    val room=state.conversation(roomId)
    val character=room?.let{state.character(it.characterId)}
    val originalSession=remember(roomId){room?.sessionId}
    val language=remember(roomId){if(state.settings.lang==Lang.KO)"ko" else "en"}
    val scope=rememberCoroutineScope()
    val stopRecording=remember{AtomicBoolean(false)}
    var recording by remember(roomId){mutableStateOf(false)}
    var recognized by remember(roomId){mutableStateOf("")}
    var answer by remember(roomId){mutableStateOf("")}
    var phase by remember(roomId){mutableStateOf("마이크를 눌러 AI 음성 대화를 시작하세요")}
    var waiting by remember(roomId){mutableStateOf<String?>(null)}
    var recordingJob by remember{mutableStateOf<Job?>(null)}
    var speakingJob by remember{mutableStateOf<Job?>(null)}
    var checked by remember{mutableStateOf(false)}
    var continuous by remember(roomId){mutableStateOf(true)}
    var minimized by remember(roomId){mutableStateOf(false)}
    var muted by remember(roomId){mutableStateOf(false)}
    var playbackEnabled by remember(roomId){mutableStateOf(true)}
    var started by remember(roomId){mutableStateOf(false)}
    var elapsed by remember(roomId){mutableIntStateOf(0)}
    var nextTurn by remember(roomId){mutableIntStateOf(0)}
    var originalAccount by remember(roomId){mutableStateOf(cloud.savedAccountId())}
    var deviceSpeech by remember{mutableStateOf<DeviceSpeechAvailability?>(null)}
    var deviceRecognition by remember{mutableStateOf(voice.recognition.available(context))}
    var bargeIn by remember(roomId){mutableStateOf(true)}
    val bargeAvailable=remember{EngineVoiceAudio.supportsBargeIn()}
    fun sessionValid()=vm.state.value.conversation(roomId)?.sessionId==originalSession &&
        !originalSession.isNullOrBlank() && originalAccount!=null && cloud.savedAccountId()==originalAccount
    var voiceCapabilities by remember{mutableStateOf<com.dominion.mobile.data.remote.CloudVoiceCapabilities?>(null)}
    val hostedTts=voiceCapabilities?.let{if(language=="ko")it.tts_ko else it.tts_en}==true
    val deviceTtsForLanguage=if(language=="ko")deviceSpeech?.korean==true else deviceSpeech?.english==true
    val ttsMode=VoiceDelivery.choose(hostedTts,deviceTtsForLanguage)
    val canBargeIn=bargeAvailable&&voiceCapabilities?.stt==true
    val sttAvailable=deviceRecognition||voiceCapabilities?.stt==true

    fun record(){
        if(recording||waiting!=null||muted||!sessionValid()||!sttAvailable)return
        val previousSpeech=speakingJob
        previousSpeech?.cancel()
        stopRecording.set(false)
        recording=true
        phase="🎙 듣는 중 · 말씀이 끝나면 자동 인식합니다"
        recordingJob=scope.launch{
            try{
                // Wait until audio focus/player cleanup finishes before starting the microphone.
                previousSpeech?.cancelAndJoin()
                check(sessionValid()){"대화방 또는 계정 변경"}
                suspend fun hostedRecognition():String{
                    check(voiceCapabilities?.stt==true){"음성 인식을 사용할 수 없습니다."}
                    val wav=EngineVoiceAudio.record(context,stopRecording,autoEndpoint=true,maxSeconds=20)
                    check(sessionValid()){"대화방 또는 계정 변경"}
                    phase="음성 인식 중"
                    return hosted.transcribe(wav,language)
                }
                recognized=""
                val transcript=if(deviceRecognition){
                    try{voice.recognition.listen(context,language){partial->recognized=partial}}
                    catch(_:DeviceRecognitionUnavailable){deviceRecognition=false;hostedRecognition()}
                }else hostedRecognition()
                check(sessionValid()){"대화방 또는 계정 변경"}
                recognized=transcript
                answer=""
                val messageId=vm.sendMessage(roomId,transcript,preserveDraft=true)
                if(messageId==null)error("대화방 작업 접수 실패")
                waiting=messageId
                phase="도미니온이 음성 지시를 처리 중"
            }catch(cancelled:CancellationException){throw cancelled}
            catch(e:com.dominion.mobile.platform.audio.NoSpeechDetected){
                continuous=false;phase="발화가 없어 연속 대화를 멈췄습니다. 다시 말씀해 주세요."
            }
            catch(e:Exception){continuous=false;phase="음성 처리 실패 · "+(e.message?:"연결을 확인해 주세요")}
            finally{recording=false;recordingJob=null;stopRecording.set(true)}
        }
    }
    val micPermission=rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()){
        if(it)record() else phase="마이크 권한이 필요합니다"
    }
    LaunchedEffect(roomId){
        try{
            voiceCapabilities=hosted.capabilities()
            if(originalAccount==null)originalAccount=cloud.savedAccountId()
            checked=true
        }catch(cancelled:CancellationException){throw cancelled}
        catch(_:Exception){phase="인터넷 연결을 확인해 주세요";checked=true}
    }
    LaunchedEffect(Unit){
        deviceSpeech=try{voice.synthesis.availability(context)}
        catch(e:CancellationException){throw e}
        catch(_:Exception){null}

    }
    // Entering the call screen is an explicit user action. Ask for microphone access once.
    LaunchedEffect(checked,sttAvailable){
        if(checked && sttAvailable && sessionValid() && !started){
            started=true
            if(ContextCompat.checkSelfPermission(context,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)record()
            else micPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }
    LaunchedEffect(roomId){while(true){delay(1000);if(started)elapsed++}}
    // Auto-listen only after a successful response and explicit user opt-in.
    // Do not keep the microphone open while a job awaits approval or fails.
    LaunchedEffect(nextTurn){
        if(nextTurn>0&&continuous&&!muted&&!recording&&waiting==null&&sessionValid()&&
            ContextCompat.checkSelfPermission(context,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)record()
    }
    LaunchedEffect(room?.sessionId, state.settings.lang, checked, cloud.savedAccountId()){
        if(!checked)return@LaunchedEffect
        if(originalAccount==null){
            continuous=false
            phase="로그인하면 음성 인식을 사용할 수 있습니다."
            return@LaunchedEffect
        }
        if(!sessionValid()||(if(state.settings.lang==Lang.KO)"ko" else "en")!=language){
            continuous=false;stopRecording.set(true);recordingJob?.cancel();speakingJob?.cancel();waiting=null
            phase="대화방 또는 계정 변경으로 음성 대화 중지"
        }
    }
    LaunchedEffect(room?.messages,waiting){
        val id=waiting?:return@LaunchedEffect
        val activeRoom=room?.takeIf{it.sessionId==originalSession}
        if(activeRoom==null||!sessionValid()){
            continuous=false;waiting=null;phase="대화 세션 변경으로 중지";return@LaunchedEffect
        }
        val owner=activeRoom.messages.firstOrNull{it.id==id}
        if(owner?.status==MessageStatus.FAILED||owner?.jobStatus in setOf("cancelled","failed","interrupted")){
            continuous=false;waiting=null;phase="작업 실패 · 대화 기록에서 확인해 주세요";return@LaunchedEffect
        }
        val reply=activeRoom.messages.firstOrNull{it.replyTo==id&&it.sender==MessageSender.ASSISTANT}
        if(reply!=null){
            waiting=null
            answer=reply.text
            if(owner?.jobStatus=="needs_review"){
                continuous=false
                phase="도구 실행 승인 필요 · 대화방에서 검토해 주세요"
            }else if(!playbackEnabled){
                phase="답변 완료"
                if(continuous&&!muted)nextTurn++
            }else if(ttsMode==VoiceTtsMode.NONE){
                continuous=false
                phase="텍스트 답변 완료 · 이 기기에서 사용할 수 있는 음성 출력이 없습니다"
            }else{
                speakingJob?.cancel()
                speakingJob=scope.launch{
                    var device:VoicePlaybackSession?=null
                    try{
                        var mode=ttsMode
                        if(mode==VoiceTtsMode.DEVICE){
                            device=voice.synthesis.open(context,language)
                                ?: error("기기 음성 엔진을 시작하지 못했습니다")
                        }
                        phase=if(mode==VoiceTtsMode.CLOUD)"답변 준비 중"
                            else "답변 준비 중"
                        var interrupted=false
                        for(chunk in reply.text.take(2400).chunked(600)){
                            check(sessionValid()){"대화방 또는 계정 변경"}
                            val stop=AtomicBoolean(false)
                            var captured:ByteArray?=null
                            if(mode==VoiceTtsMode.CLOUD){
                                val audio=try{hosted.synthesize(chunk,language)}
                                catch(cancelled:CancellationException){throw cancelled}
                                catch(_:Exception){null}
                                if(audio==null){
                                    // A hosted TTS outage must not silence a configured
                                    // device engine. No cloud text leaves the device here.
                                    if(deviceTtsForLanguage){
                                        mode=VoiceTtsMode.DEVICE
                                        device=voice.synthesis.open(context,language)
                                    }
                                    if(device==null)error("클라우드·기기 음성 출력을 사용할 수 없습니다")
                                }else{
                                    check(sessionValid()){"대화방 또는 계정 변경"}
                                    if(bargeIn&&canBargeIn&&!muted){
                                        phase="말하는 중 · 말씀하시면 끼어들 수 있어요"
                                        captured=CloudVoicePlayback.playListening(context,audio)
                                    }else{
                                        phase="말하는 중"
                                        CloudVoicePlayback.play(context,audio)
                                    }
                                }
                            }
                            if(mode==VoiceTtsMode.DEVICE){
                                if(device==null)device=voice.synthesis.open(context,language)
                                val speaker=requireNotNull(device){"기기 음성 엔진을 시작하지 못했습니다"}
                                if(bargeIn&&canBargeIn&&!muted){
                                    phase="말하는 중 · 말씀하시면 끼어들 수 있어요"
                                    captured=speaker.speakListening(context,chunk,stop)
                                }else{
                                    phase="말하는 중"
                                    check(speaker.speak(chunk,stop,communication=false)){"기기 음성 재생 실패"}
                                }
                            }
                            if(captured!=null){
                                check(sessionValid()){"대화방 또는 계정 변경"}
                                phase="끼어들기 감지 · 음성 인식 중"
                                val transcript=hosted.transcribe(captured,language)
                                check(sessionValid()){"대화방 또는 계정 변경"}
                                recognized=transcript
                                val nextMessage=vm.sendMessage(roomId,transcript,preserveDraft=true) ?: error("대화방 작업 접수 실패")
                                answer=""
                                waiting=nextMessage
                                phase="도미니온이 끼어든 요청을 처리 중"
                                interrupted=true
                                break
                            }
                        }
                        if(!interrupted){
                            phase=if(continuous)"답변 완료 · 다음 발화 준비 중" else "답변 완료 · 마이크를 눌러 이어서 말씀하세요"
                            if(continuous&&sessionValid())nextTurn++
                        }
                    }catch(cancelled:CancellationException){throw cancelled}
                    catch(e:Exception){
                        continuous=false
                        phase="텍스트 답변 완료 · 음성 출력을 확인해 주세요 ("+(e.message?:"오디오 오류")+")"
                    }finally{
                        device?.close()
                        speakingJob=null
                    }
                }
            }
        }
    }
    StopOnBackground{
        continuous=false;stopRecording.set(true);recordingJob?.cancel();speakingJob?.cancel()
        phase="통화 일시 중지"
    }
    DisposableEffect(roomId){
        onDispose{
            stopRecording.set(true)
            recordingJob?.cancel()
            speakingJob?.cancel()
        }
    }

    // Consumer call controls; the call coroutine remains owned by this composition.
    fun endCall(){continuous=false;stopRecording.set(true);recordingJob?.cancel();speakingJob?.cancel();onDismiss()}
    fun toggleMic(){
        muted=!muted
        if(muted){stopRecording.set(true);recordingJob?.cancel();speakingJob?.cancel();phase="마이크 꺼짐"}
        else if(waiting==null){
            continuous=true
            if(ContextCompat.checkSelfPermission(context,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)record()
            else micPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }
    fun togglePlayback(){
        playbackEnabled=!playbackEnabled
        if(!playbackEnabled&&speakingJob?.isActive==true){
            val previous=speakingJob
            scope.launch{previous?.cancelAndJoin();phase="음성 출력 꺼짐";if(continuous&&!muted&&waiting==null)nextTurn++}
        }
    }
    val elapsedText="${elapsed/60}:${(elapsed%60).toString().padStart(2,'0')}"
    val status=when{
        !checked->"연결 중…"
        !sttAvailable->"음성 연결 실패"
        muted->"마이크 꺼짐"
        recording->"듣는 중…"
        waiting!=null->"생각 중…"
        speakingJob?.isActive==true->"말하는 중…"
        else->phase
    }
    val accent=Color(character?.color?:0xFFEF5548)
    val background=Brush.verticalGradient(listOf(accent.copy(alpha=0.55f),Color(0xFF111216)),endY=1800f)
    @Composable fun Avatar(size:androidx.compose.ui.unit.Dp){
        if(character!=null)AssistantAvatar(accent,character.shape,size=size,breathing=recording||speakingJob?.isActive==true,photo=character.avatarPhoto)
        else Box(Modifier.size(size).clip(CircleShape).background(accent),contentAlignment=Alignment.Center){GlyphIcon(Glyph.PERSON,Color.White,size=28.dp)}
    }
    @Composable fun Control(glyph:Glyph,label:String,fill:Color,tint:Color,action:()->Unit,end:Boolean=false){
        Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(7.dp)){
            FilledIconButton(onClick=action,modifier=Modifier.size(62.dp),colors=IconButtonDefaults.filledIconButtonColors(containerColor=fill,contentColor=tint)){
                GlyphIcon(glyph,tint,size=25.dp,modifier=if(end)Modifier.rotate(135f)else Modifier)
            }
            Text(label,color=Color.White,style=MaterialTheme.typography.labelMedium)
        }
    }
    @Composable fun Controls(){
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceEvenly){
            Control(if(playbackEnabled)Glyph.SPEAKER else Glyph.SPEAKER_OFF,"음성",if(playbackEnabled)Color.White else Color(0xFF26282C),if(playbackEnabled)Color.Black else Color.White,::togglePlayback)
            Control(Glyph.PHONE,"종료",Color(0xFFFF1738),Color.White,::endCall,true)
            Control(Glyph.MIC,if(muted)"마이크 켜기" else "음소거",if(muted)Color.White else Color(0xFF26282C),if(muted)Color.Black else Color.White,::toggleMic)
        }
    }
    if(minimized){
        Popup(alignment=Alignment.TopCenter,properties=PopupProperties(focusable=false)){
            Column(Modifier.padding(horizontal=10.dp,vertical=28.dp).fillMaxWidth().clip(RoundedCornerShape(28.dp)).background(Color(0xFF16171A)).background(background).padding(14.dp),horizontalAlignment=Alignment.CenterHorizontally){
                Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.SpaceBetween){
                    Avatar(44.dp)
                    Column(horizontalAlignment=Alignment.CenterHorizontally){Text(character?.name?:"AI 비서",color=Color.White);Text(elapsedText+" · "+status,color=Color.White.copy(alpha=0.8f),style=MaterialTheme.typography.labelSmall)}
                    TextButton(onClick={minimized=false}){Text("확대",color=Color.White)}
                }
                Spacer(Modifier.height(12.dp));Controls()
            }
        }
    }else Dialog(onDismissRequest={minimized=true},properties=DialogProperties(usePlatformDefaultWidth=false,decorFitsSystemWindows=false)){
        Column(Modifier.fillMaxSize().background(Color(0xFF111216)).background(background).statusBarsPadding().navigationBarsPadding().padding(20.dp),horizontalAlignment=Alignment.CenterHorizontally){
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
                TextButton(onClick={minimized=true}){Text("축소",color=Color.White)}
                TextButton(onClick={minimized=true}){Text("대화 보기",color=Color.White)}
            }
            Spacer(Modifier.height(20.dp));Avatar(106.dp);Spacer(Modifier.height(12.dp))
            Text(character?.name?:"AI 비서",color=Color.White,style=MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(32.dp));Text(if(checked&&sttAvailable)elapsedText else "연결 중…",color=Color.White,style=MaterialTheme.typography.headlineSmall)
            Text(status,color=Color.White.copy(alpha=0.82f),style=MaterialTheme.typography.bodyMedium)
            if(checked&&!sttAvailable)TextButton(onClick={scope.launch{try{voiceCapabilities=hosted.capabilities();phase="연결 확인"}catch(e:CancellationException){throw e}catch(_:Exception){phase="연결 실패"}}}){Text("다시 연결",color=Color.White)}
            Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(vertical=24.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
                if(recognized.isNotBlank())Text(recognized,color=Color.White.copy(alpha=0.78f),style=MaterialTheme.typography.bodyMedium)
                if(answer.isNotBlank())Text(answer,color=Color.White,style=MaterialTheme.typography.bodyLarge)
            }
            if(checked&&sttAvailable&&!recording&&waiting==null&&!muted&&speakingJob?.isActive!=true)TextButton(onClick={continuous=true;if(ContextCompat.checkSelfPermission(context,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)record()else micPermission.launch(Manifest.permission.RECORD_AUDIO)}){Text("다시 말하기",color=Color.White)}
            Controls();Spacer(Modifier.height(24.dp))
        }
    }
}
