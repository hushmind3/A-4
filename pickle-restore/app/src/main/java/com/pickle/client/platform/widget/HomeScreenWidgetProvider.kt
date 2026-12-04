package com.pickle.client.platform.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.os.Build
import android.os.Bundle
import defpackage.il5
import defpackage.HomeScreenWidgetRender

/** The Android widget lifecycle and update path, distinct from the UI server. */
open class HomeScreenWidgetProvider : AppWidgetProvider() {
    companion object {
        @JvmField @Volatile var a: (() -> Unit)? = null
    }

    open fun a(): il5 = il5.CELLS_2X2

    final override fun onAppWidgetOptionsChanged(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int,
        newOptions: Bundle
    ) {
        if (a().d == null || Build.VERSION.SDK_INT >= 31) return
        appWidgetManager.updateAppWidget(
            appWidgetId,
            HomeScreenWidgetRender.m(context, a(), HomeScreenWidgetRender.e(context), newOptions)
        )
    }

    final override fun onDisabled(context: Context) {
        a?.invoke()
    }

    final override fun onEnabled(context: Context) {
        a?.invoke()
    }

    final override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val snapshot = HomeScreenWidgetRender.e(context)
        for (widgetId in appWidgetIds) {
            val options = appWidgetManager.getAppWidgetOptions(widgetId)
            appWidgetManager.updateAppWidget(
                widgetId, HomeScreenWidgetRender.m(context, a(), snapshot, options)
            )
        }
    }
}
