package defpackage

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import kotlin.Function0
/**
 * Original src/sources/defpackage/t10.java, app-facing part only.
 *
 * t10 is an R8-merged class. The app reaches the no-arrangement state held by
 * xr2.a and calls Q()/R() from PickleApplication; those three methods plus the
 * three instance fields they use are restored here. The static singleton and
 * media/library members are not app state and are intentionally absent.
 */
class t10 {
    @JvmField
    var a: Any? = null

    @JvmField
    var b: Any? = null

    @JvmField
    var c: Any? = null

    /** Original t10.Q(): split the language tags and drop empty entries. */
    fun Q(): ArrayList<String> {
        val languageTags = c0().toLanguageTags()
        val parts = languageTags.split(',')
        val result = ArrayList<String>()
        for (part in parts) {
            if (part.length > 0) {
                result.add(part)
            }
        }
        return result
    }

    /** Original t10.R(): stored override before 33, LocaleManager afterwards. */
    fun R(): String? {
        if (Build.VERSION.SDK_INT < 33) {
            return (a as Function0<*>).invoke() as String?
        }
        val localeManager =
            (c as Context).getSystemService(LocaleManager::class.java)
                ?: return null
        val applicationLocales = localeManager.applicationLocales ?: return null
        if (applicationLocales.isEmpty) {
            return null
        }
        return applicationLocales[0].language
    }

    /** Original t10.I(): current room/screen state held by the snapshot slot. */
    fun I(): bl2? = (b as lr7).value as bl2?

    /** Original t10.c0(): LocaleManager system locales, else the process default. */
    fun c0(): LocaleList {
        if (Build.VERSION.SDK_INT >= 33) {
            val localeManager =
                (c as Context).getSystemService(LocaleManager::class.java)
            val systemLocales = localeManager?.systemLocales
            if (systemLocales != null) {
                return systemLocales
            }
        }
        return LocaleList.getDefault()
    }
}
