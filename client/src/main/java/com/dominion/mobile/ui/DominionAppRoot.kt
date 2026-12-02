package com.dominion.mobile.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.semantics.clearAndSetSemantics
import com.dominion.mobile.platform.security.rememberDeviceAuthentication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.dominion.mobile.data.model.ThemeMode
import com.dominion.mobile.ui.nav.Routes
import com.dominion.mobile.ui.screens.chats.CallScreen
import com.dominion.mobile.ui.screens.chats.CharacterScreen
import com.dominion.mobile.ui.screens.chats.ChatRoomScreen
import com.dominion.mobile.ui.screens.chats.CustomizeScreen
import com.dominion.mobile.ui.screens.chats.NewChatScreen
import com.dominion.mobile.ui.screens.chats.RoomInfoScreen
import com.dominion.mobile.ui.screens.chats.SearchScreen
import com.dominion.mobile.ui.screens.friends.AddFriendScreen
import com.dominion.mobile.ui.screens.friends.FriendProfileScreen
import com.dominion.mobile.ui.screens.main.MainScreen
import com.dominion.mobile.ui.screens.profile.ConnectionDetailScreen
import com.dominion.mobile.ui.screens.profile.ConnectionsScreen
import com.dominion.mobile.ui.screens.profile.CreditsScreen
import com.dominion.mobile.ui.screens.profile.InboxScreen
import com.dominion.mobile.ui.screens.profile.InviteScreen
import com.dominion.mobile.ui.screens.profile.MemoriesScreen
import com.dominion.mobile.ui.screens.profile.SchedulesScreen
import com.dominion.mobile.ui.screens.profile.TasksScreen
import com.dominion.mobile.ui.screens.profile.VaultScreen
import com.dominion.mobile.ui.screens.settings.AccountScreen
import com.dominion.mobile.ui.screens.settings.CloudAccountScreen
import com.dominion.mobile.ui.screens.settings.AppearanceScreen
import com.dominion.mobile.ui.screens.settings.BlockedUsersScreen
import com.dominion.mobile.ui.screens.settings.EditProfileScreen
import com.dominion.mobile.ui.screens.settings.LanguageScreen
import com.dominion.mobile.ui.screens.settings.LegalScreen
import com.dominion.mobile.ui.screens.settings.NotificationsSettingsScreen
import com.dominion.mobile.ui.screens.settings.PrivacyScreen
import com.dominion.mobile.ui.screens.settings.SettingsScreen
import com.dominion.mobile.ui.screens.settings.TabLayoutScreen
import com.dominion.mobile.ui.theme.DominionTheme

