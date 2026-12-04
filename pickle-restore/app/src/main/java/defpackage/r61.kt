package defpackage

import kotlinx.coroutines.delay
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

// Original: src/sources/defpackage/r61.java; invokeSuspend restored from
// apktool/smali_classes2/r61.smali (all five discriminator paths).
class r61 : h9b, q75 {
    @JvmField val a: Int
    @JvmField var b = 0
    @JvmField var c = false
    @JvmField var d = 0
    @JvmField var e: Any? = null
    @JvmField val f: Any?

    constructor(controller: t61?, uri: String?, foreground: Boolean, generation: Int, completion: lc3<*>?) : super(2, completion) {
        a = 0
        e = controller
        f = uri
        c = foreground
        d = generation
    }

    constructor(provider: f71?, enabled: Boolean, generation: Int, state: c81?, completion: lc3<*>?) : super(2, completion) {
        a = 1
        e = provider
        f = state
        c = enabled
        d = generation
    }

    constructor(enabled: Boolean, phases: lr7?, finished: lr7?, completion: lc3<*>?) : super(2, completion) {
        a = 4
        c = enabled
        e = phases
        f = finished
    }

    fun create(value: Any?, completion: lc3<*>?): lc3<*> = when (a) {
        0 -> r61(e as t61?, f as String?, c, d, completion)
        1 -> r61(e as f71?, c, d, f as c81?, completion)
        else -> r61(c, e as lr7?, f as lr7?, completion)
    }

    override fun invoke(first: Any?, second: Any?): Any? {
        val value = first as ye3?
        return (create(value, second as lc3<*>?) as r61).invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val delayCall: suspend (Long) -> Unit = ::delay
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        when (a) {
            0 -> {
                val controller = e as t61
                when (b) {
                    0 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        val uri = f as String
                        b = 1
                        if (controller.g(this, uri, c) === suspended) return suspended
                    }
                    1 -> CoroutineResultAbi.throwOnFailure(result)
                    else -> {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                }
                if (controller.p == d) {
                    controller.n = null
                    controller.o = false
                }
                return Unit
            }
            1 -> {
                val provider = e as f71
                val state = f as c81
                val answer = when (b) {
                    0 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        b = 1
                        val value = provider.o(c, this)
                        if (value === suspended) return suspended
                        value
                    }
                    1 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        result
                    }
                    else -> {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                } as Boolean
                if (d != state.a) return Unit
                state.c = false
                val effective = java.util.Objects.equals(provider.e(c), true)
                state.i = if (answer && effective) b81.a else if (answer) b81.b else b81.c
                if (java.util.Objects.equals(state.f as Boolean?, c) && (effective || !answer)) {
                    state.f = null
                    state.g = null
                }
                state.f()
                return Unit
            }
            else -> {
                val phases = e as lr7
                var index = when (d) {
                    0 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        if (!c) return Unit
                        0
                    }
                    1 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        b + 1
                    }
                    else -> {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                }
                while (true) {
                    if (index >= (phases.value as List<*>).size) break
                    val phase = (phases.value as List<*>)[index] as kn7
                    val duration = phase.a ?: phase.b ?: 0.0
                    b = index
                    d = 1
                    if (delayCall.startCoroutineUninterceptedOrReturn((duration * 1000.0).toLong(), this) === suspended) return suspended
                    index++
                }
                ((f as lr7).value as b75).invoke()
                return Unit
            }
        }
    }
}
