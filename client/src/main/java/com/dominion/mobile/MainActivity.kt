package com.dominion.mobile

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.compose.material3.Text
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.dominion.mobile.ui.AppViewModel
import com.dominion.mobile.ui.DominionAppRoot

class MainActivity : ComponentActivity() {

    private val viewModel: AppViewModel by viewModels {
        AppViewModel.Factory((application as DominionApplication).container.repository)
    }

    private var ready = false

    /** Account scope changes must destroy the prior ViewModel before Activity recreation.
     * A plain recreate() retains ViewModels across configuration changes. */
    fun recreateForCloudAccount() {
        viewModelStore.clear()
        recreate()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { Text("DOMINION · Loading local data") }
        lifecycleScope.launch {
            try {
                val container=withContext(Dispatchers.IO) { (application as DominionApplication).container }
                ready = true
                if(container.cloudAccount.savedAccountId()!=null)
                    com.dominion.mobile.platform.background.FirebasePush.ensureEventually(
                        applicationContext,container.cloudAccount)
                handleIntent(intent)
                setContent { DominionAppRoot(viewModel) }
            } catch (cancelled: CancellationException) { throw cancelled }
            catch (_: Exception) { setContent { Text("Local database could not be opened. Restart to retry.") } }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (ready) handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        // OAuth return resumes server verification; a link never supplies an
        // identity/token and must not be imported as a chat message.
        if(intent?.action==Intent.ACTION_VIEW && intent.data?.let {
            it.scheme=="dominion" && it.host=="auth" && it.path=="/complete"
        }==true){
            intent.data=null
            intent.action=null
            return
        }
        if (intent == null) return
        if(intent.action=="com.dominion.mobile.action.OPEN_CONNECTION"){
            val service=intent.getStringExtra("service").orEmpty()
            intent.action=null;intent.replaceExtras(Bundle())
            viewModel.requestServiceConnection(service)
            return
        }
        if (intent.action in setOf(Intent.ACTION_ASSIST,
            com.dominion.mobile.platform.widget.DominionWidgetProvider.ACTION_OPEN_CHAT,
            com.dominion.mobile.platform.widget.DominionWidgetProvider.ACTION_START_CALL)) {
            val voice = intent.action != com.dominion.mobile.platform.widget.DominionWidgetProvider.ACTION_OPEN_CHAT
            // Ignore any external text, assist bundle, or room ID. No action is executed automatically.
            intent.action = null
            intent.replaceExtras(Bundle())
            viewModel.requestQuickEntry(voice)
            return
        }
        if (intent.action == "com.dominion.mobile.action.OPEN_CALL") {
            viewModel.requestOpenCall()
            intent.action = null
            return
        }
        intent.getStringExtra("dominion_notification_room")?.let { roomId ->
            val cloudHash=intent.getStringExtra("dominion_notification_cloud")
            intent.removeExtra("dominion_notification_room")
            intent.removeExtra("dominion_notification_cloud")
            val container=(application as DominionApplication).container
            if(com.dominion.mobile.platform.background.CloudJobMonitor.matchesAccount(
                container.cloudAccount.savedAccountId(),cloudHash))viewModel.openRoomFromNotification(roomId)
            return
        }
        if (intent.action == Intent.ACTION_SEND || intent.action == Intent.ACTION_SEND_MULTIPLE) {
            val incoming = runCatching {
                com.dominion.mobile.platform.attachments.IncomingShare.parse(intent)
            }.getOrElse {
                viewModel.sharedImportFailed()
                return
            }
            if (incoming.uris.isNotEmpty()) {
                viewModel.importSharedFiles(applicationContext, incoming)
                return
            }
        }
        val shared = when (intent.action) {
            Intent.ACTION_SEND -> intent.getStringExtra(Intent.EXTRA_TEXT)
            Intent.ACTION_SEND_MULTIPLE ->
                intent.getStringArrayListExtra(Intent.EXTRA_TEXT)?.joinToString("\n")
            Intent.ACTION_VIEW -> intent.dataString
            else -> null
        }
        if (!shared.isNullOrBlank()) viewModel.receiveSharedText(shared.take(32000))
    }
}
