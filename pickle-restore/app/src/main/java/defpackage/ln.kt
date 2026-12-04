package defpackage

import java.util.concurrent.CancellationException
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlin.Function1
import kotlin.Function2
/**
 * Original: src/sources/defpackage/ln.java (classes2.dex).
 *
 * R8 merged many suspend lambdas into `(Object, int)`. Restored branches:
 * 7 (dictation text callback) and 11 (handoff/scheduled-action navigation).
 * Branch 8 (chat-mirror channel loop) needs the unrestored r11/m11 channel
 * types and is left out. The remaining branches are unrelated app/library
 * coroutines.
 */
class ln : Function2<Any?, Any?, Any?> {
    @JvmField
    val a: Int

    @JvmField
    var b: Int = 0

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

    /** ln(o14, String, Function1, String, b75, lc3, 7). */
    constructor(
        editor: o14,
        languageTag: String?,
        listener: Function1<Any?, Any?>,
        text: String,
        done: b75,
        completion: lc3<*>?,
        branch: Int,
    ) {
        a = branch
        c = editor
        d = languageTag
        e = listener
        f = text
        g = done
    }

    /** ln(q7, String, String, String, String, lc3, 11). */
    constructor(
        router: q7,
        str: String?,
        str2: String?,
        str3: String,
        str4: String?,
        completion: lc3<*>?,
        branch: Int,
    ) {
        a = branch
        c = router
        d = str
        e = str2
        f = str3
        g = str4
    }

    /** Original ln(u18,q92,Function1,Function1,Continuation), app role 8. */
    constructor(observer: u18, database: q92, query: Function1<Any?, Any?>,
        listener: Function1<Any?, Any?>, completion: lc3<*>?) {
        a = 8
        d = observer
        f = database
        e = query
        g = listener
    }

    /** Original ln(c53,v36,v56,Continuation,10): app JAUM portrait upload. */
    constructor(owner: c53, appearance: v36, renderer: v56,
        completion: lc3<*>?, branch: Int) {
        a = branch
        e = owner
        f = appearance
        g = renderer
    }

    override fun invoke(obj: Any?, obj2: Any?): Any? = when (a) {
        10 -> runCoroutine(obj2 as lc3<*>) {
            val owner = e as c53
            val appearance = f as v36
            val renderer = g as v56
            val glyph = appearance.a
            try {
                val pose = j56(null, null, 0.0f, null, null, 0.0f, 0.0f, 0.0f, 0.0f, r46.q, 3071)
                val definition = glyph.a()
                val framing = t46(1.08f * definition.c, definition.d, 0.0f, true, null, 32)
                val bytes = kotlinx.coroutines.suspendCancellableCoroutine<ByteArray?> { waiting ->
                    renderer.l(appearance, pose, framing, 1024, "") { value ->
                        waiting.resumeWith(Result.success(value as ByteArray?))
                        Unit
                    }
                }
                val state = (owner.e.value as u43).l
                if (bytes != null && state.r == kp1.JAUM && c73.o(owner) == appearance) {
                    try {
                        owner.a.N.w(bytes, glyph.a, appearance.b.a, appearance.c?.a ?: "", 5)
                    } catch (error: CancellationException) {
                        throw error
                    } catch (error: com.pickle.client.protocol.account.AccountApiRequestError) {
                        if (error.a == "stale") owner.r = appearance
                    } catch (_: Exception) {
                    }
                }
                Unit
            } finally {
                owner.q = null
                if (!owner.x && c73.o(owner) != appearance) c73.E(owner)
            }
        }

        8 -> runCoroutine(obj2 as lc3<*>) {
            val observer = d as u18
            val database = f as q92
            val query = e as Function1<Any?, Any?>
            val listener = g as Function1<Any?, Any?>
            val iterator = observer.c.iterator()
            while (iterator.hasNext()) {
                iterator.next()
                val value = try {
                    database.x(query)
                } catch (error: CancellationException) {
                    throw error
                } catch (_: Throwable) {
                    if (database.h) break
                    kotlinx.coroutines.delay(1000L)
                    observer.c.trySend(Unit)
                    continue
                }
                listener.invoke(value)
            }
            Unit
        }

        7 -> runCoroutine(obj2 as lc3<*>) {
            val editor = c as o14
            val languageTag = d as String?
            val listener = e as Function1<Any?, Any?>
            val text = f as String
            val done = g as b75
            val merged = object : Function1<Any?, Any?> {
                override fun invoke(value: Any?): Any? {
                    val piece = value as String
                    var result = text
                    if (piece.isNotEmpty()) {
                        val last = if (text.isEmpty()) null else text[text.length - 1]
                        result = if (last == null || last.isWhitespace() || Character.isSpaceChar(last)) {
                            text + piece
                        } else {
                            "$text $piece"
                        }
                    }
                    listener.invoke(result)
                    return Unit
                }
            }
            val finished = object : b75 {
                override fun invoke(): Any? = done.invoke()
            }
            suspendCoroutineUninterceptedOrReturn<Any?> { continuation ->
                editor.e(languageTag, bp3(12, merged, finished), continuation)
            }
            Unit
        }
        11 -> runCoroutine(obj2 as lc3<*>) {
            try {
                (c as q7).v(
                    d as String,
                    e as String,
                    f as String,
                    g as String?,
                )
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                // The original navigation coroutine swallows transport errors.
            }
            Unit
        }
        else -> throw IllegalStateException("ln case $a is not restored")
    }

    private fun runCoroutine(
        continuation: lc3<*>,
        block: suspend () -> Any?,
    ): Any? = block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)
}
