package com.dominion.mobile

import android.content.Context
import com.dominion.mobile.data.DominionRepository
import com.dominion.mobile.data.harness.MobileRuntimeModules
import com.dominion.mobile.data.harness.MobileHarnessStrategyFactory
import com.dominion.mobile.data.harness.DefaultMobileHarnessStrategyFactory
import com.dominion.mobile.data.remote.MobileExecutionModules
import com.dominion.mobile.data.remote.PhoneTransportModules
import com.dominion.mobile.data.remote.PhoneBridge
import com.dominion.mobile.platform.audio.MobileVoiceModules
import com.dominion.mobile.platform.audio.CallMediaFactory
import com.dominion.mobile.platform.audio.LiveKitMediaFactory
import com.dominion.mobile.data.local.LocalStore
import com.dominion.mobile.data.remote.RemoteBackedRepository
import java.security.MessageDigest

class AppContainer(context: Context, private val runtimeModules: MobileRuntimeModules = MobileRuntimeModules(),
    val voiceModules: MobileVoiceModules = MobileVoiceModules(),
    private val executionModules: MobileExecutionModules = MobileExecutionModules(),
    private val phoneTransports: PhoneTransportModules = PhoneTransportModules(),
    val mediaFactory: CallMediaFactory = LiveKitMediaFactory,
    private val harnessStrategy: MobileHarnessStrategyFactory = DefaultMobileHarnessStrategyFactory,
    val nativeUiModules: com.dominion.mobile.data.NativeUiModules = com.dominion.mobile.data.NativeUiModules(),
    val serviceAuthorization:com.dominion.mobile.platform.ServiceAccountAuthorization = com.dominion.mobile.platform.GoogleServiceAccountAuthorization) {
    private val app = context.applicationContext
    val cloudAccount by lazy { com.dominion.mobile.data.remote.CloudAccountRepository(app) }
    internal val hostedVoice by lazy { voiceModules.bindHosted(cloudAccount) }
    internal val dictationInput get() = voiceModules.bindDictation(cloudAccount)
    val cloudMessenger by lazy { com.dominion.mobile.data.remote.CloudMessengerRepository(cloudAccount) }
    private val stores = mutableMapOf<String, LocalStore>()
    private fun mobileScope(id:String?):String =
        id?.takeIf{it.isNotBlank()}?.let{account->
            val digest=MessageDigest.getInstance("SHA-256").digest(account.toByteArray(Charsets.UTF_8))
                .joinToString(""){"%02x".format(it.toInt() and 255)}
            "mobile-account-"+digest.take(24)
        }?:"unconfigured"
    @Volatile private var activeScope=mobileScope(cloudAccount.savedAccountId())
    @Volatile var repository: DominionRepository = buildRepository(activeScope)
        private set

    init {
        val manager=androidx.work.WorkManager.getInstance(app)
        // Retire work registered by older builds without touching user data.
        manager.cancelUniqueWork("dominion-engine-sync")
        listOf("EngineSyncWorker","BackgroundJobWorker","NotificationReplyWorker").forEach{
            manager.cancelAllWorkByTag("com.dominion.mobile.platform.background."+it)
        }
        com.dominion.mobile.platform.background.CloudJobMonitor.install(app,cloudAccount.savedAccountId())
        com.dominion.mobile.platform.background.ReminderMonitor.install(app)
        com.dominion.mobile.platform.background.ReminderMonitor.schedule(app,
            reminderScope(), repository.state.value.schedules)
    }

    fun reminderScope(): String = activeScope

    internal fun phoneBridge(account:String)=PhoneBridge(app,account,phoneTransports){cloudAccount.savedAccountId()==account}

    private fun buildRepository(scope:String): DominionRepository {
        val store = stores.getOrPut(scope) { LocalStore(app, scope) }
        return RemoteBackedRepository(store,
            onRemindersChanged = { items ->
                com.dominion.mobile.platform.background.ReminderMonitor.schedule(app, scope, items)
            },mobileCloud=cloudAccount,mobileContext=app,runtimeModules=runtimeModules,executionModules=executionModules,phoneTransports=phoneTransports,harnessStrategy=harnessStrategy,nativeUiModules=nativeUiModules)
    }

    @Synchronized fun switchCloudAccount(accountId:String?):Boolean {
        if(accountId != cloudAccount.savedAccountId())return false
        val newScope=mobileScope(accountId)
        if(newScope==activeScope)return false
        check(repository.state.value.call==null)
        stores.values.forEach{it.flush()}
        val next=buildRepository(newScope)
        activeScope=newScope
        repository=next
        com.dominion.mobile.platform.background.CloudJobMonitor.install(app,accountId)
        com.dominion.mobile.platform.background.ReminderMonitor.schedule(
            app,newScope,next.state.value.schedules)
        return true
    }
}
