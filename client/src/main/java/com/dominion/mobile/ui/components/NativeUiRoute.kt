package com.dominion.mobile.ui.components

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import com.dominion.mobile.DominionApplication
import com.dominion.mobile.data.NativeUiHost
import com.dominion.mobile.data.NativeUiSession
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.tr
import com.google.gson.JsonElement
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ensureActive

/** Shared screen host: cached/seed presentation, background validation, edit
 * preservation and screen-scoped cancellation. Native actions stay with host. */
@Composable
fun NativeUiRoute(route:String,vm:AppViewModel,host:NativeUiHost,values:Map<String,JsonElement>,modifier:Modifier=Modifier,
    scrollRoot:Boolean=true,onTitleChanged:(String)->Unit={}){
    val context=LocalContext.current
    val lang=LocalLang.current
    val modules=remember(context){(context.applicationContext as DominionApplication).container.nativeUiModules}
    val scope=rememberCoroutineScope()
    val latest by rememberUpdatedState(values)
    var session by remember(vm,route,host){mutableStateOf<NativeUiSession?>(null)}
    var error by remember(vm,route,host){mutableStateOf(false)}
    var retry by remember(vm,route,host){mutableIntStateOf(0)}
    LaunchedEffect(vm,route,host,retry){
        session?.close();session=null;error=false
        try{
            val screen=vm.loadNativeScreen(route,host.actions,host.systemKinds)
            coroutineContext.ensureActive()
            val initial=modules.runtimeFactory.create(scope,screen,host,latest)
            session=initial
            val refreshed=vm.loadNativeScreen(route,host.actions,host.systemKinds,true)
            coroutineContext.ensureActive()
            if(refreshed.fingerprint!=screen.fingerprint&&initial.state.value.editRevision==0L){
                val replacement=modules.runtimeFactory.create(scope,refreshed,host,latest)
                initial.close();session=replacement
            }
        }catch(cancelled:CancellationException){throw cancelled}
        catch(failure:Exception){
            if(com.dominion.mobile.BuildConfig.DEBUG)android.util.Log.w("A4NativeUi",
                failure.javaClass.simpleName+" at "+failure.stackTrace.filter{it.className.startsWith("com.dominion.mobile")}.take(6).joinToString(" <- "))
            if(session==null)error=true
        }
    }
    LaunchedEffect(session,values){session?.updateRuntime(values)}
    DisposableEffect(vm,route,host){onDispose{session?.close()}}
    val active=session
    val frame=active?.state?.collectAsState()?.value
    val title=if(active!=null&&frame!=null)active.screen.title.evaluate(frame.local,frame.runtime)else null
    val titleChanged by rememberUpdatedState(onTitleChanged)
    LaunchedEffect(title){title?.let{titleChanged(it)}}
    if(active!=null)NativeUiContent(active,modifier,scrollRoot)
    else Column(modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
        Text(if(error)tr(lang,"화면을 불러오지 못했어요.","Could not load this screen.")else tr(lang,"불러오는 중…","Loading…"))
        if(error)PrimaryButton(tr(lang,"다시 불러오기","Reload"),{retry++})
    }
}
