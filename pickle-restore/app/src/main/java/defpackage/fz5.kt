package defpackage

import androidx.compose.runtime.mutableStateOf
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlin.Function1
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import java.util.ArrayList
import java.util.concurrent.CancellationException

/**
 * Original: src/sources/defpackage/fz5.java (classes2.dex) and z5b.java.
 *
 * R8 merged a Media3/Coil surface holder with the app's handoff poller. Only
 * the app constructor, state constructor, parse/poll/select methods are
 * restored; `eq5` surface methods and q/k continuation bookkeeping are not app.
 */
data class z5b(
    @JvmField val a: String,
    @JvmField val b: sh5,
    @JvmField val c: String?,
    @JvmField val d: Double?,
    @JvmField val e: String?,
    @JvmField val f: String?,
    @JvmField val g: Double?,
    @JvmField val h: String?,
) {
    override fun toString(): String =
        "Item(name=$a, state=$b, title=$c, requestedAtEpochMs=$d, " +
            "latestLogText=$e, latestLogKind=$f, finishedAtEpochMs=$g, phoneCallId=$h)"
}

class fz5 {
    @JvmField
    var a: Int = 0

    @JvmField
    var b: Boolean = false

    @JvmField
    var c: Any? = null

    @JvmField
    var d: Any? = null

    @JvmField
    var e: Any? = null

    @JvmField
    var f: Any? = null

    @JvmField
    var g: Any? = null

    constructor(scope: ye3, provider: Function1<Any?, Any?>) {
        c = scope
        d = provider
        e = mutableStateOf<Any?>(emptyList<Any?>())
    }

    constructor(first: Set<*>, second: Set<*>, third: Set<*>) {
        c = first
        d = second
        e = third
        f = MutableStateFlow<Any?>(emptyList<Any?>())
        g = ArrayList<Any?>()
    }

    /** Original fz5.a: parse handoff items and publish them. */
    fun a(value: v96) {
        val items = value.h("items")?.b() ?: emptyList()
        val parsed = ArrayList<Any?>()
        for (item in items) {
            val name = item.h("name")?.e()
            var entry: z5b? = null
            if (name != null) {
                val state = e2f.q(item.h("state")?.e())
                if (state != null) {
                    entry = z5b(
                        name,
                        state,
                        item.h("title")?.e(),
                        item.h("requested_at_epoch_ms")?.c(),
                        item.h("latest_log_text")?.e(),
                        item.h("latest_log_kind")?.e(),
                        item.h("finished_at_epoch_ms")?.c(),
                        item.h("phone_call_id")?.e(),
                    )
                }
            }
            if (entry != null) {
                parsed.add(entry)
            }
        }
        (e as lr7).value = parsed
        (f as? Function0<Any?>)?.invoke()
    }

    /** Original fz5.d: drop one id from the pending set. */
    fun d(str: String) {
        val values = h()
        if (values.contains(str)) {
            (f as v0b).value = values - str
        }
    }

    /** Original fz5.f: mark/unmark a pending handoff id. */
    fun f(str: String): Boolean {
        d(str)
        return b
    }

    /** Original fz5.g: newest running/waiting handoff. */
    fun g(): z5b? {
        var current: z5b? = null
        val values = (e as lr7).value as List<*>
        for (element in values) {
            val item = element as z5b
            val state = item.b
            if (state == sh5.RUNNING || state == sh5.WAITING) {
                if (current != null) {
                    val requested = item.d ?: Double.NEGATIVE_INFINITY
                    val previous = current.d ?: Double.NEGATIVE_INFINITY
                    if (requested > previous) {
                        current = item
                    }
                } else {
                    current = item
                }
            }
        }
        return current
    }

    /** Original fz5.h: current pending id list. */
    fun h(): List<*> = (f as v0b).value as List<*>

    /** Original fz5.j: start polling unless a poll job is already active. */
    fun j() {
        if (g != null) {
            b = true
            return
        }
        g = qce.f(c as ye3, null, null, { _, continuation ->
            runCoroutine(continuation as lc3<*>) { m(a) }
        }, 3)
    }

    private fun runCoroutine(
        continuation: lc3<*>,
        block: suspend () -> Any?,
    ): Any? = block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)

    private suspend fun fetch(): v96? {
        val result = suspendCoroutineUninterceptedOrReturn<Any?> { continuation ->
            (d as Function1<Any?, Any?>).invoke(continuation)
        }
        return result as v96?
    }

    /** Original fz5.m: up to three fetches, 1.5s apart, keeping the generation. */
    private suspend fun m(count: Int) {
        var current = count
        var attempt = 0
        while (attempt < 3) {
            val response: v96? = try {
                fetch()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                null
            }
            val expected = a
            if (response != null) {
                if (expected == current) {
                    a(response)
                }
                if (a == current) {
                    g = null
                    if (b) {
                        b = false
                        j()
                    }
                }
                return
            }
            if (expected != current) {
                return
            }
            if (attempt < 2) {
                delay(1500L)
            }
            attempt += 1
        }
        if (a == current) {
            g = null
            if (b) {
                b = false
                j()
            }
        }
    }
}
