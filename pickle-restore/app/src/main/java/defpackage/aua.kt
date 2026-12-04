package defpackage

import kotlin.Function2
import kotlinx.coroutines.CompletableDeferred

/**
 * Original: src/sources/defpackage/aua.java, apktool/smali_classes2/aua.smali.
 *
 * R8 merged six unrelated suspend lambdas into this one class. Only the
 * app-owned case with an active call site is restored:
 *
 * - case 1: single-user relationship refresh started by jva.G. The body
 *   suspends on jva.t(transport, userId) and completes the caller's deferred
 *   with that result (smali 2269-2399).
 *
 * Omitted cases (all reached only through constructors that no active source
 * calls):
 * - case 0: relationship batch refresh started by jva.J. Body is available in
 *   smali 2402-3107 but needs the unrestored app classes qva/rva/mta/lta and
 *   gua.d/e (jva.J itself is still omitted).
 * - case 2 / case 3: Compose pointer-input lambdas (ip8/hib/cq/wr8 and
 *   xqb/g2a/z79). Library Compose types.
 * - case 4: UI-asset download lambda using tz9/i00 (both unrestored).
 * - case 5: Media3 Transformer video-export builder (urb/orb/xrb are
 *   androidx.media3.transformer classes; media3-transformer is not a
 *   dependency of this build yet).
 *
 * Library mapping: the original first constructor parameter of case 1 is
 * yy2, the Kotlin CompletableDeferred implementation (yy2 extends the
 * JobSupport-based e76 with await). The active caller in jva.G passes
 * CompletableDeferred directly, so the field stays erased to Any and the
 * completion is performed on the official kotlinx.coroutines type.
 */
class aua(
    @JvmField val c: Any?,
    @JvmField var d: Any?,
    @JvmField var e: Any?,
    @JvmField var f: Any?,
    @JvmField val g: Any?,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), Function2<Any?, Any?, Any?> {

    @JvmField
    var b: Int = 0

    /** aua(yy2, jva, gua, String, lc3); original case 1. */
    constructor(
        deferred: Any?,
        jva: jva,
        gua: gua,
        userId: String,
        completion: lc3<*>?,
    ) : this(
        c = gua,
        d = null,
        e = deferred,
        f = jva,
        g = userId,
        completion = completion,
        a = 1,
    )

    fun create(obj: Any?, continuation: lc3<*>?): lc3<*> =
        aua(
            deferred = e,
            jva = f as jva,
            gua = c as gua,
            userId = g as String,
            completion = continuation,
        )

    override fun invoke(obj: Any?, obj2: Any?): Any? {
        val scope = obj as ye3
        val continuation = obj2 as lc3<*>
        // The original switch only distinguishes case 0 from the default and
        // both arms run the same create/invokeSuspend tail.
        return (create(scope, continuation) as aua).invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val transport = c as gua
        val host = f as jva
        val userId = g as String
        var value = result

        if (b == 0) {
            CoroutineResultAbi.throwOnFailure(value)
            b = 1
            value = host.t(transport, userId, this)
            if (value === suspended) return suspended
        } else if (b == 1) {
            CoroutineResultAbi.throwOnFailure(value)
        } else {
            throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }

        @Suppress("UNCHECKED_CAST")
        val deferred = e as CompletableDeferred<Any?>
        deferred.complete(value)
        return Unit
    }
}
