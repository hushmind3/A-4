package defpackage

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Original src/sources/defpackage/ii9.java, constructor state only.
 *
 * yj8.b keeps the app-owned ii9 type. The original constructor state is
 * restored with the official flow/job mappings; the 1,700-line request
 * pipeline methods depend on o10 members that the reduced o10 does not own and
 * are intentionally absent.
 */
class ii9(
    @JvmField
    val a: o10,
    @JvmField
    val b: ye3,
) {
    @JvmField
    var c: g8? = null

    @JvmField
    var d: aia? = null

    /** Original m1f.a(null). */
    @JvmField
    val e: v0b = MutableStateFlow<Any?>(null)

    @JvmField
    val f: i59 = e.asStateFlow()

    @JvmField
    var g: Boolean = false

    @JvmField
    var h: Boolean = false

    @JvmField
    var i: g8? = null

    @JvmField
    var j: Boolean = false

    @JvmField
    var k: Boolean = false

    @JvmField
    var l: u7? = null

    @JvmField
    var m: wza? = null

    @JvmField
    var n: wza? = null

    /** Original m1f.a(oi9.a). */
    @JvmField
    val o: v0b = MutableStateFlow<Any?>(oi9.a)

    @JvmField
    val p: i59 = o.asStateFlow()
}