@Composable
fun DominionAppRoot(vm: AppViewModel) {
    val state by vm.state.collectAsStateWithLifecycle()
    val context = androidx.compose.ui.platform.LocalContext.current
    val notice by vm.notice.collectAsStateWithLifecycle()
    LaunchedEffect(notice) {
        notice?.let { android.widget.Toast.makeText(context, it, android.widget.Toast.LENGTH_LONG).show(); vm.clearNotice() }
    }
    val systemDark = isSystemInDarkTheme()
    val dark = when (state.settings.theme) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    DominionTheme(darkTheme = dark, lang = state.settings.lang) {
        // No restored navigation stack or external intent can bypass first sign-in.
        val cloud = remember(context.applicationContext) {
            (context.applicationContext as com.dominion.mobile.DominionApplication).container.cloudAccount
        }
        val authLifecycle = LocalLifecycleOwner.current
        var needsSignIn by remember(cloud){mutableStateOf(false)}
        var signedInAccount by remember(cloud){mutableStateOf(cloud.savedAccountId())}
        LaunchedEffect(authLifecycle,cloud){
            authLifecycle.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED){
                while(isActive){
                    if(cloud.savedAccountId()!=null){
                        try{
                            val status=kotlinx.coroutines.withTimeoutOrNull(12_000L){cloud.maintainSession()}
                            if(status!=null)needsSignIn=status in setOf("expired","revoked","disconnected")
                        }catch(e:kotlinx.coroutines.CancellationException){throw e}
                        catch(_:Exception){/* Offline or temporary failure: retain local account. */}
                    }
                    delay(60_000L)
                }
            }
        }
        if (signedInAccount == null || (needsSignIn && state.call==null)) {
            CloudAccountScreen(vm, onBack = {}, entrySignIn = true,onSignedIn={
                signedInAccount=cloud.savedAccountId()
                needsSignIn=false
            })
            return@DominionTheme
        }
        val nav = rememberNavController()
        val nativeNavigation=remember(nav,vm){object:NativeUiNavigation {
            override fun push(route:String,params:com.google.gson.JsonObject,replace:Boolean):Boolean {
                val target=when(route){
                    "settings/autonomy"->Routes.PERMISSIONS
                    "connections"->Routes.CONNECTIONS
                    "settings"->Routes.SETTINGS
                    "memories"->Routes.MEMORIES
                    "tasks"->Routes.TASKS
                    "schedules"->Routes.SCHEDULES
                    "conversation"->{
                        val id=params.get("room")?.asString?:return false
                        if(vm.state.value.conversation(id)==null)return false
                        Routes.chat(id)
                    }
                    else->return false
                }
                nav.navigate(target){
                    launchSingleTop=true
                    if(replace)nav.currentDestination?.id?.let { popUpTo(it){inclusive=true} }
                }
                return true
            }
            override fun pop(toRoot:Boolean):Boolean=if(toRoot)nav.popBackStack(Routes.MAIN,false) else nav.popBackStack()
        }}
        val activeEntry by nav.currentBackStackEntryAsState()
        val shareArrival by vm.shareArrival.collectAsStateWithLifecycle()
        LaunchedEffect(shareArrival) {
            if (shareArrival > 0L) nav.navigate(Routes.MAIN) {
                popUpTo(Routes.MAIN) { inclusive = false }
                launchSingleTop = true
            }
        }
        val openCallRequest by vm.openCallRequest.collectAsStateWithLifecycle()
        LaunchedEffect(openCallRequest, state.call) {
            if (openCallRequest) {
                state.call?.let{nav.navigate(Routes.CALL){launchSingleTop=true}}
                vm.consumeOpenCall()
            }
        }
        val notificationRoom by vm.notificationRoom.collectAsStateWithLifecycle()
        val serviceConnection by vm.serviceConnection.collectAsStateWithLifecycle()
        LaunchedEffect(serviceConnection){
            serviceConnection?.let{service->
                state.connections.firstOrNull{it.provider==service}?.let{nav.navigate(Routes.connection(it.id)){launchSingleTop=true}}
                vm.consumeServiceConnection()
            }
        }
        LaunchedEffect(notificationRoom, state.conversations) {
            val roomId = notificationRoom
            // Await server room sync after process restart, not fabricated navigation.
            if (roomId != null && state.conversation(roomId) != null) {
                nav.navigate(Routes.chat(roomId)) { launchSingleTop = true }
                vm.consumeNotificationRoom()
            }
        }
        var appUnlocked by remember { mutableStateOf(!state.settings.appLock) }
        LaunchedEffect(state.settings.appLock) {
            appUnlocked = !state.settings.appLock
        }
        val lifecycleOwner = LocalLifecycleOwner.current
        LaunchedEffect(lifecycleOwner, vm) {
                lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    while (isActive) {
                        vm.synchronizeServer()
                        delay(30_000L)
                    }
                }
        }
        LaunchedEffect(lifecycleOwner,vm,context) {
            lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                com.dominion.mobile.platform.background.networkRecoverySignals(context).collect {
                    vm.synchronizeServer()
                }
            }
        }
        LaunchedEffect(lifecycleOwner,vm) {
            lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.engineChangeSignals().collect { change -> vm.synchronizeChange(change) }
            }
        }
        DisposableEffect(lifecycleOwner, state.settings.appLock) {
            val observer = LifecycleEventObserver { _, event ->
                if (event == Lifecycle.Event.ON_STOP) {
                    vm.lockVault()
                    if (state.settings.appLock) appUnlocked = false
                }
            }
            lifecycleOwner.lifecycle.addObserver(observer)
            onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
        }

        val locked = state.settings.appLock && !appUnlocked
        val quickEntry by vm.quickEntry.collectAsStateWithLifecycle()
        LaunchedEffect(quickEntry, locked, state.conversations) {
            val voice = quickEntry ?: return@LaunchedEffect
            if (locked) return@LaunchedEffect
            val room = state.conversation("mobile-assistant") ?: state.conversation("assistant") ?: state.conversations.firstOrNull()
            if (!voice && room != null) nav.navigate(Routes.chat(room.id)) { launchSingleTop = true }
            else nav.navigate(Routes.QUICK_ASSISTANT) { launchSingleTop = true }
            vm.consumeQuickEntry()
        }
        val focus = androidx.compose.ui.platform.LocalFocusManager.current
        val keyboard = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
        LaunchedEffect(locked) {
            if (locked) {
                focus.clearFocus(force = true)
                keyboard?.hide()
            }
        }
        Box(Modifier.fillMaxSize()) {
        NavHost(navController = nav, startDestination = Routes.MAIN,
            modifier = if (locked) Modifier.alpha(0f).clearAndSetSemantics {} else Modifier) {
            composable(Routes.QUICK_ASSISTANT) {
                if (!locked) com.dominion.mobile.ui.screens.profile.QuickAssistantScreen(state, vm,
                    onBack = { nav.popBackStack() }, onChat = { nav.navigate(Routes.chat(it)) { launchSingleTop = true } },
                    onSettings = { nav.navigate(Routes.CLOUD_ACCOUNT) })
            }
            composable(Routes.ONBOARDING) {
                com.dominion.mobile.ui.screens.onboarding.OnboardingScreen(
                    state = state, vm = vm, onDone = { nav.popBackStack() },
                    onImportContact = { nav.navigate(Routes.ADD_FRIEND) { launchSingleTop = true } })
            }
            composable(Routes.KOREAN_SERVICES) {
                com.dominion.mobile.ui.screens.explore.KoreanServicesScreen(state, vm,
                    onBack = { nav.popBackStack() }, onOpenChat = { nav.navigate(Routes.chat(it)) },
                    onTasks = { nav.navigate(Routes.TASKS) },
                    onAgenda = { nav.navigate(Routes.DEVICE_AGENDA) },
                    onDeviceActions = { nav.navigate(Routes.DEVICE_ACTIONS) })
            }
            composable(Routes.MAIN) {
                MainScreen(state = state, vm = vm, onNavigate = { nav.navigate(it) })
            }
            composable(
                route = "chat/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                com.dominion.mobile.ui.screens.main.DominionNavigationDrawer(
                    state,vm,onNavigate={route->nav.navigate(route){launchSingleTop=true}},
                    onTabSelected={if(!nav.popBackStack(Routes.MAIN,false))nav.navigate(Routes.MAIN){launchSingleTop=true}}
                ){ openDrawer ->
                ChatRoomScreen(
                    state = state,
                    vm = vm,
                    conversationId = id,
                    onBack = { nav.popBackStack() },
                    onCharacter = { nav.navigate(Routes.character(it)) },
                    onRoomInfo = { nav.navigate(Routes.roomInfo(id)) },
                    onSearch = { nav.navigate(Routes.SEARCH) },
                    onStartCall = { nav.navigate(Routes.CALL) },
                    onNavigate = { nav.navigate(it) },
                    onOpenDrawer = openDrawer
                )
                }
            }
            composable(Routes.CALL) {
                CallScreen(state = state, vm = vm, onBack = { nav.popBackStack() },
                    onOpenChat = { id ->
                        nav.popBackStack()
                        nav.navigate(Routes.chat(id)) { launchSingleTop = true }
                    })
            }
            composable(
                route = "character/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                CharacterScreen(
                    state = state,
                    vm = vm,
                    characterId = id,
                    onBack = { nav.popBackStack() },
                    onOpenChat = { nav.navigate(Routes.chat(it)) },
                    onStartCall = { nav.navigate(Routes.CALL) },
                    onNavigate = { nav.navigate(it) }
                )
            }
            composable(
                route = "customize/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                CustomizeScreen(state = state, vm = vm, characterId = id, onBack = { nav.popBackStack() })
            }
            composable(
                route = "roominfo/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                RoomInfoScreen(
                    state = state,
                    vm = vm,
                    conversationId = id,
                    onBack = { nav.popBackStack() },
                    onOpenChat = { nav.popBackStack() },
                    onSearch = { nav.navigate(Routes.SEARCH) },
                    onSharedFiles = { nav.navigate(Routes.sharedFiles(id)) },
                    onOpenCharacter = {
                        state.conversation(id)?.characterId?.let { nav.navigate(Routes.character(it)) }
                    }
                )
            }
            composable(
                route = "sharedfiles/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                com.dominion.mobile.ui.screens.archive.ArchiveScreen(state = state, vm = vm, roomId = id,
                    onBack = { nav.popBackStack() }, onOpenChat = { nav.navigate(Routes.chat(it)) })
            }
            composable(
                route = "friend/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                FriendProfileScreen(
                    state = state,
                    vm = vm,
                    friendId = id,
                    onBack = { nav.popBackStack() },
                    onOpenChat = { nav.navigate(Routes.chat(it)) }
                )
            }
            composable(
                route = "connection/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("id") ?: return@composable
                ConnectionDetailScreen(state = state, vm = vm, connectionId = id, onBack = { nav.popBackStack() })
            }
            composable("legal/{document}") { entry ->
                LegalScreen(entry.arguments?.getString("document") ?: "terms", onBack = { nav.popBackStack() })
            }
            composable(Routes.SEARCH) {
                SearchScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onOpenChat = { nav.navigate(Routes.chat(it)) }
                )
            }
            composable(Routes.NEW_CHAT) {
                NewChatScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onOpenChat = { nav.navigate(Routes.chat(it)) },
                    onAddFriend = { nav.navigate(Routes.ADD_FRIEND) }
                )
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onNavigate = { nav.navigate(it) }
                )
            }
            composable(Routes.PERMISSIONS) {
                com.dominion.mobile.ui.screens.settings.AutonomySettingsScreen(state,vm,
                    onBack={nav.popBackStack()},navigation=nativeNavigation)
            }
            composable("cloud-google-sign-in") {
                CloudAccountScreen(vm,onBack={nav.popBackStack()},autoGoogle=true)
            }
            composable(Routes.CLOUD_ACCOUNT) {
                CloudAccountScreen(vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.ACCOUNT) {
                AccountScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onNavigate = { nav.navigate(it) }
                )
            }
            composable(Routes.NOTIFICATIONS) {
                NotificationsSettingsScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.APPEARANCE) {
                AppearanceScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onNavigate = { nav.navigate(it) }
                )
            }
            composable(Routes.LANGUAGE) {
                LanguageScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.PRIVACY) {
                PrivacyScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onNavigate = { nav.navigate(it) }
                )
            }
            composable(Routes.BLOCKED) {
                BlockedUsersScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.TAB_LAYOUT) {
                TabLayoutScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.MEMORIES) {
                MemoriesScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.TASKS) {
                TasksScreen(state = state, vm = vm, onBack = { nav.popBackStack() }, onOpenChat = { nav.navigate(Routes.chat(it)) })
            }
            composable(Routes.SCHEDULES) {
                SchedulesScreen(state = state, vm = vm, onBack = { nav.popBackStack() },
                    onAgenda = { nav.navigate(Routes.DEVICE_AGENDA) })
            }
            composable(Routes.DEVICE_ACTIONS) {
                com.dominion.mobile.ui.screens.profile.DeviceActionsScreen(state, onBack = { nav.popBackStack() })
            }
            composable("device-actions/{roomId}", arguments = listOf(navArgument("roomId") { type = NavType.StringType })) { entry ->
                val roomId = entry.arguments?.getString("roomId").orEmpty()
                com.dominion.mobile.ui.screens.profile.DeviceActionsScreen(state, roomId = roomId,
                    onBack = { nav.popBackStack() })
            }
            composable(Routes.DEVICE_AGENDA) {
                com.dominion.mobile.ui.screens.profile.DeviceAgendaScreen(state, vm,
                    onBack = { nav.popBackStack() }, onOpenChat = { nav.navigate(Routes.chat(it)) })
            }
            composable(Routes.VAULT) {
                VaultScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.CONNECTIONS) {
                ConnectionsScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onOpenConnection = { nav.navigate(Routes.connection(it)) }
                )
            }
            composable(Routes.CREDITS) {
                CreditsScreen(state = state, vm = vm, onBack = { nav.popBackStack() },
                    onCloudAccount = { nav.navigate(Routes.CLOUD_ACCOUNT) })
            }
            composable(Routes.INVITE) {
                InviteScreen(state = state, onBack = { nav.popBackStack() })
            }
            composable(Routes.INBOX) {
                InboxScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
            composable(Routes.EDIT_PROFILE) {
                EditProfileScreen(
                    state = state,
                    vm = vm,
                    onBack = { nav.popBackStack() },
                    onCustomize = { nav.navigate(Routes.customize(state.myCharacter()?.id ?: "")) }
                )
            }
            composable(Routes.ADD_FRIEND) {
                AddFriendScreen(state = state, vm = vm, onBack = { nav.popBackStack() })
            }
        }

        state.call?.takeIf{call->
            activeEntry?.destination?.route!=Routes.CALL &&
                !(activeEntry?.destination?.route=="chat/{id}"&&activeEntry?.arguments?.getString("id")==call.conversationId)
        }?.let{call->
            com.dominion.mobile.ui.screens.main.MinimizedCallBar(state,
                onOpen={nav.navigate(Routes.chat(call.conversationId)){launchSingleTop=true}},
                onEnd={vm.endCall(call.sessionId)},
                modifier=Modifier.align(androidx.compose.ui.Alignment.BottomCenter).padding(bottom=78.dp))
        }
        if (locked) {
            BackHandler { }
            AppLockOverlay(onUnlock = { appUnlocked = true })
        }
        }
    }
}

