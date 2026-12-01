package com.dominion.mobile.ui.screens.onboarding

import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dominion.mobile.data.model.AppState
import com.dominion.mobile.data.model.CharacterShape
import com.dominion.mobile.data.model.Lang
import com.dominion.mobile.data.model.VoiceTone
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.components.CheckCircle
import com.dominion.mobile.ui.components.Glyph
import com.dominion.mobile.ui.components.GlyphIcon
import com.dominion.mobile.ui.components.AssistantAvatar
import com.dominion.mobile.ui.components.LanguageToggle
import com.dominion.mobile.ui.components.AppTextField
import com.dominion.mobile.ui.components.PrimaryButton
import com.dominion.mobile.ui.components.SecondaryButton
import com.dominion.mobile.ui.components.toast
import com.dominion.mobile.ui.theme.LocalDominionPalette
import com.dominion.mobile.ui.tr
import kotlinx.coroutines.delay

private const val LAST_STEP = 10

@Composable
fun OnboardingScreen(
    state: AppState,
    vm: AppViewModel,
    onDone: () -> Unit,
    onImportContact: () -> Unit
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    val context = LocalContext.current

    var savedStep by rememberSaveable { mutableIntStateOf(3) }
    val step=savedStep.coerceIn(3,LAST_STEP)
    var name by rememberSaveable { mutableStateOf(state.account.name.takeUnless { it == "DOMINION" }.orEmpty()) }
    var birthday by rememberSaveable { mutableStateOf(state.account.birthday) }
    var characterName by rememberSaveable { mutableStateOf(state.myCharacter()?.name ?: "몽글") }
    var color by rememberSaveable { mutableStateOf(state.myCharacter()?.color ?: 0xFF4797EF) }
    var shape by rememberSaveable { mutableStateOf((state.myCharacter()?.shape ?: CharacterShape.BLOB).name) }
    var voice by rememberSaveable { mutableStateOf((state.myCharacter()?.voice ?: VoiceTone.SOFT).name) }
    var terms by rememberSaveable { mutableStateOf(false) }
    var privacy by rememberSaveable { mutableStateOf(false) }
    var age by rememberSaveable { mutableStateOf(false) }
    var training by rememberSaveable { mutableStateOf(false) }
    var marketing by rememberSaveable { mutableStateOf(false) }

    val canContinue = when (step) {
        3 -> name.isNotBlank()
        4 -> birthday.isBlank() || birthday.replace(".", "").length >= 6
        5 -> terms && privacy && age
        7 -> characterName.isNotBlank()
        else -> true
    }

    fun finish() {
        vm.updateAccountProfile(name, birthday) {
            state.myCharacter()?.let { character ->
                vm.updateCharacter(character.id, name = characterName.ifBlank { character.name },
                    color = color, shape = runCatching { CharacterShape.valueOf(shape) }.getOrDefault(CharacterShape.BLOB),
                    voice = runCatching { VoiceTone.valueOf(voice) }.getOrDefault(VoiceTone.SOFT))
            }
            vm.setLanguage(lang)
            onDone()
        }
    }

    Box(Modifier.fillMaxSize().background(p.screen)) {
        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .imePadding()
                .navigationBarsPadding()
        ) {
            Row(
                Modifier.fillMaxWidth().height(52.dp).padding(horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { if (step > 3) savedStep = step - 1 else onDone() }) {
                    Icon(Icons.Filled.ArrowBack, "Back", tint = p.textPrimary, modifier = Modifier.size(21.dp))
                }
                Spacer(Modifier.weight(1f))
                LanguageToggle(current = lang, onChange = vm::setLanguage)
                Spacer(Modifier.width(6.dp))
            }

            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                repeat(LAST_STEP) { index ->
                    Box(
                        Modifier
                            .weight(1f)
                            .height(3.dp)
                            .clip(CircleShape)
                            .background(if (index < step) p.actionPrimary else p.control)
                    )
                }
            }

            AnimatedContent(
                targetState = step,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "onboarding",
                modifier = Modifier.weight(1f)
            ) { target ->
                Column(
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 22.dp, vertical = 18.dp)
                ) {
                    when (target) {
                        3 -> NameStep(name = name, onName = { name = it })
                        4 -> BirthdayStep(birthday = birthday, onBirthday = { birthday = it })
                        5 -> ConsentStep(
                            terms = terms, privacy = privacy, age = age, training = training, marketing = marketing,
                            onTerms = { terms = it }, onPrivacy = { privacy = it }, onAge = { age = it },
                            onTraining = { context.toast(tr(lang, "모델 학습 동의는 서버에서 관리합니다.", "Training consent is managed by the server.")) }, onMarketing = { context.toast(tr(lang, "마케팅 동의는 서버에서 관리합니다.", "Marketing consent is managed by the server.")) }
                        )
                        6 -> GuideStep()
                        7 -> CharacterNameStep(name = characterName, onName = { characterName = it })
                        8 -> VoiceStep(voice = voice, onVoice = { voice = it })
                        9 -> CustomizeStep(
                            characterName = characterName,
                            color = color,
                            shape = shape,
                            onColor = { color = it },
                            onShape = { shape = it }
                        )
                        else -> ContactsStep(
                            characterName = characterName,
                            localContactCount = state.friends.count { it.localContact && (it.phone != null || it.email != null) },
                            onImportContact = onImportContact
                        )
                    }
                    Spacer(Modifier.height(28.dp))
                }
            }

            Column(Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                PrimaryButton(
                    text = when (step) {
                        5 -> tr(lang, "동의하고 계속", "Agree and continue")
                        6 -> tr(lang, "알겠어요", "Got it")
                        10 -> tr(lang, "시작하기", "Get started")
                        else -> tr(lang, "계속", "Continue")
                    },
                    enabled = canContinue,
                    onClick = {
                        when (step) {
                            5 -> savedStep = 6
                            6 -> savedStep = 7
                            7 -> savedStep = 8
                            8 -> savedStep = 9
                            9 -> savedStep = 10
                            LAST_STEP -> finish()
                            else -> savedStep = step + 1
                        }
                    }
                )
                if (step == LAST_STEP) {
                    Spacer(Modifier.height(8.dp))
                    SecondaryButton(
                        text = tr(lang, "주소록 없이 시작", "Start without contacts"),
                        onClick = { finish() }
                    )
                }
                Spacer(Modifier.height(6.dp))
            }
        }
    }
}

