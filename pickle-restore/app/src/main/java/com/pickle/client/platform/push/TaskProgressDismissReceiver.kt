package com.pickle.client.platform.push

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.SystemClock

class TaskProgressDismissReceiver : BroadcastReceiver() {
    companion object { const val a: Int = 0 }
    override fun onReceive(context: Context, intent: Intent) {
        val displayId = intent.getStringExtra("display_id") ?: return
        if (displayId.isEmpty() || SystemClock.elapsedRealtime() >= intent.getLongExtra("expires_at", Long.MAX_VALUE)) return
        val preferences = context.applicationContext.getSharedPreferences("task_progress_notifications", Context.MODE_PRIVATE)
        val editor = preferences.edit()
        val dismissed = LinkedHashSet(preferences.getStringSet("dismissed", null) ?: emptySet())
        dismissed.add(displayId)
        editor.putStringSet("dismissed", dismissed).apply()
    }
}
