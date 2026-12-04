package defpackage

import kotlinx.coroutines.CompletableDeferred as yy2

import androidx.compose.runtime.mutableLongStateOf
import java.util.ArrayList
import androidx.compose.runtime.mutableStateOf

// Source: src/sources/defpackage/lo2.java — dictation UI/session owner
class lo2(scope: ec3, session: o10, callback: p9, provider: Function1<Any?, Any?>, source: uq1) {
    @JvmField val a = xn6()
    @JvmField var b = false
    @JvmField val c = li8(scope, source, a)
    @JvmField val e = fz5(scope, provider)
    @JvmField val f = hr1(scope).apply { c = iz(session, null, 17) }
    @JvmField val g: lr7 = mutableStateOf<Any?>(null)
    @JvmField var h: String? = null
    @JvmField var i: o14? = null
    @JvmField var j: yy2<Any?>? = null
    @JvmField var k = false
    @JvmField var l: wza? = null
    @JvmField val m = ArrayList<Any?>()
    @JvmField val n: lq7 = mutableLongStateOf(0L)
    @JvmField val o = wm2()
    @JvmField val p = wm2()
    @JvmField val q = wm2()
    @JvmField val r = wm2()
    @JvmField val s = wm2()
    @JvmField val t = wm2()
    @JvmField val u: lq7 = mutableLongStateOf(0L)
    @JvmField val v: lq7 = mutableLongStateOf(0L)
    @JvmField val w: lq7 = mutableLongStateOf(0L)
    @JvmField val x: lq7 = mutableLongStateOf(0L)
    @JvmField val y: lq7 = mutableLongStateOf(0L)
}
