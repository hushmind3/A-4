package com.dominion.mobile.ui.screens.chats

import android.widget.Toast
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.runtime.rememberCoroutineScope
import com.dominion.mobile.platform.attachments.LocalAttachment
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.dominion.mobile.DominionApplication
import com.dominion.mobile.platform.audio.DeviceRecognitionUnavailable
import com.dominion.mobile.platform.audio.EngineVoiceAudio
import com.dominion.mobile.platform.audio.NoSpeechDetected
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.Job
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import com.dominion.mobile.platform.attachments.CameraCapture
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dominion.mobile.data.model.AppState
import com.dominion.mobile.data.model.Lang
import com.dominion.mobile.data.model.MessageKind
import com.dominion.mobile.data.model.CardKind
import com.dominion.mobile.data.model.Character
import com.dominion.mobile.data.model.Message
import com.dominion.mobile.data.model.MessageCard
import com.dominion.mobile.data.model.MessageSender
import com.dominion.mobile.data.model.MessageStatus
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.components.ChatCardView
import com.dominion.mobile.ui.components.DateDivider
import com.dominion.mobile.ui.components.Glyph
import com.dominion.mobile.ui.components.GlyphButton
import com.dominion.mobile.ui.components.GlyphIcon
import com.dominion.mobile.ui.components.AssistantAvatar
import com.dominion.mobile.ui.components.MessageBubble
import com.dominion.mobile.ui.components.AppBottomSheet
import com.dominion.mobile.ui.components.PrimaryDialog
import com.dominion.mobile.ui.components.SheetRow
import com.dominion.mobile.ui.components.SheetTitle
import com.dominion.mobile.ui.components.TypingBubble
import com.dominion.mobile.ui.components.toast
import com.dominion.mobile.ui.theme.LocalDominionPalette
import com.dominion.mobile.ui.tr
import com.dominion.mobile.util.asDayHeader

private sealed interface ChatEntry {
    data class Day(val label: String) : ChatEntry
    data class Item(val message: Message) : ChatEntry
    data object Typing : ChatEntry
}

