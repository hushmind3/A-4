package defpackage

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

import java.util.ArrayList

class n81(c53Var: c53?, o10Var: o10?) {
    @JvmField val a: zv1 = zv1(c53Var, o10Var)
    @JvmField val b: v0b = MutableStateFlow<Any?>(0L)
    @JvmField val c: v0b = MutableStateFlow<Any?>(0L)
    @JvmField val d: v0b = MutableStateFlow<Any?>(0L)
    @JvmField val e: i59 = b.asStateFlow()
    @JvmField val f: i59 = c.asStateFlow()
    @JvmField val g: i59 = d.asStateFlow()
    @JvmField var h: f81? = null
    @JvmField var i: f81? = null
    @JvmField var j: Boolean = false
    @JvmField var k: Boolean = false
    @JvmField var l: Boolean = false
    @JvmField var m: Boolean = false
    @JvmField var n: wza? = null
    @JvmField var o: Boolean = false
    @JvmField var p: Boolean = false
    @JvmField var q: Boolean = false
    @JvmField var r: Boolean = false
    @JvmField val s: v0b = MutableStateFlow<Any?>(false)
    @JvmField val t: v0b = MutableStateFlow<Any?>(false)
    @JvmField val u: v0b = MutableStateFlow<Any?>(null)
    @JvmField val v: ArrayList<Any?> = ArrayList()

    fun a() {
        val flow = this.b
        flow.value = (flow.value as Number).toLong() + 1L
    }
}
