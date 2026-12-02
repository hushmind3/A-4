package com.dominion.mobile.ui.screens.profile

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.verticalScroll
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dominion.mobile.data.model.AppState
import com.dominion.mobile.data.model.Connection
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.components.CheckCircle
import com.dominion.mobile.ui.components.Glyph
import com.dominion.mobile.ui.components.GlyphIcon
import com.dominion.mobile.ui.components.Hairline
import com.dominion.mobile.ui.components.FilterChipItem
import com.dominion.mobile.ui.components.ScreenTopBar
import com.dominion.mobile.ui.components.PrimaryButton
import com.dominion.mobile.ui.components.SectionLabel
import com.dominion.mobile.ui.components.SettingsRow
import com.dominion.mobile.ui.components.toast
import com.dominion.mobile.ui.theme.LocalDominionPalette
import com.dominion.mobile.ui.tr

@Composable
fun ConnectionsScreen(
    state: AppState,
    vm: AppViewModel,
    onBack: () -> Unit,
    onOpenConnection: (String) -> Unit
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    var filter by remember { mutableIntStateOf(0) }
    var refreshFailed by remember(vm){mutableStateOf(false)}
    androidx.compose.runtime.LaunchedEffect(vm){
        try{vm.refreshServiceConnections();refreshFailed=false}
        catch(cancelled:kotlinx.coroutines.CancellationException){throw cancelled}
        catch(_:Exception){refreshFailed=true}
    }
    var query by remember { mutableStateOf("") }
    val categories = listOf(tr(lang, "전체", "All"), tr(lang, "연결됨", "Connected"), tr(lang, "기본 도구", "Built-in"))
    val filtered = when (filter) {
        1 -> state.connections.filter { it.connected && !it.builtIn }
        2 -> state.connections.filter { it.builtIn }
        else -> state.connections.filterNot { it.builtIn }
    }.filter { query.isBlank() || it.name.contains(query, true) }

    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().background(p.screen)) {
        ScreenTopBar(
            title = tr(lang, "연결", "Connections"),
            subtitle = tr(lang, "비서와 함께 사용할 서비스", "Services for your assistant"),
            onBack = onBack
        )
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 34.dp)) {
            item {
                Box(
                    Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(p.blue.copy(alpha = 0.08f))
                        .padding(15.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        GlyphIcon(Glyph.PLUG, p.blue, size = 20.dp)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(tr(lang, "도구 목록과 연결 상태", "Tool catalog and connection status"), style = MaterialTheme.typography.titleSmall, color = p.textPrimary)
                            Text(
                                tr(lang, "지원되는 서비스와 권한을 확인하세요.", "Review available services and permissions."),
                                style = MaterialTheme.typography.bodySmall,
                                color = p.textTertiary
                            )
                        }
                    }
                }
            }
            item {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                    com.dominion.mobile.ui.components.SearchField(
                        value = query,
                        onValueChange = { query = it },
                        placeholder = tr(lang, "도구 검색", "Search tools")
                    )
                }
            }
            item {
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories.size) { index ->
                        FilterChipItem(categories[index], filter == index, onClick = { filter = index })
                    }
                }
            }
            item { SectionLabel(tr(lang, "도구", "Tools"), Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) }
            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxWidth().height(((filtered.size + 2) / 3 * 106).dp.coerceAtLeast(106.dp)),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    userScrollEnabled = false
                ) {
                    items(filtered, key = { it.id }) { connection ->
                        ConnectionTile(connection, onClick = { onOpenConnection(connection.id) })
                    }
                }
            }
            item {
                Box(
                    Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(p.card)
                        .border(0.5.dp, p.hairline, RoundedCornerShape(20.dp))
                ) {
                    Column {
                        Text(
                            tr(lang, "기본 도구 목록", "Built-in tool catalog"),
                            style = MaterialTheme.typography.labelMedium,
                            color = p.textTertiary,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                        )
                        state.connections.filter { it.builtIn }.forEach { tool ->
                            SettingsRow(
                                title = tool.name,
                                subtitle = tool.scopes.joinToString(" · "),
                                leading = { GlyphIcon(iconForConnection(tool.provider), Color(tool.color), size = 18.dp) },
                                trailing = {
                                    Box(Modifier.size(7.dp).clip(CircleShape).background(if (tool.connected) p.success else p.textTertiary))
                                },
                                onClick = { onOpenConnection(tool.id) }
                            )
                            if (tool != state.connections.filter { it.builtIn }.last()) Hairline()
                        }
                    }
                }
            }
            item {
                Text(
                    tr(
                        lang,
                        if(refreshFailed)"연결 상태를 갱신하지 못했어요. 이 목록은 준비 중인 서비스도 포함해요." else "이 목록은 준비 중인 서비스도 포함해요.",
                        if(refreshFailed)"Could not refresh connections. This catalog also includes planned services." else "This catalog includes planned services."
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = p.textTertiary,
                    modifier = Modifier.padding(horizontal = 22.dp)
                )
            }
        }
    }
}

