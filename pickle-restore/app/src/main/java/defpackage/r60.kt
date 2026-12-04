package defpackage

import android.content.Context
import android.os.Bundle
import android.service.voice.VoiceInteractionSession
import android.view.View
import android.view.WindowInsets
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.savedstate.SavedStateRegistry
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import com.pickle.client.R
import com.pickle.client.app.AssistantSessionService
import com.pickle.client.app.PickleApplication

/**
 * Kotlin restoration of the traced Android voice interaction session.
 * Source and branch18 snapshot SHA: 9e29aba4348f6e4890d6ba89860f1c4b2919c12b.
 */
class r60(assistantSessionService: AssistantSessionService) :
    VoiceInteractionSession(assistantSessionService), LifecycleOwner, SavedStateRegistryOwner {

    @JvmField val a: lr7 = mutableStateOf<Any?>(null)
    @JvmField val b: LifecycleRegistry = LifecycleRegistry(this)
    @JvmField val c: SavedStateRegistryController = SavedStateRegistryController.create(this)
    @JvmField val d: pda

    init {
        val applicationContext = assistantSessionService.applicationContext
        if (applicationContext == null) throw NullPointerException()
        d = pda(applicationContext as PickleApplication, { hide() })
    }

    override val lifecycle: Lifecycle get() = b

    override val savedStateRegistry: SavedStateRegistry get() = c.savedStateRegistry

    override fun onCreate() {
        super.onCreate()
        setDisabledShowContext(3)
        c.performRestore(null)
        b.currentState = Lifecycle.State.CREATED
    }

    override fun onCreateContentView(): View {
        val contentContext: Context = context ?: throw NullPointerException()
        val contentView = ComposeView(contentContext)
        contentView.setTag(R.id.view_tree_lifecycle_owner, this)
        contentView.setTag(R.id.view_tree_saved_state_registry_owner, this)
        contentView.setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener { view, insets ->
            val actualView = view!!
            val actualInsets = insets!!
            actualView.javaClass
            actualInsets.javaClass
            val rootInsets: WindowInsets = actualView.rootWindowInsets ?: actualInsets
            a.value = rootInsets
            actualInsets
        })
        r60_support.setContent(contentView, d, a)
        return contentView
    }

    override fun onDestroy() {
        b.currentState = Lifecycle.State.DESTROYED
        super.onDestroy()
    }

    override fun onHide() {
        super.onHide()
        b.currentState = Lifecycle.State.CREATED
        val sessionState = d
        val state = sessionState.d as lr7?
        val mutableState = state
        mutableState!!.value = null
        val content = sessionState.e as o10? ?: return
        if (!content.l1) return
        content.l1 = false
        val callback = content.m1
        if (!content.k1 || callback == null) return
        callback.invoke(false)
    }

    override fun onShow(bundle: Bundle?, flags: Int) {
        super.onShow(bundle, flags)
        b.currentState = Lifecycle.State.RESUMED
    }
}
