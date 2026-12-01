package com.dominion.mobile.ui.screens.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.dominion.mobile.data.remote.MobileGoogleSignIn
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import com.dominion.mobile.data.model.CharacterShape
import com.dominion.mobile.ui.components.AssistantAvatar
import com.dominion.mobile.ui.components.LanguageToggle
import com.dominion.mobile.ui.screens.onboarding.LoginButton
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.dominion.mobile.DominionApplication
import com.dominion.mobile.data.remote.CloudAccountSnapshot
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.LocalLang
import com.dominion.mobile.ui.components.ScreenTopBar
import com.dominion.mobile.ui.theme.LocalDominionPalette
import com.dominion.mobile.ui.theme.SocialLoginColors
import com.dominion.mobile.ui.tr
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** Consumer account and inference status only. */
@Composable
fun CloudAccountScreen(vm:AppViewModel,onBack:()->Unit,autoGoogle:Boolean=false,entrySignIn:Boolean=false,
    onSignedIn:()->Unit={}) {
    val context=LocalContext.current
    val repo=remember(context.applicationContext){
        (context.applicationContext as DominionApplication).container.cloudAccount
    }
    val lang=LocalLang.current
    val p=LocalDominionPalette.current
    val lifecycle=LocalLifecycleOwner.current
    val scope=rememberCoroutineScope()
    val appState by vm.state.collectAsState()
    var snapshot by remember{mutableStateOf<CloudAccountSnapshot?>(null)}
    var busy by remember{mutableStateOf(false)}
    var error by remember{mutableStateOf(false)}
    var nativeAttempted by rememberSaveable{mutableStateOf(false)}
    var loginMessage by rememberSaveable{mutableStateOf("")}
    var browserPending by rememberSaveable{mutableStateOf(false)}
    var providersLoaded by remember{mutableStateOf(false)}
    var socialProviders by remember{mutableStateOf<Set<String>>(emptySet())}
    fun open(url:String){
        runCatching{context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(url)))}
            .onFailure{error=true;browserPending=false}
    }
    suspend fun showAccount(next:CloudAccountSnapshot){
        val container=(context.applicationContext as DominionApplication).container
        // Creating the account repository opens Room; never perform that work
        // on the UI thread after a successful OAuth response.
        val changed=kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO){
            container.switchCloudAccount(next.accountId)
        }
        snapshot=next
        if(next.status=="approved")
            com.dominion.mobile.platform.background.FirebasePush.ensureEventually(context,repo)
        if(changed){
            // Clear the previous account's ViewModel and Compose tree on a scope change.
            var candidate:android.content.Context=context
            while(candidate is android.content.ContextWrapper){
                if(candidate is com.dominion.mobile.MainActivity){candidate.recreateForCloudAccount();break}
                candidate=candidate.baseContext
            }
        }
        if(!changed&&next.status=="approved"&&next.accountId==repo.savedAccountId())onSignedIn()
    }
    suspend fun refresh(){
        if(busy)return
        busy=true
        try{
            val next=kotlinx.coroutines.withTimeoutOrNull(12_000L){
                if(entrySignIn)repo.refreshIdentity()else repo.refresh()
            }?:throw IllegalStateException("Account status timeout")
            showAccount(next)
            if(next.status!="pending")browserPending=false
            error=false
        }
        catch(e:CancellationException){throw e}
        catch(_:Exception){error=true}
        finally{busy=false}
    }
    fun action(block:suspend()->CloudAccountSnapshot,approve:Boolean=false){
        if(busy)return
        busy=true
        scope.launch{
            try{
                val result=block();showAccount(result);error=false
                if(approve)result.approvalUrl?.let{browserPending=true;open(it)}
            }catch(e:CancellationException){throw e}
            catch(_:Exception){error=true}
            finally{busy=false}
        }
    }
    fun browserLogin(provider:String){
        if(busy)return
        loginMessage=""
        busy=true;error=false
        scope.launch{
            try{
                if(provider!="google"){
                    val available=kotlinx.coroutines.withTimeoutOrNull(8_000L){repo.loginProviders()}
                        ?:throw java.io.IOException("Sign-in configuration timed out")
                    socialProviders=available;providersLoaded=true
                    if(provider !in available){
                        loginMessage=tr(lang,"이 로그인은 아직 서비스에 연결되지 않았습니다. 다른 방법을 선택해 주세요.",
                            "This sign-in method is not available yet. Please choose another method.")
                        return@launch
                    }
                }
                val pending=kotlinx.coroutines.withTimeoutOrNull(20_000L){repo.beginLogin()}
                    ?:throw IllegalStateException("Login connection timed out")
                showAccount(pending)
                if(pending.status=="pending"){
                    browserPending=true
                    open(repo.browserLoginUrl(pending,provider))
                }
            }catch(e:CancellationException){throw e}
            catch(e:Exception){
                android.util.Log.w("DominionLogin","Browser login start failed: "+e.javaClass.simpleName)
                error=true
            }finally{busy=false}
        }
    }
    fun google(){
        if(busy)return
        busy=true
        loginMessage=""
        browserPending=false
        scope.launch{
            try{
                val signed=MobileGoogleSignIn.login(context,repo)
                showAccount(signed);error=false
            }
            catch(e:CancellationException){throw e}
            catch(e:GetCredentialCancellationException){
                error=false
                loginMessage=tr(lang,"Google 계정 선택을 완료하지 못했습니다. 다시 시도할 수 있습니다.","Google account selection did not complete. You can try again.")
                android.util.Log.w("DominionLogin","Native credential cancelled or unavailable: "+e.javaClass.simpleName)
            }
            catch(e:Exception){
                error=false
                loginMessage=when{
                    e.message=="Mobile authentication server update required" -> tr(lang,"모바일 인증 서버 업데이트가 필요합니다.","The mobile sign-in server needs an update.")
                    e is retrofit2.HttpException && e.code() in setOf(404,503) -> tr(lang,"인증 서버에 연결하지 못했습니다.","The sign-in service is unavailable.")
                    e is androidx.credentials.exceptions.GetCredentialException -> tr(lang,"기기의 Google 인증을 완료하지 못했습니다. 다른 로그인 방법을 선택할 수 있습니다.","Google device authentication failed. You can use the other sign-in method.")
                    else -> tr(lang,"Google 인증에 실패했습니다. 다시 시도하세요.","Google authentication failed. Please try again.")
                }
                android.util.Log.w("DominionLogin","Native sign-in failed: "+e.javaClass.simpleName+
                    ((e as? retrofit2.HttpException)?.let{" HTTP "+it.code()}?:""))
            }
            finally{busy=false}
            // Google may already have approved the challenge before a lost
            // response. Reconcile only if it did not return a verified session.
            if(snapshot?.status!="approved")refresh()
        }
    }
    LaunchedEffect(autoGoogle,snapshot?.status,busy){
        if(autoGoogle&&!nativeAttempted&&!busy&&snapshot!=null&&snapshot?.status!="approved"){
            nativeAttempted=true
            google()
        }
    }
    LaunchedEffect(repo){
        socialProviders=try{kotlinx.coroutines.withTimeoutOrNull(8_000L){repo.loginProviders()}.orEmpty()}
        catch(e:CancellationException){throw e}catch(_:Exception){emptySet()}
        providersLoaded=true
    }
    LaunchedEffect(lifecycle,repo){
        lifecycle.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED){
            refresh()
        }
    }
    LaunchedEffect(snapshot?.status,browserPending){
        if(browserPending&&snapshot?.status=="pending")while(browserPending&&snapshot?.status=="pending"){
            delay(3000);refresh()
        }
    }
    val current=snapshot
    if(current?.status!="approved"){
        // The same native sign-in surface gates every unauthenticated entry.
        Column(Modifier.fillMaxSize().background(p.screen).statusBarsPadding().navigationBarsPadding()
            .verticalScroll(rememberScrollState()).padding(horizontal=24.dp,vertical=16.dp),
            horizontalAlignment=Alignment.CenterHorizontally){
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.End){
                LanguageToggle(lang,vm::setLanguage)
            }
            Spacer(Modifier.height(32.dp))
            AssistantAvatar(p.blue,CharacterShape.BLOB,size=88.dp)
            Spacer(Modifier.height(18.dp))
            Text("Dominion",style=MaterialTheme.typography.headlineLarge,fontWeight=FontWeight.Bold,color=p.textPrimary)
            Spacer(Modifier.height(8.dp))
            Text(tr(lang,"당신의 곁에, 또 하나의 나","Another you, always beside you"),
                style=MaterialTheme.typography.titleMedium,textAlign=TextAlign.Center,color=p.textPrimary)
            Spacer(Modifier.height(28.dp))
            LoginButton(label=tr(lang,"카카오로 계속하기","Continue with Kakao"),badge="K",
                background=SocialLoginColors.kakao,
                foreground=SocialLoginColors.onKakao,
                enabled=!busy,onClick={browserLogin("kakao")})
            LoginButton(label=tr(lang,"네이버로 계속하기","Continue with Naver"),badge="N",
                background=SocialLoginColors.naver,
                foreground=SocialLoginColors.onNaver,
                enabled=!busy,onClick={browserLogin("naver")})
            LoginButton(label=tr(lang,"Google로 계속하기","Continue with Google"),badge="G",
                background=SocialLoginColors.google,
                foreground=SocialLoginColors.onGoogle,
                border=p.border,enabled=!busy,onClick={google()})
            LoginButton(label=tr(lang,"Apple로 계속하기","Continue with Apple"),badge="A",
                background=p.actionPrimary,foreground=p.onActionPrimary,
                enabled=!busy,onClick={browserLogin("apple")})
            if(providersLoaded&&setOf("kakao","naver","apple").any{it !in socialProviders})Text(
                tr(lang,"일부 로그인은 서비스 연결 준비 중입니다.",
                    "Some sign-in methods are being connected."),
                style=MaterialTheme.typography.bodySmall,color=p.textSecondary)
            if(busy){
                Spacer(Modifier.height(12.dp))
                LinearProgressIndicator(Modifier.fillMaxWidth())
                Text(tr(lang,"계정 확인 중","Checking account"),style=MaterialTheme.typography.bodySmall,color=p.textSecondary)
            }
            if(loginMessage.isNotBlank())Text(loginMessage,color=p.danger,style=MaterialTheme.typography.bodySmall)
            if(error)Text(tr(lang,"연결하지 못했습니다. 다시 시도하세요.","Could not connect. Please try again."),color=p.danger)
            if(browserPending){
                Text(tr(lang,"브라우저에서 인증을 마친 뒤 앱으로 돌아오세요.","Finish signing in, then return to the app."))
                TextButton(enabled=!busy,onClick={browserPending=false;action(repo::disconnect)}){Text(tr(lang,"취소","Cancel"))}
            }
            if(loginMessage.isNotBlank()||error)TextButton(enabled=!busy,onClick={browserLogin("google")}){
                Text(tr(lang,"브라우저로 Google 로그인","Sign in with Google in browser"))
            }
            if(!entrySignIn)TextButton(onClick=onBack){Text(tr(lang,"뒤로","Back"))}
        }
        return
    }
    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().background(p.screen)){
        ScreenTopBar(title=tr(lang,"계정","Account"),onBack=onBack)
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement=Arrangement.spacedBy(16.dp)){
            if(busy)LinearProgressIndicator(Modifier.fillMaxWidth())
            if(error)Text(tr(lang,"계정 정보를 확인하지 못했습니다.","Could not refresh account information."),color=p.danger)

                    Text(tr(lang,"로그인 완료","Signed in"),style=MaterialTheme.typography.titleMedium)
                    current.billing?.let{billing->
                        Text(tr(lang,"이용 플랜: ","Plan: ")+billing.plan)
                        billing.balanceKrw()?.let{Text(tr(lang,"잔액: ","Balance: ")+it)}
                        Text(tr(lang,"오늘 남은 무료 요청: ","Free requests remaining today: ")+
                            billing.free_daily_remaining+" / "+billing.free_daily_limit)
                        billing.free_monthly_remaining?.let{
                            Text(tr(lang,"이번 달 남은 요청: ","Monthly requests remaining: ")+it+" / "+billing.free_monthly_limit)
                        }
                    }
                    HorizontalDivider()
                    Text(tr(lang,"AI 자동 연결","Automatic AI routing"),style=MaterialTheme.typography.titleMedium)
                    Text(tr(lang,"비서가 사용 가능한 모델을 자동으로 연결합니다.","The assistant automatically selects an available model."),
                        style=MaterialTheme.typography.bodySmall)
                    Text(tr(lang,"대화방에서 요청하면 비서가 필요한 기능을 알아서 사용합니다.",
                        "Ask in your chat. Your assistant selects the appropriate actions."),
                        style=MaterialTheme.typography.bodySmall)
                    HorizontalDivider()
                    OutlinedButton(enabled=!busy&&appState.call==null,onClick={action(repo::disconnect)}){
                        Text(tr(lang,"로그아웃","Sign out"))
                    }
            TextButton(enabled=!busy,onClick={scope.launch{refresh()}}){Text(tr(lang,"다시 확인","Check again"))}
        }
    }
}
