package defpackage

import kotlin.jvm.functions.Function1

/**
 * Original src/sources/defpackage/ma.java: interpreter mount/action context.
 *
 * The active action path (ja.e) reaches only these fields. The remaining
 * interpreter fields and the 4502-unit a() method are restored with the
 * action runner work; they are not replaced by defaults here.
 */
class ma {
    @JvmField
    var c: i9? = null

    @JvmField
    var g: xd0? = null

    @JvmField
    var h: pz5? = null

    @JvmField
    var i: Function1<String, Any?>? = null

    /**
     * Original ma.i schedules the action list through the 4502-unit a()
     * interpreter loop, which is not restored yet. Failing loudly here keeps
     * m21's action contract typed without inventing a partial interpreter.
     */
    fun i(list: List<*>, expressions: eo4): Long? =
        throw IllegalStateException("ma.i requires the unrestored ma.a action runner")

    /** Original ma.f: schedule a list of actions through i(). */
    fun f(list: List<*>, expressions: eo4) {
        i(list, expressions)
    }
}
