package defpackage

import android.app.Application
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import com.pickle.client.platform.widget.HomeScreenWidgetProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Original: src/sources/defpackage/hl5.java (classes2.dex) and
 * apktool/smali_classes2/hl5.smali.
 *
 * Owns the desired/generated portrait bytes and the home-screen widget
 * callback. The constructor installs i = CoroutineScope(SupervisorJob() +
 * Dispatchers.IO.limitedParallelism(1)) (uhe.b/nye.C/pq3.c.t(1)/zye.a) and
 * replaces HomeScreenWidgetProvider.a with uy(o10) analogue: a lambda that
 * launches hl5.b() on the b scope (og2 case 21 -> g6 case 18).
 *
 * The R8 suspend lambda gl5 is inlined:
 *   gl5 case 0/1 -> hl5.c.a.J(key) on pq3.c (Dispatchers.IO).
 */
class hl5(
    @JvmField val a: Application,
    @JvmField val b: ec3,
    @JvmField val c: oa9,
    @JvmField val d: uy,
) {
    @JvmField var e: Boolean = false
    @JvmField var f: el5? = null
    @JvmField var g: ByteArray? = null
    @JvmField var h: wza? = null
    @JvmField val i: ec3

    init {
        i = zye.a(SupervisorJob() + Dispatchers.IO.limitedParallelism(1))
        HomeScreenWidgetProvider.a = {
            b.launch { this@hl5.b() }
        }
    }

    /**
     * Original hl5.a: return cached bytes, otherwise make oa9.k fetch them and
     * read the disk store again. Both reads run on Dispatchers.IO.
     */
    suspend fun a(str: String): ByteArray? {
        val key = ui1.a(str)
        val cached = withContext(Dispatchers.IO) { c.a.J(key) }
        if (cached != null) return cached
        c.k(str)
        return withContext(Dispatchers.IO) { c.a.J(key) }
    }

    /** Original hl5.b: notify d when home-screen widget presence changes. */
    fun b() {
        val manager = AppWidgetManager.getInstance(a)
        var present = false
        for (provider in il5.entries) {
            val ids = manager.getAppWidgetIds(ComponentName(a, provider.a))
            if (ids.isNotEmpty()) {
                present = true
                break
            }
        }
        if (present == e) return
        e = present
        d.invoke()
    }
}
