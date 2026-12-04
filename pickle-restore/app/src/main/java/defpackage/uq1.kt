package defpackage

import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.Function2
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive

/**
 * Original: src/sources/defpackage/uq1.java (classes2.dex).
 *
 * R8 merged many suspend lambdas into `(Object, int)`. Restored branches:
 * 21 (phone-call state refresh used by c53) and 25 (fan-out of scheduled
 * action kinds used by k83.t). Branches 22 (fg1.j) and 28 (oa9 upload) need
 * unrestored app members and are left out.
 */
class uq1 : h9b, Function2<Any?, Any?, Any?> {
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

    /** uq1(Collection, c53, int, lc3): branch 25. */
    constructor(
        collection: Collection<*>,
        c53Var: c53,
        state: Int,
        completion: lc3<*>?,
    ) : super(2, completion) {
        a = 25
        c = collection
        e = c53Var
        b = state
    }

    /** uq1(c53, lc3, int): branch 21. */
    constructor(
        c53Var: c53,
        completion: lc3<*>?,
        branch: Int,
    ) : super(2, completion) {
        a = branch
        e = c53Var
    }

    /** Original three-capture constructor, app room-initialization branch 9. */
    constructor(room: wn2, owner: a82, key: String, completion: lc3<*>?, branch: Int)
        : super(2, completion) {
        a = branch
        c = room
        d = owner
        e = key
    }

    fun create(obj: Any?, completion: lc3<*>?): uq1 = when (a) {
        9 -> uq1(c as wn2, d as a82, e as String, completion, 9)
        21 -> uq1(e as c53, completion, 21).also { it.d = obj as String? }
        25 -> uq1(c as Collection<*>, e as c53, b, completion).also { it.d = obj as ye3? }
        else -> throw IllegalStateException("uq1 case $a is not restored")
    }

    override fun invoke(obj: Any?, obj2: Any?): Any? =
        create(obj, obj2 as lc3<*>?).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? = when (a) {
        9 -> {
            val room = c as wn2
            val owner = d as a82
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(result)
                    b = 1
                    if (room.h(this) === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
                }
                1 -> CoroutineResultAbi.throwOnFailure(result)
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            val snapshot = owner.r
            if (snapshot != null && owner.v[e as String] === room && owner.g()) room.c(snapshot)
            Unit
        }
        21 -> {
            var response = result
            val decoder: q96?
            when (b) {
                0 -> {
                    CoroutineResultAbi.throwOnFailure(response)
                    decoder = q96.a
                    val params = mapOf("call_id" to JsonPrimitive(d as String))
                    d = null
                    c = decoder
                    b = 1
                    response = k83.D(e as c53, "phone_call", params, null, this)
                    if (response === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
                }
                1 -> {
                    decoder = c as q96?
                    CoroutineResultAbi.throwOnFailure(response)
                }
                else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            val json = response as JsonElement
            decoder!!.javaClass
            q96.a(json)
        }
        25 -> {
            CoroutineResultAbi.throwOnFailure(result)
            val collection = c as Collection<*>
            val iterator = collection.iterator()
            while (iterator.hasNext()) {
                val kind = iterator.next() as String
                qce.f(
                    d as ye3,
                    null,
                    null,
                    a8(e as c53, kind, b, null, 4),
                    3,
                )
            }
            Unit
        }
        else -> throw IllegalStateException("uq1 case $a is not restored")
    }

}
