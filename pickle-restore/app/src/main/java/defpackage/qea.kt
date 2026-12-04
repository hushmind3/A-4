package defpackage

/**
 * Kotlin restoration of the traced phone call session state holder.
 * Source and branch18 snapshot SHA: 1665b0ae0006d23f65f6ccfb6ca47879cf1912ed.
 */
class qea {
    @JvmField var a: uga? = null
    @JvmField var b: on4? = null
    @JvmField var c: Boolean = false
    @JvmField var d: Boolean = false
    @JvmField var e: Boolean = false
    @JvmField var f: yg9? = null
    @JvmField var g: yg9? = null
    @JvmField var h: Boolean = false
    @JvmField var i: Boolean = false
    @JvmField var j: Boolean = false
    @JvmField var k: String? = null
    @JvmField var l: Boolean = false
    @JvmField var m: Boolean? = null
    @JvmField var n: String? = null
    @JvmField var o: eha? = null
    @JvmField var p: xn4? = null
    @JvmField var q: Boolean = false
    @JvmField var r: Boolean = false
    @JvmField var s: Boolean = false
    @JvmField var t: o35? = null
    @JvmField var u: o35? = null
    @JvmField var v: ok9? = null

    fun a(arrayList: ArrayList<Any?>?) {
        val reason = p ?: return
        arrayList!!.add(ffa(pn4.ABANDONED, reason))
        p = null
    }

    fun b(delay: Double, arrayList: ArrayList<Any?>?) {
        if (!q) {
            g(arrayList)
            return
        }
        a = kga.a
        val retryDelay = t!!.a((v!!.invoke() as Number?)!!.toDouble(), delay, o!!.g)
        arrayList!!.add(jfa(fia.a, retryDelay))
    }

    fun c(reason: xn4?, arrayList: ArrayList<Any?>?) {
        d(reason, arrayList)
        if (q) {
            k(arrayList)
        } else {
            g(arrayList)
        }
    }

    fun d(reason: xn4?, arrayList: ArrayList<Any?>?) {
        p = reason
        b = on4.a
        arrayList!!.add(zea.a)
        arrayList.add(jfa(fia.c, o!!.c))
        arrayList.add(jfa(fia.d, o!!.d))
    }

    fun e(arrayList: ArrayList<Any?>?) {
        val awaitingAgent = iga.a
        a = awaitingAgent
        r = false
        u!!.a = 0
        arrayList!!.add(vea(fia.a))
        m(arrayList)
        n(arrayList)
        if (a == awaitingAgent) {
            arrayList.add(jfa(fia.b, j(0.0)))
        }
    }

    fun f(arrayList: ArrayList<Any?>?) {
        a = qga.a
        b = on4.a
        d = false
        g = yg9.NONE
        h = false
        l()
        val reason = p
        if (reason != null) {
            arrayList!!.add(ffa(pn4.STANDBY, reason))
            p = null
        }
        arrayList!!.add(ifa.a)
    }

    fun g(arrayList: ArrayList<Any?>?) {
        a = tga.a
        arrayList!!.add(jfa(fia.a, o!!.f))
    }

    fun h(): Boolean {
        val state = a
        return state == pga.a || state == mga.a || state == kga.a ||
            state == iga.a || state == jga.a || state == tga.a
    }

    fun i(arrayList: ArrayList<Any?>?) {
        a(arrayList)
        arrayList!!.add(uea.a)
        arrayList.add(xea.a)
        f(arrayList)
    }

    fun j(delay: Double): Double = u!!.a((v!!.invoke() as Number?)!!.toDouble(), delay, o!!.g)

    fun k(arrayList: ArrayList<Any?>?) {
        a = pga.a
        val connectionType = f
        h = connectionType == yg9.NONE
        g = connectionType
        arrayList!!.add(gfa(oha.a, connectionType!!))
    }

    fun l() {
        i = false
        r = false
    }

    fun m(arrayList: ArrayList<Any?>?) {
        val name = k
        if (j && name != null && (a == iga.a || a == nga.a)) {
            val pending = m
            if (pending != null) {
                m = null
                n = name
                arrayList!!.add(hfa(pending))
            } else {
                if (name == n) return
                n = name
                arrayList!!.add(hfa(false))
            }
        }
    }

    fun n(arrayList: ArrayList<Any?>?) {
        if (i) {
            if (j && k == null) return
            a = nga.a
            b = on4.a
            r = false
            arrayList!!.add(vea(fia.b))
            arrayList.add(vea(fia.a))
            arrayList.add(vea(fia.c))
            arrayList.add(vea(fia.d))
            arrayList.add(jfa(fia.e, o!!.e))
            val reason = p
            if (reason != null) {
                arrayList.add(ffa(pn4.ESTABLISHED, reason))
                p = null
            }
            arrayList.add(yea(d))
            d = true
        }
    }
}
