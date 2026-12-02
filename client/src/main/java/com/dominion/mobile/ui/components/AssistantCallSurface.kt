package com.dominion.mobile.ui.components

import android.app.Activity
import android.view.WindowInsets
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.dominion.mobile.data.model.Character
import com.dominion.mobile.ui.theme.CallColors

/** Native call chrome shared by both media adapters. Layout follows the supplied
 * call reference; it owns no recorder, LLM, conversation or media lifetime. */
@Composable
fun AssistantCallSurface(character:Character?,status:String,elapsed:String?,speaker:Boolean,muted:Boolean,
    controlsEnabled:Boolean,speechLevel:Float=0f,onMenu:()->Unit,onMinimize:()->Unit,
    onSpeaker:()->Unit,onMute:()->Unit,onEnd:()->Unit) {
    val colors=CallColors
    val accent=character?.let { Color(it.color) } ?: colors.control
    val context=LocalContext.current
    val systemBottom=(context as? Activity)?.window?.decorView?.rootWindowInsets
        ?.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars())?.bottom ?: 0
    val bottomInset=with(LocalDensity.current){systemBottom.toDp()}
    val gradient=Brush.verticalGradient(listOf(androidx.compose.ui.graphics.lerp(colors.background,accent,0.30f),colors.background))
    Column(Modifier.fillMaxSize().background(gradient).statusBarsPadding().padding(bottom=bottomInset)
        .padding(horizontal=20.dp,vertical=16.dp),horizontalAlignment=Alignment.CenterHorizontally){
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.Top){
            FilledIconButton(onClick=onMenu,modifier=Modifier.padding(top=8.dp).size(48.dp)
                .semantics{contentDescription="통화 메뉴"},colors=IconButtonDefaults.filledIconButtonColors(
                    containerColor=colors.control,contentColor=colors.foreground)){
                Text("☰",style=MaterialTheme.typography.headlineSmall)
            }
            Column(horizontalAlignment=Alignment.CenterHorizontally){
                Box(Modifier.clip(CircleShape).background(colors.selected).padding(5.dp)){
                    if(character!=null)AssistantAvatar(accent,character.shape,size=64.dp,
                        photo=character.avatarPhoto,speechLevel=speechLevel)
                    else GlyphIcon(Glyph.PERSON,colors.onSelected,Modifier.size(64.dp))
                }
                Spacer(Modifier.height(6.dp))
                Text(character?.name ?: "AI 비서",color=colors.foreground,style=MaterialTheme.typography.titleLarge)
            }
            FilledIconButton(onClick=onMinimize,modifier=Modifier.padding(top=8.dp).size(48.dp)
                .semantics{contentDescription="통화 화면 축소"},colors=IconButtonDefaults.filledIconButtonColors(
                    containerColor=colors.control,contentColor=colors.foreground)){
                Text("↙",style=MaterialTheme.typography.headlineSmall)
            }
        }
        Spacer(Modifier.height(40.dp))
        Text(status,color=colors.foreground.copy(alpha=0.82f),style=MaterialTheme.typography.headlineSmall)
        elapsed?.let { Text(it,color=colors.foreground.copy(alpha=0.65f),style=MaterialTheme.typography.labelMedium) }
        Spacer(Modifier.weight(1f))
        AssistantCallControls(speaker,muted,controlsEnabled,onSpeaker,onMute,onEnd)
        Spacer(Modifier.height(28.dp))
    }
}

@Composable
fun AssistantCallControls(speaker:Boolean,muted:Boolean,enabled:Boolean,onSpeaker:()->Unit,
    onMute:()->Unit,onEnd:()->Unit,compact:Boolean=false){
    val colors=CallColors
    @Composable fun control(glyph:Glyph,label:String,selected:Boolean,action:()->Unit,end:Boolean=false){
        val fill=if(end)colors.end else if(selected)colors.selected else colors.control
        val tint=if(selected&&!end)colors.onSelected else colors.foreground
        Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(7.dp)){
            FilledIconButton(onClick=action,enabled=end||enabled,modifier=Modifier.size(if(compact)54.dp else 80.dp)
                .semantics { contentDescription=when(glyph){
                    Glyph.SPEAKER,Glyph.SPEAKER_OFF->if(speaker)"스피커폰 끄기" else "스피커폰 켜기"
                    Glyph.MIC,Glyph.MIC_OFF->if(muted)"내 마이크 켜기" else "내 마이크 끄기"
                    else->"통화 종료"
                } },colors=IconButtonDefaults.filledIconButtonColors(containerColor=fill,contentColor=tint)){
                GlyphIcon(glyph,tint,size=if(compact)24.dp else 30.dp,
                    modifier=if(end)Modifier.rotate(135f) else Modifier)
            }
            Text(label,color=colors.foreground,style=MaterialTheme.typography.labelMedium)
        }
    }
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceEvenly){
        control(if(speaker)Glyph.SPEAKER else Glyph.SPEAKER_OFF,"스피커",speaker,onSpeaker)
        control(Glyph.PHONE,"종료",false,onEnd,end=true)
        control(if(muted)Glyph.MIC_OFF else Glyph.MIC,if(muted)"마이크 켜기" else "음소거",muted,onMute)
    }
}
