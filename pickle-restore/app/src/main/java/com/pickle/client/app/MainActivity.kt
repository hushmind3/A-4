package com.pickle.client.app

import kotlinx.coroutines.CompletableDeferred as yy2

import androidx.compose.runtime.internal.ComposableLambda as p03

import android.app.Activity
import android.content.Intent
import android.content.IntentSender
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.compose.runtime.Composer
import androidx.compose.runtime.InternalComposeApi
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.structuralEqualityPolicy
import androidx.compose.ui.platform.LocalConfiguration
import androidx.lifecycle.lifecycleScope
import defpackage.*

// Source: src/sources/com/pickle/client/app/MainActivity.java
// App-authored Activity/intent/session bridge; source-only, integration not verified.
class MainActivity : wz2() {
    @JvmField var a: v20? = null
    @JvmField var b: o10? = null
    @JvmField var c: Boolean = false
    @JvmField var d: String = ""
    // Original j.f(null) constructs a ParcelableSnapshotMutableState with structural equality.
    @JvmField val e: MutableState<Boolean?> = mutableStateOf(null, structuralEqualityPolicy())

    @OptIn(InternalComposeApi::class)
    fun f(content: p03, composer: Composer, changed: Int) {
        composer.startRestartGroup(-527792878)
        val flags = (if (composer.changed(this)) 32 else 16) or changed
        if (composer.shouldExecute((flags and 19) != 18, flags and 1)) {
            val dark = rdc.a()
            composer.consume(LocalConfiguration)
            e.value
            val rebuild = composer.changed(this) or composer.changed(dark)
            var slot: Any? = composer.rememberedValue()
            if (rebuild || slot === Composer.Empty) {
                slot = pw1(this, dark, 7)
                composer.updateRememberedValue(slot)
            }
            jee.i(slot as b75, composer)
            vxe.a(y77.a.provides(e), i5e.g(532810194, sd3(dark, content), composer), composer, 56)
        } else {
            composer.skipToGroupEnd()
        }
        composer.endRestartGroup()?.updateScope(ud5(this, content, changed, 12) as (Composer, Int) -> Unit)
    }

    fun g(configuration: Configuration) {
        val dark = (configuration.uiMode and 48) == 32
        val theme = a
        if (theme != null) {
            theme.b = dark
            theme.i()
        } else {
            rdc.a.value = dark
        }
        val useDark = rdc.a()
        val saved = e.value
        val current = if (useDark) SystemBarStyle.dark(0) else SystemBarStyle.light(0, 0)
        enableEdgeToEdge(current, if (saved ?: useDark) SystemBarStyle.dark(0) else SystemBarStyle.light(0, 0))
        val orientation = if (configuration.smallestScreenWidthDp.toDouble() >= 600.0) -1 else 1
        if (requestedOrientation != orientation) requestedOrientation = orientation
    }

    fun h(): gc5 = (application as PickleApplication).e

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        val tracking = h().a[d] as? ie9
        val map = tracking?.a
        val pending = map?.get(requestCode) as? Int
        if (pending != null) {
            if (pending <= 1) map.remove(requestCode) else map[requestCode] = pending - 1
            tracking.b += 1
        }
        super.onActivityResult(requestCode, resultCode, data)
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        g(newConfig)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val edge: k04 = if (Build.VERSION.SDK_INT >= 31) rxa(this) else k04(this)
        edge.a()
        edge.f(m65(this, 12))
        super.onCreate(savedInstanceState)
        d = nb.a(this)
        val app = application as PickleApplication
        c = (savedInstanceState != null && savedInstanceState.getBoolean("pickle.start_intent_handled")) ||
            ((intent?.flags ?: 0) and 1048576 != 0)
        val incoming = intent
        val dispatcher = u79()
        edge.e(m65(dispatcher, 13))
        qce.f(lifecycleScope, null, null, eg1(app, this, dispatcher, incoming, null), 3)
    }

    override fun onDestroy() {
        if (isFinishing) h().a.remove(d)
        val session = b
        if (session != null) {
            val owner = session.u
            if (isFinishing && owner.e == nb.a(this)) {
                (owner.h as? yy2<Any?>)?.complete(emptyMap<Any?, Any?>())
                owner.h = null
                owner.e = null
            }
            if (owner.c === this) {
                (owner.d as? ActivityResultLauncher<*>)?.unregister()
                owner.d = null
                owner.c = null
            }
            val permission = session.E0
            if (permission.g === this) {
                permission.h?.unregister()
                permission.i?.unregister()
                permission.h = null
                permission.i = null
                permission.g = null
            }
            if (session.g.c === this) session.g.c = null
            if (session.J === this) session.J = null
            if (isFinishing) {
                val outgoing = session.S0
                if (outgoing.f == nb.a(this)) outgoing.f = null
            }
        }
        b = null
        super.onDestroy()
    }

    override fun onNewIntent(newIntent: Intent) {
        super.onNewIntent(newIntent)
        setIntent(newIntent)
        qce.f(lifecycleScope, null, null, em6(application as PickleApplication, newIntent, null, 4), 3)
    }

    override fun onResume() {
        super.onResume()
        val tracker = h()
        val pending = tracker.a[d] as? ie9 ?: return
        pending.b = 0
        if (pending.a.isEmpty()) tracker.a.remove(d)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("pickle.start_intent_handled", c)
    }

    override fun onUserInteraction() {
        super.onUserInteraction()
        b?.let { it.e1 += 1 }
    }

    override fun startActivityForResult(intent: Intent, requestCode: Int, options: Bundle?) {
        super.startActivityForResult(intent, requestCode, options)
        h().a(requestCode, d)
    }

    override fun startIntentSenderForResult(
        sender: IntentSender, requestCode: Int, fillInIntent: Intent?,
        flagsMask: Int, flagsValues: Int, extraFlags: Int, options: Bundle?
    ) {
        super.startIntentSenderForResult(sender, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options)
        h().a(requestCode, d)
    }
}
