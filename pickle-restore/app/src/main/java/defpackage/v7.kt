package defpackage

import android.app.Application

/**
 * Original src/sources/defpackage/v7.java, app-facing constructors only.
 *
 * o10 builds case 29 (application, t8, uy, uy); MainActivity reads/clears f.
 * zz9 builds case 25 (zz9) through the original constructor. Other cases are
 * R8-merged library state and are not app state.
 */
class v7 {
    @JvmField
    val a: Int

    @JvmField
    var b: Any? = null

    @JvmField
    var c: Any? = null

    @JvmField
    var d: Any? = null

    @JvmField
    var e: Any? = null

    @JvmField
    var f: Any? = null

    fun F(time: Long, success: Boolean, continuation: mc3): Any? =
        v7_support.F(this, time, success, continuation)

    /** Original v7(Application, t8, uy, uy): case 29. */
    constructor(application: Application, t8Var: t8, uyVar: uy, uyVar2: uy) {
        a = 29
        t8Var.javaClass
        b = application
        c = t8Var
        d = uyVar
        e = uyVar2
    }

    /** Original v7(zz9): case 25. */
    constructor(zz9Var: zz9) {
        a = 25
        f = zz9Var
        b = HashSet<Any?>()
        c = ArrayList<Any?>()
    }
}