@Composable
private fun AppLockOverlay(onUnlock: () -> Unit) {
    val p = com.dominion.mobile.ui.theme.LocalDominionPalette.current
    val lang = LocalLang.current
    val context = androidx.compose.ui.platform.LocalContext.current
    val authenticate = rememberDeviceAuthentication(
        title = tr(lang, "DOMINION 잠금 해제", "Unlock DOMINION"),
        onSuccess = onUnlock,
        onError = { android.widget.Toast.makeText(context, it, android.widget.Toast.LENGTH_LONG).show() }
    )
    androidx.compose.foundation.layout.Box(
        modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .background(p.screen)
            .clickable { },
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        androidx.compose.foundation.layout.Column(
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            androidx.compose.foundation.layout.Box(
                modifier = androidx.compose.ui.Modifier
                    .size(84.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(p.raised),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                com.dominion.mobile.ui.components.GlyphIcon(
                    com.dominion.mobile.ui.components.Glyph.LOCK,
                    p.textPrimary,
                    size = 34.dp
                )
            }
            androidx.compose.foundation.layout.Spacer(androidx.compose.ui.Modifier.height(18.dp))
            androidx.compose.material3.Text(
                tr(lang, "잠겨 있어요", "Dominion is locked"),
                style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                color = p.textPrimary
            )
            androidx.compose.foundation.layout.Spacer(androidx.compose.ui.Modifier.height(6.dp))
            androidx.compose.material3.Text(
                tr(lang, "지문이나 기기 잠금으로 열어주세요.", "Unlock with biometrics or your device lock."),
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                color = p.textTertiary
            )
            androidx.compose.foundation.layout.Spacer(androidx.compose.ui.Modifier.height(24.dp))
            androidx.compose.foundation.layout.Box(
                modifier = androidx.compose.ui.Modifier
                    .clip(androidx.compose.foundation.shape.RoundedCornerShape(22.dp))
                    .background(p.actionPrimary)
                    .clickable(onClick = authenticate)
                    .padding(horizontal = 22.dp, vertical = 12.dp)
            ) {
                androidx.compose.material3.Text(
                    tr(lang, "잠금 해제", "Unlock"),
                    color = p.onActionPrimary,
                    style = androidx.compose.material3.MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}