@Composable
private fun StepHeader(title: String, subtitle: String? = null) {
    val p = LocalDominionPalette.current
    Text(title, style = MaterialTheme.typography.headlineMedium, color = p.textPrimary)
    if (subtitle != null) {
        Spacer(Modifier.height(8.dp))
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = p.textTertiary)
    }
    Spacer(Modifier.height(22.dp))
}

@Composable
private fun NameStep(name: String, onName: (String) -> Unit) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "어떻게 불러드릴까요?", "What should we call you?"),
        tr(lang, "대화와 알림에 사용할 이름이에요.", "This name appears in chats and notifications.")
    )
    AppTextField(
        value = name,
        onValueChange = { onName(it.take(20)) },
        placeholder = tr(lang, "이름", "Name")
    )
    Spacer(Modifier.height(14.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("민지", "지우", "서연", "도윤").forEach { suggestion ->
            Box(
                Modifier
                    .clip(RoundedCornerShape(15.dp))
                    .background(p.raised)
                    .clickable { onName(suggestion) }
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            ) {
                Text(suggestion, style = MaterialTheme.typography.labelMedium, color = p.textSecondary)
            }
        }
    }
}

@Composable
private fun BirthdayStep(birthday: String, onBirthday: (String) -> Unit) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "생일을 알려주세요", "When is your birthday?"),
        tr(lang, "생일을 기억해두고 특별한 날을 챙겨드려요.", "Your Dominion remembers and celebrates with you.")
    )
    AppTextField(
        value = birthday,
        onValueChange = { onBirthday(it.filter { c -> c.isDigit() || c == '.' }.take(10)) },
        placeholder = "1998.04.12",
        keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
    )
    Spacer(Modifier.height(12.dp))
    Text(
        tr(lang, "나중에 프로필에서 바꿀 수 있어요.", "You can change this later in your profile."),
        style = MaterialTheme.typography.labelSmall,
        color = p.textTertiary
    )
}

