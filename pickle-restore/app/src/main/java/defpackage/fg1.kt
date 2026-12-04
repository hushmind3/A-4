package defpackage

import android.app.Application
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.sync.Semaphore

/**
 * Original src/sources/defpackage/fg1.java, app case (Application, vz).
 *
 * The constructed member is the foreground tracker: f is a one-permit
 * semaphore, g is a MutableStateFlow toggled by the process lifecycle
 * observer, and c/d/e/h stay as the original public slots. The CameraX
 * constructor and the Koin/DI constructors are not app state for this path.
 */
class fg1(application: Application, vzVar: vz) {
    @JvmField
    val a: Application

    @JvmField
    val b: vz

    @JvmField
    var c: Any? = null

    @JvmField
    var d: Any? = null

    @JvmField
    var e: String? = null

    @JvmField
    val f: Semaphore

    @JvmField
    val g: v0b

    @JvmField
    var h: Any? = null

    fun j(status: gh8, continuation: lc3<*>): Any? =
        fg1_support.j(this, status, continuation as mc3)

    init {
        a = application
        b = vzVar

        // Original fg1.java initializes the merged bs7 semaphore with one permit.
        f = Semaphore(1)

        // Original m1f.a(Boolean.FALSE).
        g = MutableStateFlow<Any?>(false)

        // Original hu8.X.f.a(new g00(this, 2)): process foreground flag.
        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStart(owner: LifecycleOwner) {
                    g.value = true
                }

                override fun onStop(owner: LifecycleOwner) {
                    g.value = false
                }
            },
        )
    }
}
