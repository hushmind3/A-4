package com.dominion.mobile.ui.screens.chats

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dominion.mobile.data.harness.MobileActionRecord
import com.dominion.mobile.data.model.Character
import com.dominion.mobile.data.model.Message
import com.dominion.mobile.ui.components.*
import com.dominion.mobile.ui.theme.LocalDominionPalette
import kotlinx.coroutines.delay

/** A compact chat work card backed exclusively by persisted job and tool receipts. */
@Composable
internal fun MobileTaskCard(message:Message,receipts:List<MobileActionRecord>,character:Character,
    finishedAt:Long?,onReview:()->Unit,
    task:com.dominion.mobile.data.model.TaskItem?=null,events:List<Message> = emptyList(),
    onOpenWork:(()->Unit)?=null){
    val p=LocalDominionPalette.current
    val status=task?.engineStatus?.let{if(it=="done")"completed" else it}?:message.jobStatus
    val running=status in setOf("running","queued")
    var expanded by remember(message.id){mutableStateOf(false)}
    var now by remember(message.id){mutableStateOf(System.currentTimeMillis())}
    LaunchedEffect(running,message.id){if(running)while(true){now=System.currentTimeMillis();delay(1000)}}
    val elapsedEnd=if(running)now else if(task!=null)task.workFinishedAt?:task.workObservedAt else finishedAt
    val seconds=elapsedEnd?.let{((it-(task?.createdAt?:message.createdAt))/1000L).coerceAtLeast(0)}
    val elapsed=seconds?.let{"${it/60}:${(it%60).toString().padStart(2,'0')}"}
    val label=when(status){
        "queued"->"작업 준비 중"
        "running"->if(task!=null)"백그라운드 업무 진행 중" else receipts.lastOrNull()?.takeIf{it.status=="reading"}?.let{actionLabel(it.tool)+" 중"}?:
            if(receipts.isNotEmpty())"결과 정리 중" else "작업 처리 중"
        "completed"->"완료"
        "needs_review"->"확인 필요"
        "cancelled"->"중단됨"
        "failed"->"완료하지 못함"
        "paused","interrupted"->"일부 확인 · 작업 중단"
        else->"작업 상태 확인"
    }
    val title=(task?.title?:message.text).trim().replace(Regex("\\s+")," ").take(80).ifBlank{"요청한 업무"}
    val tint=Color(character.color)
    Row(Modifier.fillMaxWidth().padding(start=42.dp,end=26.dp,top=5.dp,bottom=7.dp)){
        Column(Modifier.weight(1f).clip(RoundedCornerShape(18.dp)).background(p.cardSoft)
            .clickable{expanded=true}.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)){
            Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(7.dp)){
                Box(Modifier.size(10.dp).clip(CircleShape).background(tint))
                Text(title,modifier=Modifier.weight(1f),style=MaterialTheme.typography.titleSmall,
                    color=p.textPrimary,maxLines=1,overflow=TextOverflow.Ellipsis)
                Text("›",color=p.textSecondary)
            }
            Text(listOfNotNull(label,elapsed).joinToString(" · "),color=if(running)p.blue else p.textSecondary,
                style=MaterialTheme.typography.labelMedium)
            if(running)LinearProgressIndicator(Modifier.fillMaxWidth().height(2.dp))
            Text(if(task!=null&&running)"그동안 다른 대화를 계속할 수 있어요" else if(status=="needs_review")"눌러서 요청 내용을 확인하세요" else "작업 기록 보기",
                color=p.textTertiary,style=MaterialTheme.typography.labelSmall)
        }
    }
    if(expanded)AppBottomSheet(onDismiss={expanded=false}){
        SheetTitle(title)
        Column(Modifier.fillMaxWidth().heightIn(max=540.dp).verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement=Arrangement.spacedBy(14.dp)){
            Text(listOfNotNull(label,elapsed).joinToString(" · "),color=p.blue,style=MaterialTheme.typography.titleSmall)
            if(running)LinearProgressIndicator(Modifier.fillMaxWidth())
            if(receipts.isEmpty())Text(if(running)"요청을 처리하고 있어요. 아직 확인된 실행 기록은 없습니다."
                else "기록된 실행 결과가 없습니다.",color=p.textSecondary)
            receipts.sortedBy{it.createdAt}.forEach{receipt->
                Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){
                    Box(Modifier.padding(top=5.dp).size(9.dp).clip(CircleShape)
                        .background(if(receipt.status=="completed")tint else p.textTertiary))
                    Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(4.dp)){
                        Text(actionLabel(receipt.tool),style=MaterialTheme.typography.titleSmall)
                        Text(when(receipt.status){
                            "reading","launching"->"진행 중"
                            "completed"->"결과 확인"
                            "pending"->"승인 대기"
                            "failed","uncertain"->"결과 확인 필요"
                            "denied"->"승인하지 않음"
                            else->receipt.status
                        },color=p.textSecondary,style=MaterialTheme.typography.labelSmall)
                        if(!receipt.result.isNullOrBlank())SelectionContainer{
                            Text(receipt.result,style=MaterialTheme.typography.bodySmall,color=p.textPrimary)
                        }
                    }
                }
            }
            if(task!=null){
                Text("서버 업무 기록",style=MaterialTheme.typography.titleSmall,color=p.textPrimary)
                events.filter{it.id.startsWith("work-event:")||it.id.startsWith("work-asset-msg:")}.takeLast(30).forEach{event->
                    SelectionContainer{Text(event.text,style=MaterialTheme.typography.bodySmall,color=p.textPrimary)}
                }
                if(task.workAssetsPending==true)Text("산출물 다운로드를 다시 시도합니다.",color=p.textSecondary)
            }
            OutlinedButton(onClick={expanded=false;if(onOpenWork!=null)onOpenWork()else onReview()},modifier=Modifier.fillMaxWidth()){
                Text(if(task!=null)"업무 상세 · 결과 및 파일" else if(status=="needs_review")"요청 확인 및 승인" else "전체 작업 기록")
            }
        }
    }
}

internal fun actionLabel(tool:String):String=when(tool){
    "public.search","web.search","korea.lookup"->"정보 검색"
    "web.read","browser.read","browser.links"->"웹페이지 확인"
    "browser.task"->"웹사이트 업무"
    "task.delegate"->"업무 요청"
    "document.create"->"문서 작성"
    "image.create"->"이미지 생성"
    "memory.search"->"기억 찾기"
    "memory.save"->"기억 저장"
    "schedule.list"->"일정 확인"
    "schedule.create","calendar.draft"->"일정 작성"
    "clock"->"현재 시각 확인"
    "battery.status"->"배터리 확인"
    "phone.inquire","phone.dial"->"전화 요청"
    "email.draft"->"메일 작성"
    "sms.draft"->"문자 작성"
    "apps.list"->"앱 찾기"
    "apps.open"->"앱 실행"
    "maps.open"->"지도 확인"
    else->"요청 처리"
}