@Composable
private fun ConsentStep(
    terms: Boolean, privacy: Boolean, age: Boolean, training: Boolean, marketing: Boolean,
    onTerms: (Boolean) -> Unit, onPrivacy: (Boolean) -> Unit, onAge: (Boolean) -> Unit,
    onTraining: (Boolean) -> Unit, onMarketing: (Boolean) -> Unit
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "시작하기 전에 확인해 주세요", "Before we begin"),
        tr(lang, "꼭 필요한 내용만 확인해요.", "Only the essentials.")
    )
    ConsentRow(tr(lang, "이용약관에 동의합니다 (필수)", "I agree to the Terms (required)"), terms, onTerms)
    Hairline()
    ConsentRow(tr(lang, "개인정보 처리방침에 동의합니다 (필수)", "I agree to the Privacy Policy (required)"), privacy, onPrivacy)
    Hairline()
    ConsentRow(tr(lang, "만 14세 이상입니다 (필수)", "I am 14 or older (required)"), age, onAge)
    Hairline()
    ConsentRow(tr(lang, "서비스 개선을 위한 모델 학습에 동의합니다 (선택)", "Model training for improvements (optional)"), training, onTraining)
    Hairline()
    ConsentRow(tr(lang, "마케팅 알림을 받습니다 (선택)", "Marketing notifications (optional)"), marketing, onMarketing)
    Spacer(Modifier.height(18.dp))
    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(p.cardSoft).padding(14.dp)) {
        Text(
            tr(lang, "선택 항목은 동의하지 않아도 서비스를 이용할 수 있어요.", "You can use Dominion without the optional items."),
            style = MaterialTheme.typography.bodySmall,
            color = p.textTertiary
        )
    }
}

@Composable
private fun ConsentRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    val p = LocalDominionPalette.current
    Row(
        Modifier.fillMaxWidth().clickable { onChange(!checked) }.padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CheckCircle(checked)
        Spacer(Modifier.width(10.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, color = p.textPrimary, modifier = Modifier.weight(1f))
        Text("›", color = p.textTertiary)
    }
}

@Composable
private fun GuideStep() {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "도미니온과 이렇게 지내요", "How Dominion works"),
        tr(lang, "기억하고, 먼저 챙기고, 안전하게 지켜요.", "It remembers, looks ahead, and keeps things safe.")
    )
    GuideCard(
        glyph = Glyph.MEMORY,
        title = tr(lang, "말한 내용을 기억해요", "It remembers what you say"),
        body = tr(lang, "좋아하는 것, 일정, 중요한 날을 기억에 저장해요.", "Preferences, schedules and important dates are saved as memories.")
    )
    GuideCard(
        glyph = Glyph.SPARK,
        title = tr(lang, "먼저 찾아보고 알려줘요", "It looks ahead"),
        body = tr(lang, "일정과 할 일을 정리해 직접 확인할 수 있게 해요.", "It prepares tasks and schedules you can review.")
    )
    GuideCard(
        glyph = Glyph.LOCK,
        title = tr(lang, "금고는 나만 열 수 있어요", "Your vault stays yours"),
        body = tr(lang, "민감한 정보는 암호화된 금고에 따로 보관해요.", "Sensitive details live in an encrypted vault.")
    )
}

@Composable
private fun GuideCard(glyph: Glyph, title: String, body: String) {
    val p = LocalDominionPalette.current
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(p.cardSoft)
            .padding(16.dp)
    ) {
        Box(
            Modifier.size(38.dp).clip(CircleShape).background(p.blue.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) { GlyphIcon(glyph, p.blue, size = 19.dp) }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleSmall, color = p.textPrimary)
            Spacer(Modifier.height(3.dp))
            Text(body, style = MaterialTheme.typography.bodySmall, color = p.textTertiary)
        }
    }
}

