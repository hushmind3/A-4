package com.pickle.client.app

import android.app.Application
import android.content.res.Configuration
import android.provider.Settings
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import com.google.firebase.FirebaseApp
import defpackage.*
import java.util.ArrayList

/**
 * Top-level Android application lifetime and original configuration/locale handoff.
 * Reuses the app's original state providers (v56/o10) and lazy jobs (ak8/em6).
 */
class PickleApplication : Application(), SingletonImageLoader.Factory {
    @JvmField val a: ec3
    @JvmField val b: kab
    @JvmField val c: kab
    @JvmField var d: o10? = null
    @JvmField val e: gc5
    @JvmField val f: cv5

    init {
        a = zye.a(kotlinx.coroutines.SupervisorJob() + kotlinx.coroutines.Dispatchers.Main.immediate)
        b = kab { qce.a(a, null, null, ak8(this, null, 0), 3) }
        c = kab { qce.a(a, null, null, em6(this, null, 19), 3) }
        e = gc5(1)
        f = cv5(this, 11)
    }

    override fun newImageLoader(context: PlatformContext): ImageLoader =
        SingletonImageLoader.get(context)

    /** R8 suspend wrappers; preserve the two independent lazy job boundaries. */
    suspend fun b(): Any? = ((c.getValue() as kotlinx.coroutines.Deferred<*>).await() as yj8).a

    suspend fun c(): Any? = (b.getValue() as kotlinx.coroutines.Deferred<*>).await()

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        val controller = d ?: return
        val old = y10.c
        val tag = controller.e.R()
        val languages = controller.e.Q()
        y10.d = x10.a(tag)
        y10.c = x10.b(tag, languages)
        if (y10.c !== old) controller.a()
    }

    override fun onCreate() {
        super.onCreate()
        o10.Y1 = Settings.Secure.getString(contentResolver, "android_id") ?: ""
        // cg4.invoke case 12 in original Java: AssetManager.open("pickle/jaum/" + name)
        // -> read all bytes -> close the stream even when parsing throws.
        val assets = applicationContext.assets
        val assetsProvider: (String) -> ByteArray = { name ->
            assets.open("pickle/jaum/" + name).use { stream -> stream.readBytes() }
        }
        if (i56.b == null) i56.b = assetsProvider
        if (p46.d == null) p46.d = assetsProvider
        if (p36.e == null) p36.e = assetsProvider
        val nativeController = v56.B.o(this)
        qce.f(nativeController.c, null, null, rm3(nativeController, null, 17), 3)
        h80.d.putAll(o10.X1)
        val tags = resources.configuration.locales.toLanguageTags()
            .split(',').filter { it.isNotEmpty() }
        pze.b(this, x10.b(null, ArrayList(tags)))
        FirebaseApp.initializeApp(this)
    }
}
