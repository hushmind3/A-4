package defpackage

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context

/**
 * Original src/sources/defpackage/pze.java, app-owned part only.
 *
 * The R8 class also contains BouncyCastle GHASH helpers. Those are library
 * code and are intentionally not restored here.
 */
object pze {
    @JvmStatic
    fun b(context: Context, locale: y10) {
        val manager = context.getSystemService(NotificationManager::class.java) ?: return

        val messages = NotificationChannel("messages", iub.c.b(locale)!!, 4)
        val calls = NotificationChannel("calls", iub.a.b(locale)!!, 2).apply {
            setSound(null, null)
            enableVibration(false)
            setShowBadge(false)
        }
        val focus = NotificationChannel("focus", iub.b.b(locale)!!, 2).apply {
            setSound(null, null)
            enableVibration(false)
            setShowBadge(false)
        }
        val taskProgress = NotificationChannel("task_progress", iub.e.b(locale)!!, 4).apply {
            setSound(null, null)
            enableVibration(false)
            setShowBadge(false)
        }
        val system = NotificationChannel("system", iub.d.b(locale)!!, 3)

        for (channel in listOf(messages, calls, focus, taskProgress, system)) {
            manager.createNotificationChannel(channel)
        }
    }
}