@Composable
fun ChatRoomScreen(
    state: AppState,
    vm: AppViewModel,
    conversationId: String,
    onBack: () -> Unit,
    onCharacter: (String) -> Unit,
    onRoomInfo: () -> Unit,
    onSearch: () -> Unit,
    onStartCall: (Boolean) -> Unit,
    onNavigate: (String) -> Unit,
    onOpenDrawer: (() -> Unit)? = null
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    fun dismissComposer() {
        keyboard?.hide()
        focusManager.clearFocus(force = true)
    }
    val clipboard = LocalClipboardManager.current
    val conversation = state.conversation(conversationId)
    val character = conversation?.let { state.character(it.characterId) }

    if (conversation == null || character == null) {
        LaunchedEffect(Unit) { onBack() }
        return
    }

    LaunchedEffect(conversationId) {
        if(conversationId.startsWith("phone-call:"))while(true){
            try{vm.refreshPhoneCall(conversationId)}catch(e:kotlinx.coroutines.CancellationException){throw e}catch(_:Exception){}
            kotlinx.coroutines.delay(3_000)
        }
        if(vm.localExecution)while(true){
            try{vm.refreshWorkConversation(conversationId)}catch(e:kotlinx.coroutines.CancellationException){throw e}catch(_:Exception){}
            kotlinx.coroutines.delay(4_000)
        }
    }
    LaunchedEffect(conversationId) { vm.refreshConversation(conversationId) }

    var liveTurns by remember(conversationId, conversation.sessionId) {
        mutableStateOf<List<com.dominion.mobile.data.remote.LiveTurn>>(emptyList())
    }
    val visibleTurns = liveTurns.filter { turn ->
        conversation.messages.any { message ->
            message.sender == MessageSender.USER && message.id == turn.sourceMessageId &&
                message.jobStatus in setOf("queued", "running")
        }
    }
    var draft by remember(conversationId, conversation.sessionId) { mutableStateOf(conversation.draft) }
    var showAttach by remember { mutableStateOf(false) }
    var voiceConversation by remember(conversationId, conversation.sessionId) { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }
    var workSheetRequest by remember(conversationId) { mutableStateOf(0) }
    var messageMenu by remember { mutableStateOf<Message?>(null) }
    var miniAppMessage by remember(conversationId, conversation.sessionId) { mutableStateOf<Message?>(null) }
    var createMiniApp by remember(conversationId, conversation.sessionId) { mutableStateOf(false) }
    var createPhonePlan by remember(conversationId, conversation.sessionId) { mutableStateOf(false) }
    var workflowGoal by remember(conversationId, conversation.sessionId) { mutableStateOf<String?>(null) }
    var phonePlanMessage by remember(conversationId, conversation.sessionId) { mutableStateOf<Message?>(null) }
    var attachmentViewer by remember(conversationId, conversation.sessionId) {
        mutableStateOf<com.dominion.mobile.data.model.ArchiveItem?>(null)
    }
    var showReport by remember { mutableStateOf(false) }
    var confirmRewind by remember { mutableStateOf(false) }
    var confirmClear by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    var selectedAttachment by remember(conversationId) { mutableStateOf<LocalAttachment?>(null) }
    var attachmentBusy by remember(conversationId) { mutableStateOf(false) }
    var saveId by remember(conversationId) { mutableStateOf<String?>(null) }

    fun prepareAttachment(uri: Uri) {
        if (attachmentBusy) return
        attachmentBusy = true
        scope.launch {
            try { selectedAttachment = LocalAttachment.fromUri(context.applicationContext, uri) }
            catch (e: CancellationException) { throw e }
            catch (_: Exception) { context.toast(tr(lang, "파일을 읽을 수 없습니다. 최대 8MiB입니다.", "Could not read file. Maximum 8 MiB.")) }
            finally { attachmentBusy = false }
        }
    }
    val container=remember(context){(context.applicationContext as DominionApplication).container}
    val dictationStop=remember(conversationId,conversation.sessionId){AtomicBoolean(false)}
    var dictationJob by remember(conversationId,conversation.sessionId){mutableStateOf<Job?>(null)}
    var recording by remember(conversationId,conversation.sessionId){mutableStateOf(false)}
    var processingVoice by remember(conversationId,conversation.sessionId){mutableStateOf(false)}
    var partialVoice by remember(conversationId,conversation.sessionId){mutableStateOf("")}
    val voiceBusy=recording||processingVoice
    fun cancelDictation(){
        dictationStop.set(true);dictationJob?.cancel()
    }
    fun startDictation(){
        if(voiceBusy||attachmentBusy||vm.state.value.call!=null)return
        val session=conversation.sessionId?:return
        val account=container.cloudAccount.savedAccountId()
        val language=if(lang==Lang.KO)"ko" else "en"
        fun valid()=vm.state.value.conversation(conversationId)?.sessionId==session&&
            container.cloudAccount.savedAccountId()==account&&vm.state.value.call==null
        dictationStop.set(false);partialVoice="";processingVoice=true
        dictationJob=scope.launch{
            try{
                val recognition=container.voiceModules.recognition
                suspend fun hosted():String{
                    check(container.hostedVoice.capabilities().stt){"음성 인식 연결을 확인해 주세요."}
                    check(valid()&&!dictationStop.get())
                    processingVoice=false;recording=true
                    val wav=EngineVoiceAudio.record(context,dictationStop,maxSeconds=20)
                    recording=false;processingVoice=true
                    check(valid())
                    return container.hostedVoice.transcribe(wav,language)
                }
                check(valid())
                val spoken=if(recognition.available(context)){
                    processingVoice=false;recording=true
                    try{recognition.listenUntil(context,language,dictationStop){partialVoice=it}}
                    catch(_:DeviceRecognitionUnavailable){if(dictationStop.get())throw NoSpeechDetected();hosted()}
                }else hosted()
                check(valid())
                draft=listOf(draft,spoken.trim()).filter{it.isNotBlank()}.joinToString(" ")
                vm.setDraft(conversationId,draft)
            }catch(e:CancellationException){throw e}
            catch(_:NoSpeechDetected){context.toast(tr(lang,"인식된 말이 없습니다.","No speech recognized."))}
            catch(_:Exception){context.toast(tr(lang,"음성 인식 실패 · 다시 시도해 주세요.","Voice recognition failed. Try again."))}
            finally{recording=false;processingVoice=false;partialVoice="";dictationJob=null}
        }
    }
    val dictationPermission=rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()){
        if(it)startDictation() else context.toast(tr(lang,"마이크 권한이 필요합니다.","Microphone permission required."))
    }
    fun toggleDictation(){
        if(recording){dictationStop.set(true);recording=false;processingVoice=true;return}
        if(processingVoice){cancelDictation();return}
        if(vm.state.value.call!=null){context.toast(tr(lang,"통화를 종료한 후 녹음하세요.","End the call before recording."));return}
        if(ContextCompat.checkSelfPermission(context,Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)startDictation()
        else dictationPermission.launch(Manifest.permission.RECORD_AUDIO)
    }
    val lifecycle=LocalLifecycleOwner.current
    DisposableEffect(lifecycle,conversationId,conversation.sessionId){
        val observer=LifecycleEventObserver{_,event->
            if(event==Lifecycle.Event.ON_PAUSE||event==Lifecycle.Event.ON_RESUME) dismissComposer()
            if(event==Lifecycle.Event.ON_STOP) cancelDictation()
        }
        lifecycle.lifecycle.addObserver(observer)
        onDispose{lifecycle.lifecycle.removeObserver(observer);cancelDictation()}
    }
    LaunchedEffect(state.call?.sessionId){if(state.call!=null)cancelDictation()}
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let(::prepareAttachment)
    }
    val filePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let(::prepareAttachment)
    }
    var pendingPhoto by rememberSaveable(conversationId) { mutableStateOf<String?>(null) }
    var photoSession by rememberSaveable(conversationId) { mutableStateOf<String?>(null) }
    val fullCamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { saved ->
        val key = pendingPhoto
        val expectedSession = photoSession
        pendingPhoto = null
        photoSession = null
        if (key != null) {
            if (!saved || vm.state.value.conversation(conversationId)?.sessionId != expectedSession) {
                CameraCapture.discard(context, key)
            } else {
                attachmentBusy = true
                scope.launch {
                    try {
                        selectedAttachment = CameraCapture.read(context.applicationContext, key)
                    } catch (e: CancellationException) { throw e }
                    catch (_: Exception) { context.toast(tr(lang, "촬영 파일 읽기 실패", "Could not read captured photo")) }
                    finally { CameraCapture.discard(context, key); attachmentBusy = false }
                }
            }
        }
    }
    fun launchFullCamera() {
        if (attachmentBusy || pendingPhoto != null) return
        runCatching {
            val capture = CameraCapture.create(context)
            pendingPhoto = capture.key
            photoSession = vm.state.value.conversation(conversationId)?.sessionId
            fullCamera.launch(capture.uri)
        }.onFailure {
            pendingPhoto?.let { CameraCapture.discard(context, it) }
            pendingPhoto = null; photoSession = null
            context.toast(tr(lang, "카메라 앱을 열 수 없습니다.", "Camera unavailable"))
        }
    }
    val fullCameraPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) launchFullCamera() else context.toast(tr(lang, "카메라 권한이 필요합니다.", "Camera permission required"))
    }
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null && !attachmentBusy) {
            attachmentBusy = true
            scope.launch {
                try { selectedAttachment = LocalAttachment.fromCameraPreview(bitmap) }
                catch (e: CancellationException) { throw e }
                catch (_: Exception) { context.toast(tr(lang, "사진을 읽을 수 없습니다.", "Could not read photo.")) }
                finally { attachmentBusy = false }
            }
        }
    }
    val cameraPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) runCatching { camera.launch(null) }.onFailure {
            context.toast(tr(lang, "카메라 앱을 열 수 없습니다.", "Camera unavailable"))
        } else context.toast(tr(lang, "카메라 권한이 필요합니다.", "Camera permission required"))
    }
    val saveDocument = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/octet-stream")) { uri ->
        val id = saveId
        saveId = null
        if (id != null && uri != null) scope.launch {
            try {
                val bytes = vm.downloadAttachment(conversationId, id)
                withContext(Dispatchers.IO) { requireNotNull(context.contentResolver.openOutputStream(uri, "w")).use { it.write(bytes) } }
                context.toast(tr(lang, "원본 파일을 저장했습니다.", "Original file saved"))
            } catch (e: CancellationException) { throw e }
            catch (_: Exception) { context.toast(tr(lang, "파일 다운로드 또는 저장 실패", "File download or save failed")) }
        }
    }

    val entries = remember(conversation.messages, state.typingConversationId, lang) {
        buildList {
            var lastDay = ""
            conversation.messages.forEach { message ->
                val day = message.createdAt.asDayHeader(lang)
                if (day != lastDay) {
                    add(ChatEntry.Day(day))
                    lastDay = day
                }
                add(ChatEntry.Item(message))
            }
            if (state.typingConversationId == conversationId) add(ChatEntry.Typing)
        }
    }
    val listState = rememberLazyListState()
    LaunchedEffect(entries.size, conversation.messages.lastOrNull()?.id, state.typingConversationId) {
        if (entries.isNotEmpty()) listState.animateScrollToItem(entries.lastIndex)
    }

    fun send() {
        if (attachmentBusy||voiceBusy) return
        val attachment = selectedAttachment
        if (attachment != null) {
            val prompt = draft
            dismissComposer()
            attachmentBusy = true
            scope.launch {
                try {
                    vm.sendAttachment(conversationId, prompt, attachment.name, attachment.mimeType, attachment.bytes)
                    selectedAttachment = null
                    draft = ""
                    vm.setDraft(conversationId, "")
                } catch (e: CancellationException) { throw e }
                catch (_: Exception) {
                    context.toast(tr(lang, "첨부 실패 · 파일을 다시 전송할 수 있습니다.", "Attachment failed · retry sending"))
                } finally { attachmentBusy = false }
            }
            return
        }
        if (draft.isBlank()) return
        vm.sendMessage(conversationId, draft)
        dismissComposer()
        draft = ""
        vm.setDraft(conversationId, "")
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(p.screen)
            .statusBarsPadding()
            .imePadding()
    ) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onOpenDrawer ?: onBack) {
                Icon(if(onOpenDrawer!=null)Icons.Filled.Menu else Icons.Filled.ArrowBack,
                    tr(lang,if(onOpenDrawer!=null)"메뉴" else "뒤로",if(onOpenDrawer!=null)"Menu" else "Back"),
                    tint=p.textPrimary)
            }
            Row(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onCharacter(character.id) }
                    .padding(vertical = 2.dp, horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AssistantAvatar(Color(character.color), character.shape, size = 34.dp, photo = character.avatarPhoto)
                Spacer(Modifier.width(9.dp))
                Column {
                    Text(
                        conversation.title(state.characters),
                        style = MaterialTheme.typography.titleSmall,
                        color = p.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        if (state.typingConversationId == conversationId) {
                            tr(lang, "답변 준비 중…", "Preparing a reply…")
                        } else if (character.online) {
                            tr(lang, "지금 대화 가능", "Available now")
                        } else {
                            character.tagline
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (character.online) p.blue else p.textTertiary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            IconButton(onClick = { showMenu = true }) {
                Icon(Icons.Filled.MoreVert, "More", tint = p.textPrimary, modifier = Modifier.size(21.dp))
            }
        }

        if(state.call?.conversationId==conversationId){
            CallScreen(state,vm,onBack={},onOpenChat={},embedded=true,onExpand={onStartCall(false)})
        }

        RoomExecutionControls(vm, conversationId, onPreview = { liveTurns = it },
            openRequest = workSheetRequest, showLauncher = !vm.localExecution || conversationId.startsWith("work:"))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
        ) {
            items(entries.size) { index ->
                when (val entry = entries[index]) {
                    is ChatEntry.Day -> DateDivider(entry.label)
                    is ChatEntry.Item -> Column {
                        if (entry.message.sender == MessageSender.ASSISTANT && entry.message.authorAgentId != null) {
                            Text(state.character(entry.message.authorAgentId)?.name ?: entry.message.authorAgentId,
                                style = MaterialTheme.typography.labelSmall, color = p.textSecondary,
                                modifier = Modifier.padding(start = 40.dp, top = 5.dp))
                        }
                        MessageBubble(
                            message = entry.message,
                            character = state.character(entry.message.authorAgentId.orEmpty()) ?: character,
                            onLongPress = { messageMenu = entry.message },
                            onCardAction = {
                                when (entry.message.card?.kind) {
                                    CardKind.TASK -> onNavigate(com.dominion.mobile.ui.nav.Routes.TASKS)
                                    CardKind.LINK -> {
                                        val link = entry.message.card?.let { card ->
                                            listOf(card.subtitle, card.meta, card.title, entry.message.text)
                                                .firstOrNull { value ->
                                                    runCatching {
                                                        val uri = java.net.URI(value.trim())
                                                        uri.scheme in setOf("https", "http") && !uri.host.isNullOrBlank() && uri.userInfo == null
                                                    }.getOrDefault(false)
                                                }
                                        }
                                        if (link == null) context.toast(tr(lang, "유효한 웹 링크가 없습니다.", "No valid web link"))
                                        else runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link.trim()))) }
                                            .onFailure { context.toast(tr(lang, "링크 열기 실패", "Cannot open link")) }
                                    }
                                    CardKind.FILE, CardKind.IMAGE -> {
                                        val id = entry.message.attachmentIds.orEmpty().firstOrNull()
                                        if (id == null) context.toast(tr(lang, "원본 파일 정보 없음", "No original attachment"))
                                        else {
                                            saveId = id
                                            runCatching { saveDocument.launch(entry.message.card?.title ?: "attachment") }.onFailure { saveId = null }
                                        }
                                    }
                                    else -> onNavigate(com.dominion.mobile.ui.nav.Routes.TASKS)
                                }
                            }
                        )
                        if (entry.message.sender == MessageSender.ASSISTANT && entry.message.status == MessageStatus.SENT &&
                            conversation.sessionId != null &&
                            remember(entry.message.id, entry.message.text) {
                                com.dominion.mobile.data.MiniAppDocument.fromMessage(entry.message.text) != null
                            }) {
                            androidx.compose.material3.OutlinedButton(onClick = { miniAppMessage = entry.message },
                                modifier = Modifier.padding(start = 40.dp, bottom = 8.dp)) { Text("미니앱 실행") }
                        }
                        if(vm.localExecution&&entry.message.sender==MessageSender.ASSISTANT&&
                            entry.message.text==com.dominion.mobile.data.ErrandWorkflowDraft.CHAT_OFFER){
                            val owner=conversation.messages.firstOrNull{it.id==entry.message.replyTo&&
                                it.sender==MessageSender.USER&&it.jobStatus=="needs_review"}
                            if(owner!=null&&owner.text.trim().length in 3..1500){
                                androidx.compose.material3.OutlinedButton(onClick={workflowGoal=owner.text.trim()},
                                    modifier=Modifier.padding(start=40.dp,bottom=8.dp)){Text("복합 업무 계획 검토")}
                            }
                        }
                        if(entry.message.sender==MessageSender.ASSISTANT &&
                            remember(entry.message.id,entry.message.text){com.dominion.mobile.data.PhoneNavigationPlan.fromMessage(entry.message.text)!=null}){
                            val owner=conversation.messages.firstOrNull{it.id==entry.message.replyTo}
                            val phoneTask=state.tasks.firstOrNull{it.engineRoomId==conversationId&&it.phonePackage!=null}
                            if(phoneTask==null||owner?.jobStatus=="needs_review"&&
                                (phoneTask.workflowId==null||com.dominion.mobile.data.TaskHandoff.ready(phoneTask))){
                                androidx.compose.material3.OutlinedButton(onClick={phonePlanMessage=entry.message},
                                    modifier=Modifier.padding(start=40.dp,bottom=8.dp)){Text("앱 업무 실행")}
                            }
                        }
                        if(entry.message.sender==MessageSender.USER && entry.message.jobStatus!=null){
                            val receipts=state.mobileActions.orEmpty().filter{it.roomId==conversationId&&
                                it.messageId==entry.message.id&&it.session==conversation.sessionId}
                            val isWork=entry.message.kind==MessageKind.TASK || receipts.isNotEmpty() ||
                                com.dominion.mobile.data.harness.MobileCore.explicitSearch(entry.message.text) ||
                                entry.message.jobStatus=="needs_review"
                            if(isWork){
                                val reply=conversation.messages.firstOrNull{it.sender==MessageSender.ASSISTANT&&it.replyTo==entry.message.id}
                                val linked=state.tasks.firstOrNull{task->
                                    task.engineJobId?.startsWith("work:")==true &&
                                        com.dominion.mobile.data.remote.TaskDispatch.sourceAction(state,task)?.let{
                                            it.messageId==entry.message.id&&it.roomId==conversationId
                                        }==true
                                }
                                val detail=linked?.engineRoomId?.let{state.conversation(it)}
                                MobileTaskCard(entry.message,receipts,character,reply?.createdAt,
                                    onReview={workSheetRequest++},task=linked,events=detail?.messages.orEmpty(),
                                    onOpenWork=linked?.engineRoomId?.let{roomId->{onNavigate(com.dominion.mobile.ui.nav.Routes.chat(roomId))}})
                            }
                        }
                        if (entry.message.sender == MessageSender.USER &&
                            entry.message.status != MessageStatus.SENT) {
                            Text(
                                text = if (entry.message.status == MessageStatus.FAILED)
                                    tr(lang, "전송 실패 · 눌러서 재시도", "Failed · tap to retry")
                                else tr(lang, "전송 중…", "Sending…"),
                                color = if (entry.message.status == MessageStatus.FAILED) p.blue else p.textTertiary,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier
                                    .align(Alignment.End)
                                    .padding(end = 12.dp, top = 2.dp)
                                    .then(if (entry.message.status == MessageStatus.FAILED)
                                        Modifier.clickable {
                                            vm.retryMessage(conversationId, entry.message.id)
                                        } else Modifier)
                            )
                        }
                    }
                    ChatEntry.Typing -> if (visibleTurns.isEmpty()) TypingBubble(character)
                }
            }
            items(visibleTurns.size) { index ->
                val turn = visibleTurns[index]
                Column(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                    Text((state.character(turn.agentId.orEmpty())?.name ?: character.name) +
                        " · " + tr(lang, "생성 중 · 미확정", "Generating · provisional"),
                        color = p.textSecondary, style = MaterialTheme.typography.labelSmall)
                    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(p.cardSoft).padding(12.dp)) {
                        Text(turn.text.ifBlank {
                            turn.tool?.let { tr(lang, "도구 실행: ", "Running tool: ") + it }
                                ?: tr(lang, "응답 준비 중", "Preparing response")
                        }, color = p.textPrimary)
                    }
                }
            }
        }
        LaunchedEffect(visibleTurns.map { it.turnId to it.text.length }, entries.size) {
            if (visibleTurns.isNotEmpty()) {
                val total = entries.size + visibleTurns.size
                if (total > 0 && listState.firstVisibleItemIndex >= (entries.size - 6).coerceAtLeast(0))
                    listState.scrollToItem(total - 1)
            }
        }

        selectedAttachment?.let { attachment ->
            val thumbnail by androidx.compose.runtime.produceState<android.graphics.Bitmap?>(null, attachment) {
                value = if (attachment.mimeType.startsWith("image/")) withContext(Dispatchers.IO) {
                    CameraCapture.thumbnail(attachment.bytes)
                } else null
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically) {
                if (thumbnail != null) Image(requireNotNull(thumbnail).asImageBitmap(), contentDescription = attachment.name,
                    modifier = Modifier.size(52.dp).clip(RoundedCornerShape(8.dp)),
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop)
                else GlyphIcon(Glyph.FILE, p.blue, size = 18.dp)
                if (attachment.mimeType.startsWith("image/")) androidx.compose.material3.TextButton(
                    enabled = !attachmentBusy && draft.isBlank(),
                    onClick = {
                        draft = tr(lang, "이 사진의 내용을 확인하고 설명해줘.", "Examine and describe this photo.")
                        vm.setDraft(conversationId, draft)
                    }) { Text(tr(lang, "사진 분석", "Analyze")) }
                Text(attachment.name, modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                    color = p.textPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                androidx.compose.material3.TextButton(enabled = !attachmentBusy, onClick = { selectedAttachment = null }) {
                    Text(tr(lang, "취소", "Remove"))
                }
            }
        }
        if (attachmentBusy) androidx.compose.material3.LinearProgressIndicator(Modifier.fillMaxWidth())

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(p.screen)
                .navigationBarsPadding()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Box(
                Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(p.raised)
                    .clickable { showAttach = true },
                contentAlignment = Alignment.Center
            ) {
                GlyphIcon(Glyph.PLUS, p.textPrimary, size = 20.dp)
            }
            Spacer(Modifier.width(8.dp))
            Row(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(22.dp))
                    .background(p.input)
                    .padding(horizontal = 15.dp, vertical = 10.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                if(voiceBusy){
                    Text(if(processingVoice)tr(lang,"음성 변환 중…","Transcribing…") else partialVoice.ifBlank{tr(lang,"듣는 중…","Listening…")},
                        modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodyLarge,color=p.textSecondary,maxLines=4)
                }else BasicTextField(
                    value = draft,
                    enabled = !attachmentBusy,
                    onValueChange = {
                        draft = it
                        if (it.length % 8 == 0) vm.setDraft(conversationId, it)
                    },
                    modifier = Modifier.weight(1f),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(color = p.textPrimary, fontSize = 15.sp),
                    cursorBrush = SolidColor(p.textPrimary),
                    maxLines = 4,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = { send() }),
                    decorationBox = { inner ->
                        Box {
                            if (draft.isEmpty()) {
                                Text(
                                    tr(lang, "도미니온에게 메시지", "Message your Dominion"),
                                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = 15.sp),
                                    color = p.textTertiary
                                )
                            }
                            inner()
                        }
                    }
                )
            }
            Spacer(Modifier.width(8.dp))
            val hasDraft=draft.isNotBlank()||selectedAttachment!=null
            GlyphButton(
                glyph=if(recording)Glyph.STOP else if(processingVoice)Glyph.CLOSE else if(hasDraft)Glyph.SEND else Glyph.MIC,
                onClick={if(voiceBusy||!hasDraft)toggleDictation() else send()},
                contentDescription=when{recording->tr(lang,"녹음 정지","Stop recording");processingVoice->tr(lang,"취소","Cancel");hasDraft->tr(lang,"전송","Send");else->tr(lang,"음성 입력","Dictate")},
                background=if(voiceBusy)p.control else if(hasDraft)p.blue else p.raised,
                tint=if(voiceBusy)p.danger else if(hasDraft)p.onBubbleOutgoing else p.textPrimary,
                size=48.dp
            )
            Spacer(Modifier.width(6.dp))
            GlyphButton(Glyph.PHONE,onClick={
                if(state.call?.conversationId==conversationId)onStartCall(false)
                else if(!vm.startCall(conversationId,false,realtimeAgent=true))
                    context.toast(tr(lang,"음성 통화를 시작할 수 없습니다.","Unable to start voice call"))
            },contentDescription=tr(lang,"전화","Call"),background=p.raised,size=42.dp)
        }
    }

    if (voiceConversation) {
        com.dominion.mobile.ui.components.MobileVoiceConversationDialog(
            vm,conversationId,onDismiss={voiceConversation=false})
    }
    if (showAttach) {
        AppBottomSheet(onDismiss = { showAttach = false }) {
            SheetTitle(tr(lang, "무엇을 보낼까요?", "What would you like to send?"))
            SheetRow(tr(lang, "사진", "Photo"), Glyph.IMAGE) {
                showAttach = false
                if (!attachmentBusy) runCatching { photoPicker.launch("image/*") }.onFailure {
                    context.toast(tr(lang, "사진 선택기를 열 수 없습니다.", "Photo picker unavailable"))
                }
            }
            SheetRow(tr(lang, "카메라 촬영 · 원본 첨부", "Camera · full-size photo"), Glyph.CAMERA) {
                showAttach = false
                if (!attachmentBusy && pendingPhoto == null) {
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
                        launchFullCamera()
                    else fullCameraPermission.launch(Manifest.permission.CAMERA)
                }
            }
            SheetRow(tr(lang, "카메라 (빠른 미리보기)", "Camera preview"), Glyph.CAMERA) {
                showAttach = false
                if (!attachmentBusy) {
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
                        runCatching { camera.launch(null) }.onFailure { context.toast(tr(lang, "카메라 앱을 열 수 없습니다.", "Camera unavailable")) }
                    else cameraPermission.launch(Manifest.permission.CAMERA)
                }
            }
            SheetRow(tr(lang, "파일", "File"), Glyph.FILE) {
                showAttach = false
                if (!attachmentBusy) runCatching { filePicker.launch("*/*") }.onFailure {
                    context.toast(tr(lang, "파일 선택기를 열 수 없습니다.", "File picker unavailable"))
                }
            }
            SheetRow(tr(lang, "네이티브 미니앱 제작", "Create a native mini app"), Glyph.SPARK) {
                showAttach = false; createMiniApp = true
            }
            SheetRow(tr(lang, "할 일", "Task"), Glyph.TASK) { showAttach = false; onNavigate(com.dominion.mobile.ui.nav.Routes.TASKS) }
            SheetRow(tr(lang, "일정", "Schedule"), Glyph.CALENDAR) { showAttach = false; onNavigate(com.dominion.mobile.ui.nav.Routes.SCHEDULES) }
            SheetRow("휴대폰 앱 조작 계획", Glyph.PLUG) {
                showAttach = false; createPhonePlan = true
            }
            SheetRow(tr(lang, "휴대폰 기능", "Phone actions"), Glyph.PLUG) {
                showAttach = false; onNavigate(com.dominion.mobile.ui.nav.Routes.deviceActions(conversationId))
            }
            SheetRow(tr(lang, "연결", "Connections"), Glyph.PLUG) { showAttach = false; onNavigate(com.dominion.mobile.ui.nav.Routes.CONNECTIONS) }
        }
    }

    if (showMenu) {
        AppBottomSheet(onDismiss = { showMenu = false }) {
            SheetTitle(conversation.title(state.characters), character.tagline)
            SheetRow(tr(lang,"턴 방식 음성 대화","Turn-based voice"),Glyph.MIC){
                showMenu=false
                if(state.call==null&&!voiceBusy)voiceConversation=true
                else context.toast(tr(lang,"다른 음성 연결을 종료하세요.","End the other voice session."))
            }
            SheetRow(tr(lang, "작업 기록", "Work history"), Glyph.TASK) { showMenu=false;workSheetRequest++ }
            SheetRow(tr(lang, "대화방 정보", "Room info"), Glyph.PERSON) { showMenu = false; onRoomInfo() }
            SheetRow(tr(lang, "대화 검색", "Search chat"), Glyph.SEARCH) { showMenu = false; onSearch() }
            SheetRow(
                tr(lang, if (conversation.pinned) "고정 해제" else "고정하기", if (conversation.pinned) "Unpin" else "Pin"),
                Glyph.PIN
            ) { vm.setPinned(conversationId, !conversation.pinned); showMenu = false }
            SheetRow(
                tr(lang, if (conversation.muted) "알림 켜기" else "알림 끄기", if (conversation.muted) "Unmute" else "Mute"),
                Glyph.SPEAKER_OFF
            ) { vm.setMuted(conversationId, !conversation.muted); showMenu = false }
            SheetRow(tr(lang, "대화 되감기 · 마지막 요청 복원", "Rewind · restore last request"), Glyph.REWIND) { showMenu = false; confirmRewind = true }
            SheetRow(tr(lang, "대화 비우기", "Clear chat"), Glyph.CLOSE) { showMenu = false; confirmClear = true }
            SheetRow(tr(lang, "신고하기", "Report"), Glyph.SHIELD) {
                showMenu = false
                showReport = true
            }
        }
    }


    workflowGoal?.let{goal->
        com.dominion.mobile.ui.components.ErrandWorkflowDialog(vm,state,initialGoal=goal,onDismiss={workflowGoal=null})
    }
    if (createPhonePlan) com.dominion.mobile.ui.components.PhonePlanRequestDialog(
        onConfirm = { request ->
            draft = listOf(draft, request).filter { it.isNotBlank() }.joinToString("\n")
            vm.setDraft(conversationId, draft)
            createPhonePlan = false
        }, onDismiss = { createPhonePlan = false })
    phonePlanMessage?.let { message ->
        val plan = remember(message.id, message.text) { com.dominion.mobile.data.PhoneNavigationPlan.fromMessage(message.text) }
        if (plan != null) com.dominion.mobile.ui.components.PhoneNavigationDialog(plan,
            preferReplan=state.tasks.any{it.engineRoomId==conversationId&&it.phonePackage==plan.app},
            replanContext=conversation.sessionId?.takeIf{it.isNotBlank()}?.let{ session ->
                conversation.messages.firstOrNull{it.id==message.replyTo &&
                    it.sender==com.dominion.mobile.data.model.MessageSender.USER && it.text.isNotBlank()}?.let{ owner ->
                    val task=state.tasks.firstOrNull{it.engineRoomId==conversationId&&it.engineMessageId==owner.id&&
                        it.phonePackage==plan.app}
                    com.dominion.mobile.data.PhoneReplanContext(conversationId,session,plan.app,message.id,owner.text.take(4000),
                        task?.kakaoMessage,task?.phonePublicRead==true,task?.phoneTransaction,task?.phonePrivateRead)
                }
            },
            onDismiss = { phonePlanMessage = null },
            onResult = { result ->
                draft = listOf(draft, result).filter { it.isNotBlank() }.joinToString("\n")
                vm.setDraft(conversationId, draft)
                phonePlanMessage = null
            })
    }
    if (createMiniApp) com.dominion.mobile.ui.components.TextPromptDialog(
        title = "미니앱 제작", label = "필요한 업무 앱·편집 표·선택 양식·수식 계산기를 설명하세요.",
        confirmLabel = "요청 작성", singleLine = false, onConfirm = { text ->
            if (text.isNotBlank()) {
                draft = listOf(draft, com.dominion.mobile.data.MiniAppDocument.prompt(text)).filter { it.isNotBlank() }.joinToString("\n")
                vm.setDraft(conversationId, draft)
                createMiniApp = false
            }
        }, onDismiss = { createMiniApp = false })
    miniAppMessage?.let { message ->
        val session = conversation.sessionId
        val document = remember(message.id, message.text) { com.dominion.mobile.data.MiniAppDocument.fromMessage(message.text) }
        if (document != null && !session.isNullOrBlank()) {
            val key = document.storageKey(conversationId, session, message.id)
            com.dominion.mobile.ui.components.MiniAppDialog(document, state.miniAppStates.orEmpty()[key].orEmpty(),
                save = { values -> vm.saveMiniAppState(conversationId, session, message.id, key, values) },
                onDismiss = { miniAppMessage = null },
                onUseResult = { result ->
                    draft = listOf(draft, result).filter { it.isNotBlank() }.joinToString("\n")
                    vm.setDraft(conversationId, draft)
                    miniAppMessage = null
                })
        }
    }
    attachmentViewer?.let { item ->
        com.dominion.mobile.ui.screens.archive.AttachmentViewerDialog(item,
            load = { vm.downloadAttachment(conversationId, requireNotNull(item.attachmentId)) },
            onDismiss = { attachmentViewer = null })
    }
    messageMenu?.let { message ->
        AppBottomSheet(onDismiss = { messageMenu = null }) {
            SheetTitle(tr(lang, "메시지", "Message"))
            if(vm.localExecution&&message.sender==MessageSender.USER&&message.text.trim().length in 3..1500){
                SheetRow("복합 업무로 실행 계획 만들기",Glyph.TASK){
                    workflowGoal=message.text.trim()
                    messageMenu=null
                }
            }
            if (message.sender == MessageSender.ASSISTANT && message.status == MessageStatus.SENT &&
                com.dominion.mobile.data.PhoneNavigationPlan.fromMessage(message.text) != null) {
                SheetRow("앱 조작 검토·실행", Glyph.PLUG) {
                    phonePlanMessage = message; messageMenu = null
                }
            }
            if (message.sender == MessageSender.ASSISTANT && message.status == MessageStatus.SENT &&
                conversation.sessionId != null &&
                com.dominion.mobile.data.MiniAppDocument.fromMessage(message.text) != null) {
                SheetRow("네이티브 미니앱 열기", Glyph.SPARK) {
                    miniAppMessage = message; messageMenu = null
                }
            }
            com.dominion.mobile.data.ArchiveIndex.fromMessage(message).filter { it.attachmentId != null }.forEach { item ->
                SheetRow(tr(lang, "파일 열기 · ", "Open file · ") + item.title.take(80), Glyph.FILE) {
                    messageMenu = null
                    attachmentViewer = item
                }
            }
            if (message.sender == MessageSender.USER && message.status == MessageStatus.FAILED) {
                SheetRow(tr(lang, "전송 재시도", "Retry sending"), Glyph.SEND) {
                    vm.retryMessage(conversationId, message.id)
                    messageMenu = null
                }
            }
            if (message.text.isNotBlank()) {
                if(message.kind==MessageKind.VOICE)SheetRow(tr(lang,"발화 다시 듣기","Play utterance"),Glyph.SPEAKER){
                    scope.launch{
                        var session:com.dominion.mobile.platform.audio.DeviceSpeech.Session?=null
                        try{
                            session=com.dominion.mobile.platform.audio.DeviceSpeech.open(context,
                                if(state.settings.lang==Lang.KO)"ko" else "en")
                            session?.speak(message.text,java.util.concurrent.atomic.AtomicBoolean(false),false)
                        }catch(_:Exception){context.toast(tr(lang,"발화 음성을 재생하지 못했습니다.","Playback failed"))}
                        finally{session?.close()}
                    }
                    messageMenu=null
                }
                SheetRow(tr(lang, "복사", "Copy"), Glyph.LINK) {
                    clipboard.setText(AnnotatedString(message.text))
                    context.toast(tr(lang, "복사했어요", "Copied"))
                    messageMenu = null
                }
                SheetRow(tr(lang, "메신저·앱으로 공유", "Share to messenger"), Glyph.SEND) {
                    runCatching {
                        context.startActivity(android.content.Intent.createChooser(
                            android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(android.content.Intent.EXTRA_TEXT, message.text)
                            }, tr(lang, "메신저·앱 선택", "Choose a messenger")))
                    }.onFailure {
                        context.toast(tr(lang, "공유할 앱을 열 수 없습니다.", "No share app available"))
                    }
                    messageMenu = null
                }
            }
            if (com.dominion.mobile.data.ArchiveIndex.fromMessage(message).isNotEmpty()) {
                SheetRow(tr(lang, "보관함에 저장", "Save to archive"), Glyph.FILE) {
                    vm.archiveMessage(message)
                    messageMenu = null
                }
            }
            SheetRow(tr(lang, "기억에 저장", "Save to memories"), Glyph.MEMORY) {
                vm.addMemory(character.id, message.text.ifBlank { message.card?.title.orEmpty() })
                 messageMenu = null
            }
            SheetRow(tr(lang, "이 메시지에서 할 일 만들기", "Create a task"), Glyph.TASK) {
                vm.addTask(
                    title = message.text.take(40).ifBlank { "새 할 일" },
                    characterId = character.id,
                    due = tr(lang, "오늘", "Today"),
                    steps = listOf(tr(lang, "내용 확인", "Review"), tr(lang, "완료하기", "Finish"))
                )
                context.toast(tr(lang, "할 일을 만들었어요", "Task created"))
                messageMenu = null
            }
        }
    }

    if (showReport) com.dominion.mobile.ui.components.SupportReportDialog(
        target = "room", onDismiss = { showReport = false })
    if (confirmRewind) {
        PrimaryDialog(
            title = tr(lang, "대화를 되감을까요?", "Rewind this chat?"),
            body = tr(lang, "새 세션의 입력창에 마지막 요청을 복원합니다. 이전 맥락은 이어지지 않으며 자동 실행하지 않습니다.", "Restore the last request in a fresh session. Previous context is not restored; nothing runs automatically."),
            confirmLabel = tr(lang, "되감기", "Rewind"),
            onConfirm = {
                confirmRewind = false
                vm.rewindConversation(conversationId)
            },
            dismissLabel = tr(lang, "취소", "Cancel"),
            onDismiss = { confirmRewind = false }
        )
    }
    if (confirmClear) {
        PrimaryDialog(
            title = tr(lang, "대화를 비울까요?", "Clear this chat?"),
            body = tr(lang, "진행 중인 실행을 중단하고 새 대화 세션을 시작합니다.", "Stop active work and start a new session."),
            confirmLabel = tr(lang, "비우기", "Clear"),
            onConfirm = { confirmClear = false; vm.clearConversation(conversationId) },
            dismissLabel = tr(lang, "취소", "Cancel"),
            onDismiss = { confirmClear = false },
            destructive = true
        )
    }
}
