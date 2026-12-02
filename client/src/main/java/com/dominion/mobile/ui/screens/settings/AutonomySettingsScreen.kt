package com.dominion.mobile.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.dominion.mobile.data.model.AppState
import com.dominion.mobile.data.model.AutonomyLevel
import com.dominion.mobile.data.model.Lang
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.MobileUiActionHost
import com.dominion.mobile.ui.NativeUiNavigation
import com.dominion.mobile.ui.components.NativeUiRoute
import com.dominion.mobile.ui.components.ScreenTopBar
import com.dominion.mobile.ui.theme.LocalDominionPalette
import com.dominion.mobile.ui.tr
import com.google.gson.JsonPrimitive

/** Native chrome only; presentation, loading and events use the common runtime. */
@Composable
fun AutonomySettingsScreen(state:AppState,vm:AppViewModel,onBack:()->Unit,navigation:NativeUiNavigation){
    val context=LocalContext.current
    val palette=LocalDominionPalette.current
    val language=LocalLang.current
    val host=remember(vm,navigation){MobileUiActionHost(context,vm,navigation)}
    var title by remember(language){mutableStateOf(tr(language,"권한 설정","Autonomy and permissions"))}
    val values=mapOf("autonomy" to JsonPrimitive(AutonomyLevel.from(state.settings.autonomyLevel).ordinal),
        "language" to JsonPrimitive(if(state.settings.lang==Lang.KO)"ko"else"en"))
    Column(Modifier.fillMaxSize().background(palette.screen).statusBarsPadding().navigationBarsPadding()){
        ScreenTopBar(title=title,onBack=onBack)
        NativeUiRoute("settings/autonomy",vm,host,values,Modifier.weight(1f),onTitleChanged={title=it})
    }
}
