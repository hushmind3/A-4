package com.pickle.client.platform.audio

import android.app.Notification
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.graphics.drawable.Icon
import android.os.IBinder
import android.util.Log
import com.pickle.client.R
import defpackage.b75
import defpackage.pze
import defpackage.y10

/** Original CALL_UPDATE / CALL_HANG_UP actions and foreground notification. */
class CallForegroundService : Service() {
    companion object {
        @JvmField var a: b75? = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    @Suppress("DEPRECATION")
    override fun onDestroy() {
        stopForeground(1)
        super.onDestroy()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            "com.pickle.client.platform.audio.CALL_HANG_UP" -> a?.invoke()
            "com.pickle.client.platform.audio.CALL_UPDATE" -> {
                val characterName = intent.getStringExtra("character_name")
                    ?: return START_NOT_STICKY
                val connectedAt = if (intent.hasExtra("connected_at")) {
                    intent.getLongExtra("connected_at", 0L)
                } else null
                val status = intent.getStringExtra("status_label") ?: ""
                val muted = intent.getBooleanExtra("muted", false)
                val mutedLabel = intent.getStringExtra("muted_label") ?: ""
                val hangUpLabel = intent.getStringExtra("hang_up_label") ?: ""

                pze.b(this, y10.c)
                val activityIntent = packageManager
                    .getLaunchIntentForPackage(packageName)?.addFlags(805306368)
                val openActivity = activityIntent?.let {
                    PendingIntent.getActivity(this, 0, it, 201326592)
                }
                val hangUp = PendingIntent.getService(
                    this, 1,
                    Intent(this, CallForegroundService::class.java)
                        .setAction("com.pickle.client.platform.audio.CALL_HANG_UP"),
                    201326592
                )
                val icon = Icon.createWithResource(this, R.drawable.ic_call_notification)
                val builder = Notification.Builder(this, "calls")
                    .setSmallIcon(icon)
                    .setContentTitle(characterName)
                    .setOngoing(true)
                    .setOnlyAlertOnce(true)
                    .setCategory("call")
                    .setVisibility(1)
                    .addAction(Notification.Action.Builder(icon, hangUpLabel, hangUp).build())
                if (openActivity != null) builder.setContentIntent(openActivity)
                if (connectedAt != null) {
                    builder.setWhen(connectedAt)
                        .setShowWhen(true)
                        .setUsesChronometer(true)
                    if (muted) builder.setContentText(mutedLabel)
                } else {
                    builder.setContentText(
                        if (muted) "$status · $mutedLabel" else status
                    )
                }
                val notification = builder.build()
                var failure: Exception? = null
                // Original Smali tries 132, then 128, then the 2-argument fallback.
                for (serviceType in listOf<Int?>(132, 128, null)) {
                    try {
                        if (serviceType == null) {
                            startForeground(4001, notification)
                        } else {
                            startForeground(4001, notification, serviceType)
                        }
                        return START_NOT_STICKY
                    } catch (e: Exception) {
                        failure = e
                    }
                }
                Log.w(
                    "CallForegroundService",
                    "foreground start refused (${failure?.javaClass?.simpleName}): " +
                        "stopping without a call notification"
                )
                stopSelf()
            }
        }
        return START_NOT_STICKY
    }
}