@Composable
private fun ConnectionTile(connection: Connection, onClick: () -> Unit) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    Column(
        Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(p.card)
            .border(0.5.dp, p.hairline, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Color(connection.color).copy(alpha = 0.13f)),
            contentAlignment = Alignment.Center
        ) {
            GlyphIcon(iconForConnection(connection.provider), Color(connection.color), size = 18.dp)
        }
        Spacer(Modifier.height(6.dp))
        Text(
            connection.name,
            style = MaterialTheme.typography.labelSmall,
            color = p.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            if (connection.connected) tr(lang, "연결됨", "Connected") else connection.category,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = if (connection.connected) p.blue else p.textTertiary
        )
    }
}

@Composable
fun ConnectionDetailScreen(
    state: AppState,
    vm: AppViewModel,
    connectionId: String,
    onBack: () -> Unit
) {
    val p = LocalDominionPalette.current
    val lang = LocalLang.current
    val context = LocalContext.current
    val connection = state.connections.firstOrNull { it.id == connectionId }
    if (connection == null) {
        androidx.compose.runtime.LaunchedEffect(Unit) { onBack() }
        return
    }
    val accent = Color(connection.color)

    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().background(p.screen)) {
        ScreenTopBar(title = connection.name, onBack = onBack)
        Column(Modifier.weight(1f).verticalScroll(androidx.compose.foundation.rememberScrollState())) {
            Column(
                Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    Modifier.size(76.dp).clip(RoundedCornerShape(22.dp)).background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    GlyphIcon(iconForConnection(connection.provider), accent, size = 36.dp)
                }
                Spacer(Modifier.height(12.dp))
                Text(connection.name, style = MaterialTheme.typography.headlineSmall, color = p.textPrimary)
                Text(
                    connection.category + " · " + if (connection.builtIn) tr(lang, "기본 도구", "Built-in") else "OAuth",
                    style = MaterialTheme.typography.bodySmall,
                    color = p.textTertiary
                )
                Spacer(Modifier.height(8.dp))
                Box(
                    Modifier
                        .clip(CircleShape)
                        .background(if (connection.connected) p.blue.copy(alpha = 0.12f) else p.raised)
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text(
                        if (connection.connected) tr(lang, "연결됨", "Connected") else tr(lang, "연결 안 됨", "Not connected"),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (connection.connected) p.blue else p.textTertiary
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            if(connection.provider in com.dominion.mobile.data.remote.ServiceAuthorizationRequest.GOOGLE_SERVICES){
                GoogleServiceConnectionControls(connection.provider,vm)
            }else if(connection.provider=="browser"){
                val cloud=(context.applicationContext as com.dominion.mobile.DominionApplication).container.cloudAccount
                var sessions by remember(connection.id){mutableStateOf<List<com.dominion.mobile.data.remote.CloudBrowserSession>?>(null)}
                var error by remember(connection.id){mutableStateOf(false)}
                var refresh by remember(connection.id){mutableIntStateOf(0)}
                androidx.compose.runtime.LaunchedEffect(connection.id,refresh){
                    error=false;sessions=null
                    try{sessions=cloud.browserSessions()}
                    catch(e:kotlinx.coroutines.CancellationException){throw e}
                    catch(_:Exception){error=true}
                }
                Column(Modifier.padding(16.dp)){
                    Text("저장된 웹 세션",style=MaterialTheme.typography.titleSmall)
                    Text("저장 기록은 로그인 유효성을 보장하지 않습니다.",style=MaterialTheme.typography.bodySmall)
                    if(error)Text("세션 조회 실패 · 계정 연결 또는 서버 상태 확인")
                    else if(sessions==null)Text("조회 중")
                    else if(sessions.orEmpty().isEmpty())Text("저장된 세션 없음")
                    sessions.orEmpty().forEach{row->Text(row.host+" · "+java.time.Instant.ofEpochSecond(row.updatedAt).toString())}
                    androidx.compose.material3.OutlinedButton(onClick={refresh++}){Text("새로고침")}
                }
            }else if(!connection.builtIn)Text(tr(lang,"이 서비스의 직접 계정 연결은 아직 지원되지 않습니다.","Direct account connection is not yet supported."),
                modifier=Modifier.padding(16.dp),style=MaterialTheme.typography.bodySmall)
            Column(Modifier.padding(16.dp)) {
                if (connection.builtIn) {
                    Text(
                        tr(lang, "요청에 맞는 기능을 비서가 선택합니다.", "The assistant chooses available actions."),
                        style = MaterialTheme.typography.bodySmall,
                        color = p.textTertiary
                    )
                } else {
                    PrimaryButton(
                        text = tr(lang, "연결 화면 닫기", "Close connection details"),
                        onClick = onBack
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        tr(lang, "연결 상태는 내 계정에만 적용돼요.", "The connection applies only to your account."),
                        style = MaterialTheme.typography.labelSmall,
                        color = p.textTertiary,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

private fun iconForConnection(provider: String): Glyph = when (provider) {
    "google_calendar", "google_drive", "gmail", "microsoft" -> Glyph.CALENDAR
    "notion", "documents" -> Glyph.FILE
    "slack", "x" -> Glyph.SEND
    "github" -> Glyph.PLUG
    "apple_music" -> Glyph.SPEAKER
    "mercury" -> Glyph.CREDIT
    "location", "maps", "weather" -> Glyph.GLOBE
    "phone_call" -> Glyph.PHONE
    "browser" -> Glyph.LINK
    else -> Glyph.PLUG
}
