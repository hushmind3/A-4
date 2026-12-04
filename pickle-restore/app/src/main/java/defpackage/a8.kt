package defpackage

import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn

import java.util.LinkedHashSet
import kotlin.Function2
/**
 * Original: src/sources/defpackage/a8.java, apktool/smali_classes2/a8.smali.
 *
 * R8 merged eighteen unrelated suspend lambdas into this class. Only the
 * app-owned cases with an active call site are restored:
 *
 * - case 4: c53 scheduled-action refresh.
 * SDK case 1 belongs to AndroidX Core Telecom CallSession; its implementation
 * is supplied by the installed core-telecom library, not by this app class.
 * - case 16: jva.B batch relationship refresh; runs jva.J and, when the
 *   generation still matches, clears the in-flight job and flushes the
 *   pending set (smali 1743-1936).
 * - case 17: jva.refreshProfile generation bookkeeping; runs
 *   jva.c(gua::c) and stores the returned activity count in jva.H when the
 *   generation and the re-entrancy guards still match (smali 1552-1741).
 *
 * Omitted cases (library-merged, no active caller):
 * 0 g8 close hook, 2 mj1 list map, 3/15 ur/g9a media lambdas, 5 qc
 * request lambdas, 6 iw3/hv3, 7 f24, 8 msb/lsb codec config, 9 zz6, 10 li8,
 * 11 android.location.Geocoder lookup (pk8 unrestored), 12/13 pv8 avatar
 * decode (pv8.e method and s8/tq1 decode lambdas are unrestored), 14 LiveKit
 * SessionDescription (io.livekit.android.room.a).
 *
 * Neither omitted nor restored cases are stubbed: the class only declares the
 * constructors and switch arms that have a restored body.
 */
class a8(
    @JvmField var d: Any?,
    @JvmField var c: Int,
    @JvmField var e: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), Function2<Any?, Any?, Any?> {

    @JvmField
    var b: Int = 0

    /** a8(Object, Object, int, lc3, int): case 16 (jva, LinkedHashSet, int). */
    constructor(
        host: Any?,
        values: Any?,
        generation: Int,
        completion: lc3<*>?,
        branch: Int,
    ) : this(host, generation, values, completion, branch)

    fun create(obj: Any?, continuation: lc3<*>?): lc3<*> = when (a) {
        4 -> a8(d, e, c, continuation, 4)
        16 -> a8(d, e, c, continuation, 16)
        else -> a8(d, c, e, continuation, 17)
    }

    override fun invoke(obj: Any?, obj2: Any?): Any? {
        val scope = obj as ye3
        val continuation = obj2 as lc3<*>
        return (create(scope, continuation) as a8).invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        return when (a) {
            4 -> {
                val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
                when (b) {
                    0 -> {
                        CoroutineResultAbi.throwOnFailure(result)
                        try {
                            b = 1
                            if (k83.D(d as c53, e as String, emptyMap<String, Any?>(), c, this) === suspended) return suspended
                        } catch (error: java.util.concurrent.CancellationException) {
                            throw error
                        } catch (_: Exception) {
                            // Original scheduled-action refresh ignores request failures.
                        }
                    }
                    1 -> {
                        try {
                            CoroutineResultAbi.throwOnFailure(result)
                        } catch (error: java.util.concurrent.CancellationException) {
                            throw error
                        } catch (_: Exception) {
                        }
                    }
                    else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                Unit
            }
            16 -> invokeBatchRefresh(result)
            else -> invokeProfileRefresh(result)
        }
    }

    /** Case 16: jva.B batch relationship refresh. */
    private fun invokeBatchRefresh(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val host = d as jva
        val generation = c
        var value = result
        try {
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(value)
                    val values = e as LinkedHashSet<*>
                    b = 1
                    value = host.J(values, generation, this)
                    if (value === suspended) return suspended
                }
                1 -> CoroutineResultAbi.throwOnFailure(value)
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
        } catch (error: Throwable) {
            flushBatch(host, generation)
            throw error
        }
        flushBatch(host, generation)
        return Unit
    }

    private fun flushBatch(host: jva, generation: Int) {
        if (host.R != generation) return
        host.N = null
        host.O = emptySet()
        if (host.P.isNotEmpty()) host.B(host.O)
    }

    /** Case 17: jva.refreshProfile generation bookkeeping. */
    private fun invokeProfileRefresh(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val host = d as jva
        val transport = e as gua
        val generation = c
        var value = result
        when (b) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(value)
                b = 1
                value = host.c({ continuation: lc3<*> -> transport.c(continuation) }, this)
                if (value === suspended) return suspended
            }
            1 -> CoroutineResultAbi.throwOnFailure(value)
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }

        val count = if (CoroutineResultAbi.isFailure(value)) null else value as Int?
        if (count != null && !host.J && host.K <= 0 && generation == host.I) {
            host.H.N(count, jva.b0[15])
        }
        return Unit
    }
}
