package defpackage

import kotlinx.coroutines.CompletableDeferred as yy2

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

import android.content.Context
import android.speech.SpeechRecognizer

// Original: src/sources/defpackage/c81.java and apktool/smali_classes2/c81.smali.
// R8 merged the two original object layouts; their shared fields are intentionally retained.
class c81 {
    @JvmField var a = 0
    @JvmField var b = false
    @JvmField var c = false
    @JvmField val d: Any?
    @JvmField var e: Any? = null
    @JvmField var f: Any? = null
    @JvmField var g: Any? = null
    @JvmField var h: Any? = null
    @JvmField var i: Any? = null
    @JvmField var j: Any? = null
    @JvmField var k: Any? = null
    @JvmField var l: Any? = null
    @JvmField var m: Any? = null

    constructor(scope: ec3?) {
        d = scope
        f = true
        b = true
        i = b81.a
        val first = MutableStateFlow<Any?>(true)
        j = first
        l = first.asStateFlow()
        val second = MutableStateFlow<Any?>(false)
        k = second
        m = second.asStateFlow()
    }

    constructor(context: Context?) {
        d = context
        j = ""
        k = ""
        l = ""
    }

    fun a() {
        a++
        (h as wza?)?.cancel(null)
        h = null
        c = false
        g = null
        i = b81.a
    }

    fun b(completion: mc3): Any? {
        val state = if (completion is s04 && completion.d and Int.MIN_VALUE != 0) {
            completion.d -= Int.MIN_VALUE
            completion
        } else s04(this, completion)
        val generation: Int
        when (state.d) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(state.b)
                val recognizer = i as SpeechRecognizer? ?: return l34.c
                generation = a
                c = true
                try {
                    recognizer.stopListening()
                } catch (_: RuntimeException) {
                    b = true
                }
                if (!b) {
                    val pending = yy2<Any?>(null)
                    m = pending
                    val wait = p91(pending, null, 1)
                    state.a = generation
                    state.d = 1
                    if (doe.g(3000L, wait, state) === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
                    // Smali cond_4 -> goto_2 also clears m on immediate completion.
                    m = null
                }
            }
            1 -> {
                generation = state.a
                CoroutineResultAbi.throwOnFailure(state.b)
                m = null
            }
            else -> {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
        }
        if (generation != a) return l34.c
        h()
        return l34(t1f.b(k as String, l as String), b)
    }

    fun c(provider: f71?, value: Boolean) {
        g = value
        c = true
        val generation = a + 1
        a = generation
        val job = qce.f(d as ec3?, null, cf3.b, r61(provider, value, generation, this, null), 1)
        h = job
        job.start()
    }

    fun d() {
        val first = j as v0b
        val effective = (f as Boolean?) ?: (e as f71?)?.e(true) ?: true
        first.value = effective
        val second = k as v0b
        val provider = e as f71?
        second.value = provider != null && provider.c() && (f as Boolean?) == null
    }

    fun e(generation: Int, text: String?, final: Boolean, complete: Boolean) {
        if (generation != a) return
        if (text != null) {
            var current = text
            if (final) {
                k = t1f.b(k as String, current)
                current = ""
                l = ""
            } else {
                l = current
            }
            val callback = e as x14?
            if (callback != null) callback.invoke(t1f.b(k as String, current))
        }
        if (complete) {
            b = true
            (m as yy2<Any?>?)?.complete(Unit)
            if (c) return
            (f as y14?)?.invoke()
        }
    }

    fun f() {
        val provider = e as f71?
        if (provider != null && provider.c() && !c) {
            if (b) {
                b = false
                if (provider.m()) f = false
            }
            val request = f as Boolean?
            if (request != null) {
                val satisfied = java.util.Objects.equals(provider.e(request), true)
                when ((i as b81).ordinal) {
                    0 -> if (satisfied) {
                        f = null
                        g = null
                    } else c(provider, request)
                    1 -> if (request != (g as Boolean?)) c(provider, request)
                    2 -> if (!satisfied) c(provider, request)
                    else -> throw NoWhenBranchMatchedException()
                }
            }
        }
        d()
    }

    fun g(provider: f71, accepted: Boolean) {
        if (provider !== (e as f71?)) return
        if (accepted) {
            if (!c && (i as b81) === b81.b && java.util.Objects.equals(f as Boolean?, g as Boolean?)) {
                f = null
                g = null
            }
            i = b81.a
        }
        f()
    }

    fun h() {
        val recognizer = i as SpeechRecognizer? ?: return
        i = null
        a++
        try {
            if (!b) recognizer.cancel()
            recognizer.destroy()
        } catch (_: RuntimeException) {
        }
    }
}