@Composable
private fun CharacterNameStep(name: String, onName: (String) -> Unit) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "도미니온의 이름을 지어주세요", "Name your Dominion"),
        tr(lang, "대화할 때 이 이름으로 불러요.", "This is the name you will talk to.")
    )
    AppTextField(
        value = name,
        onValueChange = { onName(it.take(12)) },
        placeholder = tr(lang, "예: 몽글", "e.g. Mochi")
    )
    Spacer(Modifier.height(14.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("몽글", "보리", "소담", "라라").forEach { suggestion ->
            Box(
                Modifier
                    .clip(RoundedCornerShape(15.dp))
                    .background(p.raised)
                    .clickable { onName(suggestion) }
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            ) {
                Text(suggestion, style = MaterialTheme.typography.labelMedium, color = p.textSecondary)
            }
        }
    }
    Spacer(Modifier.height(22.dp))
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        AssistantAvatar(Color(0xFF4797EF), CharacterShape.BLOB, size = 96.dp, breathing = true)
    }
}

@Composable
private fun VoiceStep(voice: String, onVoice: (String) -> Unit) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    var playing by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(playing) {
        if (playing != null) {
            delay(1600)
            playing = null
        }
    }
    StepHeader(
        tr(lang, "목소리를 골라주세요", "Choose a voice"),
        tr(lang, "통화할 때 들을 목소리예요. 언제든 바꿀 수 있어요.", "You can change it anytime.")
    )
    VoiceTone.entries.forEach { tone ->
        val selected = voice == tone.name
        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (selected) p.selected else p.cardSoft)
                .border(1.dp, if (selected) p.textPrimary.copy(alpha = 0.5f) else Color.Transparent, RoundedCornerShape(16.dp))
                .clickable { onVoice(tone.name) }
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(38.dp).clip(CircleShape).background(p.blue.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) { GlyphIcon(Glyph.SPEAKER, p.blue, size = 18.dp) }
            Spacer(Modifier.width(11.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    "${tone.label(lang)} ${tr(lang, "목소리", "voice")}",
                    style = MaterialTheme.typography.titleSmall,
                    color = p.textPrimary
                )
                Text(
                    when (tone) {
                        VoiceTone.SOFT -> tr(lang, "천천히, 다정하게", "Slow and warm")
                        VoiceTone.BRIGHT -> tr(lang, "밝고 또렷하게", "Bright and clear")
                        VoiceTone.CALM -> tr(lang, "낮고 차분하게", "Low and calm")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = p.textTertiary
                )
            }
            Text(
                if (playing == tone.name) tr(lang, "재생 중", "Playing") else tr(lang, "미리 듣기", "Preview"),
                style = MaterialTheme.typography.labelSmall,
                color = p.blue,
                modifier = Modifier.clickable { playing = tone.name }.padding(6.dp)
            )
        }
    }
}

@Composable
private fun CustomizeStep(
    characterName: String,
    color: Long,
    shape: String,
    onColor: (Long) -> Unit,
    onShape: (String) -> Unit
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "${characterName}의 모습을 골라주세요", "Give $characterName a look"),
        tr(lang, "색과 모양은 나중에 꾸미기에서 바꿀 수 있어요.", "You can change color and shape later.")
    )
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        AssistantAvatar(
            Color(color),
            runCatching { CharacterShape.valueOf(shape) }.getOrDefault(CharacterShape.BLOB),
            size = 120.dp,
            breathing = true
        )
    }
    Spacer(Modifier.height(18.dp))
    Text(tr(lang, "색", "Color"), style = MaterialTheme.typography.labelMedium, color = p.textTertiary)
    Spacer(Modifier.height(8.dp))
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        listOf(
            0xFF4797EF, 0xFFFF8FB1, 0xFF8B7CF6, 0xFF3FB6A8, 0xFFF5A524, 0xFFEE5D5D, 0xFF22252C
        ).forEach { swatch ->
            Box(
                Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Color(swatch))
                    .border(if (color == swatch) 3.dp else 0.dp, if (color == swatch) p.textPrimary else Color.Transparent, CircleShape)
                    .clickable { onColor(swatch) }
            )
        }
    }
    Spacer(Modifier.height(18.dp))
    Text(tr(lang, "모양", "Shape"), style = MaterialTheme.typography.labelMedium, color = p.textTertiary)
    Spacer(Modifier.height(8.dp))
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        CharacterShape.entries.forEach { s ->
            val selected = shape == s.name
            Box(
                Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (selected) p.selected else p.cardSoft)
                    .border(1.dp, if (selected) p.textPrimary.copy(alpha = 0.5f) else Color.Transparent, RoundedCornerShape(16.dp))
                    .clickable { onShape(s.name) }
                    .padding(6.dp)
            ) {
                AssistantAvatar(Color(color), s, size = 44.dp)
            }
        }
    }
}

