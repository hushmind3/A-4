package defpackage

import android.util.SizeF
import com.pickle.client.R
import com.pickle.client.platform.widget.HomeScreenWidget2x1Provider
import com.pickle.client.platform.widget.HomeScreenWidgetProvider

/** Original widget-size enum, with the 2x1 pre-Android 12 compact-size contract. */
enum class il5(
    @JvmField val a: Class<out HomeScreenWidgetProvider>,
    @JvmField val b: Int,
    @JvmField val c: Int,
    @JvmField val d: WidgetSizePair?
) {
    CELLS_2X2(
        HomeScreenWidgetProvider::class.java,
        R.layout.home_screen_widget,
        R.layout.home_screen_widget_solid,
        null
    ),
    CELLS_2X1(
        HomeScreenWidget2x1Provider::class.java,
        R.layout.home_screen_widget_2x1,
        R.layout.home_screen_widget_2x1_solid,
        WidgetSizePair(SizeF(152.0f, 58.0f), SizeF(120.0f, 54.0f))
    )
}
