package defpackage

import android.content.Context
import androidx.activity.result.ActivityResultLauncher
import java.io.File
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Original src/sources/defpackage/pv8.java, app-facing state only.
 *
 * o10 constructs pv8(application, ec3) and MainActivity reads/clears the
 * g/h/i slots. The state value uses the app-owned mv8 data class; its
 * coroutine entry points (a/c) depend on unrestored coroutine/image types and
 * are intentionally absent.
 */
class pv8(
    @JvmField
    val a: Context,
    @JvmField
    val b: ec3,
) {
    @JvmField
    val c: v0b = MutableStateFlow<Any?>(mv8())

    @JvmField
    val d: i59 = c.asStateFlow()

    @JvmField
    var e: Any? = null

    @JvmField
    var f: Int = 0

    @JvmField
    var g: Any? = null

    @JvmField
    var h: ActivityResultLauncher<*>? = null

    @JvmField
    var i: ActivityResultLauncher<*>? = null

    @JvmField
    var j: File? = null
}
