package defpackage

import kotlinx.coroutines.flow.MutableStateFlow

// Source: src/sources/defpackage/o14.java
// Entry e/m14 is restored from Smali; finish f remains in the reference.
// Restores constructor, stop/reset, active-state predicate and observable state transitions.
class o14(
    @JvmField val a: q75?,
    @JvmField val b: Function1<Any?, Any?>?,
    @JvmField val c: Function1<Any?, Any?>?,
    @JvmField val d: b75?,
    @JvmField val e: Function1<Any?, Any?>?,
    @JvmField val f: v14
) {
    @JvmField val g: v0b = MutableStateFlow<Any?>(l14.a)
    @JvmField val h: v0b = g
    @JvmField var i: Int = 0
    @JvmField var j: Boolean = false
    @JvmField var k: Boolean = false
    @JvmField var l: String = ""
    @JvmField var m: bp3? = null

    fun a(discardPending: Boolean) {
        if (c() == l14.a) return
        i += 1
        j = false
        val pending = if (discardPending) "" else l
        val listener = m
        if (pending.isNotEmpty() && listener != null) {
            (listener.b as Function1<Any?, Any?>).invoke(pending)
        }
        m = null
        l = ""
        d(l14.a)
        d!!.invoke()
        c!!.invoke(false)
    }

    fun b(): Boolean = when (c()) {
        l14.a -> false
        l14.b -> j
        l14.c -> true
        l14.d -> false
        else -> error("Unknown original dictation state")
    }

    fun c(): l14 = g.value as l14

    fun d(state: l14) {
        g.value = state
    }

    /** Original o14.e / m14; first callback's result is discarded in Smali. */
    fun e(language: String?, listener: bp3?, completion: lc3<*>?): Any? {
        val state = if (completion is m14 && (completion.d and Int.MIN_VALUE) != 0) {
            completion.apply { d -= Int.MIN_VALUE }
        } else m14(this, completion)
        var result = state.b
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val generation: Int
        when (state.d) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                if (c() != l14.a) return false
                i++
                generation = i
                d(l14.b)
                l = ""
                m = listener
                state.a = generation
                state.d = 1
                a!!.invoke(language, state)
                result = true
            }
            1, 2 -> {
                generation = state.a
                CoroutineResultAbi.throwOnFailure(result)
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        if (state.d == 1) {
            if (!(result as Boolean)) {
                if (i == generation) {
                    m = null
                    d(l14.a)
                }
                return false
            }
            if (i != generation) {
                c!!.invoke(false)
                return false
            }
            j = true
            k = true
            d!!.invoke()
            state.a = generation
            state.d = 2
            result = e!!.invoke(state)
            if (result === suspended) return suspended
        }
        val started = result as Boolean
        if (i != generation) return false
        if (started && k) {
            d(l14.c)
            return true
        }
        j = false
        m = null
        d(l14.a)
        d!!.invoke()
        c!!.invoke(true)
        return false
    }
}

/** Original m14.java: fields and resumption of o14.e. */
class m14(@JvmField val c: o14, completion: lc3<*>?) : mc3(completion) {
    @JvmField var a = 0
    @JvmField var b: Any? = null
    @JvmField var d = 0
    override fun invokeSuspend(value: Any?): Any? {
        b = value
        d = d or Int.MIN_VALUE
        return c.e(null, null, this)
    }
}