@Composable
private fun ContactsStep(
    characterName: String,
    localContactCount: Int,
    onImportContact: () -> Unit
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    StepHeader(
        tr(lang, "친구와 도미니온을 나눠보세요", "Share Dominions with friends"),
        tr(lang, "주소록에서 친구를 선택하거나 연락처 QR을 읽어 추가하세요.", "Select friends from contacts or scan a contact QR.")
    )
    Row(
        Modifier.fillMaxWidth().padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AssistantAvatar(Color(0xFF4797EF), CharacterShape.BLOB, size = 76.dp)
        Spacer(Modifier.width(26.dp))
        Text("···", color = p.textTertiary, fontSize = 20.sp)
        Spacer(Modifier.width(26.dp))
        AssistantAvatar(Color(0xFFFF8FB1), CharacterShape.BALLOON, size = 62.dp)
    }
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (localContactCount > 0) p.selected else p.cardSoft)
            .clickable(onClick = onImportContact)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CheckCircle(localContactCount > 0)
        Spacer(Modifier.width(10.dp))
        Text(
            if (localContactCount > 0) tr(lang, "저장된 연락처 ${localContactCount}명 · 더 추가", "${localContactCount} saved contacts · add more")
            else tr(lang, "주소록·QR에서 연락처 추가", "Add from contacts or QR"),
            style = MaterialTheme.typography.bodyMedium,
            color = p.textPrimary
        )
    }
    Spacer(Modifier.height(14.dp))
    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(p.cardSoft).padding(14.dp)) {
        Text(
            tr(lang, "선택한 연락처만 기기에 저장합니다. 계정으로 친구를 검색할 수 있습니다.", "Only selected contacts are saved locally. Find friends using your account."),
            style = MaterialTheme.typography.bodySmall,
            color = p.textTertiary
        )
    }
    Spacer(Modifier.height(20.dp))
    Text(
        tr(lang, "$characterName, 기다리고 있어요.", "$characterName is waiting for you."),
        style = MaterialTheme.typography.titleSmall,
        color = p.textPrimary,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
}

@Composable
private fun Hairline() {
    val p = LocalDominionPalette.current
    Box(Modifier.fillMaxWidth().height(0.5.dp).background(p.hairline))
}

@Composable
internal fun LoginButton(
    label: String,
    badge: String? = null,
    glyph: Glyph? = null,
    background: Color,
    foreground: Color,
    border: Color? = null,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .height(50.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(if(enabled)background else background.copy(alpha=0.42f))
            .then(if (border != null) Modifier.border(1.dp, border, RoundedCornerShape(16.dp)) else Modifier)
            .clickable(enabled=enabled,onClick=onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(24.dp).clip(CircleShape).background(foreground.copy(alpha = 0.10f)),
            contentAlignment = Alignment.Center
        ) {
            if (glyph != null) GlyphIcon(glyph, foreground, size = 14.dp)
            else Text(badge ?: "", color = foreground, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Text(label, color = foreground, style = MaterialTheme.typography.labelLarge)
    }
}

