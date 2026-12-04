package defpackage

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import com.pickle.client.platform.widget.HomeScreenWidgetProvider

/** Original iz9.java: store refresh and Android home-screen widget pinning. */
class iz9(@JvmField val a: Int) : Function3<Any?, Any?, Any?, Any?> {
    /** Original 3-argument synthetic coroutine action constructor. */
    @Suppress("UNUSED_PARAMETER")
    constructor(arity: Int, completion: Any?, mode: Int) : this(mode)

    /** Original iz9.invoke casts the host; payload and continuation are ignored. */
    override fun invoke(first: Any?, second: Any?, third: Any?): Any? =
        invoke(first as aia)

    fun invoke(context: aia): Any {
        if(a==0) {
            val store=context.a.M0
            if(store.m) {
                val pending=store.g
                if(pending.a.isNotEmpty() || pending.b.isNotEmpty()) {
                    store.m=false
                    store.c()
                    val snapshot=store.g
                    store.t?.cancel(null)
                    store.t=qce.f(store.b,null,null,em6(store,snapshot,null,21),3)
                }
            }
            return zx5.e
        }
        val application=context.a.a
        val manager=AppWidgetManager.getInstance(application)
        val pinned=manager.isRequestPinAppWidgetSupported &&
            manager.requestPinAppWidget(ComponentName(application,HomeScreenWidgetProvider::class.java),null,null)
        return if(pinned) zx5.e else e2f.n("pin_unsupported")
    }
}
