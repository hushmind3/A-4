package defpackage

import java.util.Collections
import java.util.UUID
import kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.Function2
import kotlinx.coroutines.Dispatchers

/**
 * Original: src/sources/defpackage/iz.java (531 lines) and
 * apktool/smali_classes2/iz.smali.
 *
 * R8 suspend lambda over o10 with 18 cases (0..16 plus the default 17),
 * dispatched by the synthetic `a` field. The create/invoke/invokeSuspend
 * state machine below is a 1:1 transcription: every case keeps its captured
 * argument, its resume index (field b), the original call order, the
 * COROUTINE_SUSPENDED returns and the "call to 'resume' before 'invoke'"
 * IllegalStateException path.
 *
 * Suspend bodies that were originally separate R8 lambda classes (kc1 case 1,
 * mn case 25, lz case 4, m6 case 4) are referenced with their original
 * constructor arguments and case numbers; those classes are not part of this
 * file. The coroutine-context arguments are mapped to the official dispatchers:
 * z77.a -> Dispatchers.Main, z77.a.f -> Dispatchers.Main.immediate,
 * pq3.c -> Dispatchers.IO.
 *
 * Calls to already-restored Kotlin suspend functions (q7, e6, t8 and
 * com.pickle.client.app.auth.m) go through startCoroutineUninterceptedOrReturn
 * with this continuation, keeping the same two-state machine and the same
 * COROUTINE_SUSPENDED result. Calls to members that are not restored yet
 * (nea.b/c/d, iw3.A, o10.t, fg1.j) keep the original Java continuation
 * argument/order, because their Kotlin signatures do not exist yet.
 *
 * Omits nothing from invoke/invokeSuspend. o10 fields T, d, N, l0, u, p0, D0,
 * J0, n1, r1, a1 and the lambda classes above are still unresolved app members
 * owned by other files.
 */
class iz(
    @JvmField val d: o10,
    completion: lc3<*>?,
    @JvmField val a: Int,
) : h9b(2, completion), Function2<Any?, Any?, Any?> {

    @JvmField
    var b: Int = 0

    @JvmField
    var c: Any? = null

    fun create(obj: Any?, cont: lc3<*>?): lc3<*> = when (a) {
        0 -> iz(d, cont, 0).also { it.c = obj }
        1 -> iz(d, cont, 1).also { it.c = obj }
        2 -> iz(d, cont, 2).also { it.c = obj }
        3 -> iz(d, cont, 3).also { it.c = obj }
        4 -> iz(d, cont, 4).also { it.c = obj }
        5 -> iz(d, cont, 5).also { it.c = obj }
        6 -> iz(d, cont, 6).also { it.c = obj }
        7 -> iz(d, cont, 7).also { it.c = obj }
        8 -> iz(d, cont, 8).also { it.c = obj }
        9 -> iz(d, cont, 9).also { it.c = obj }
        10 -> iz(d, cont, 10).also { it.c = obj }
        11 -> iz(d, cont, 11).also { it.c = obj }
        12 -> iz(d, cont, 12).also { it.c = obj }
        13 -> iz(d, cont, 13).also { it.c = obj }
        14 -> iz(d, cont, 14).also { it.c = obj }
        15 -> iz(d, cont, 15).also { it.c = obj }
        16 -> iz(d, cont, 16).also { it.c = obj }
        else -> iz(d, cont, 17).also { it.c = obj }
    }

    override fun invoke(obj: Any?, cont: Any?): Any? = when (a) {
        0 -> (create(obj as List<*>?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        1 -> (create(obj as List<*>?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        2 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        3 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        4 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        5 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        6 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        7 -> (create(obj as ye3?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        8 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        9 -> (create(obj as gh8?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        10 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        11 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        12 -> (create(obj as jcb?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        13 -> (create(obj as Map<*, *>?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        14 -> (create(obj as gea?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        15 -> (create(obj as gea?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        16 -> (create(obj as String?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
        else -> (create(obj as List<*>?, cont as lc3<*>?) as iz).invokeSuspend(Unit)
    }

    private fun startSuspend(block: suspend () -> Any?): Any? =
        block.startCoroutineUninterceptedOrReturn(this as lc3<Any?>)

    override fun invokeSuspend(value: Any?): Any? = when (a) {
        0 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val list = c as List<*>
                val o10Var = d
                val neaVar = o10Var.T
                val t8VarB = o10Var.d.b("push.device_id")
                var strD = t8VarB.d("push.device_id")
                if (strD == null) {
                    strD = UUID.randomUUID().toString()
                    t8VarB.f("push.device_id", strD)
                }
                c = null
                b = 1
                val result = neaVar.b(this, strD, list)
                if (result === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
            } else {
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                CoroutineResultAbi.throwOnFailure(value)
            }
            Unit
        }

        1 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val list2 = c as List<*>
                val o10Var2 = d
                c = null
                b = 1
                val as3Var = j54.a
                val result = qce.g(
                    Dispatchers.Main,
                    kc1(o10Var2.J, list2, (o10Var2.l0.j.value as sv2).b, null, 1),
                    this,
                )
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        2 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str = c as String
                val t8VarA: t8 = d.d.a(str)
                c = null
                b = 1
                val result = startSuspend { t8VarA.c() }
                if (result === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
            } else {
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                CoroutineResultAbi.throwOnFailure(value)
            }
            Unit
        }

        3 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str2 = c as String
                val q7Var: q7 = d.N
                c = null
                b = 1
                val e6Var = q7Var.a
                val builderF = e6Var.a.newBuilder()
                builderF.addPathSegments("api/site-icons")
                builderF.addPathSegment(str2)
                val result = startSuspend {
                    e6Var.d("GET", builderF.build(), null, emptyMap<String, String>())
                }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        4 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str3 = c as String
                val q7Var2: q7 = d.N
                c = null
                b = 1
                val result = startSuspend { q7Var2.j(str3) }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        5 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str4 = c as String
                val q7Var3: q7 = d.N
                c = null
                b = 1
                val result = startSuspend {
                    q7Var3.a.d(
                        "GET",
                        q7Var3.k("api/link-previews/image", str4),
                        null,
                        emptyMap<String, String>(),
                    )
                }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        6 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val requestedTitle = c as String
                val vpVar = d.p0
                c = null
                b = 1
                val result = if (vpVar.c()) {
                    val strA = if (requestedTitle.isEmpty()) f87.b.a() else requestedTitle
                    val as3Var2 = j54.a
                    qce.g(
                        Dispatchers.Main.immediate,
                        mn(vpVar, strA, null, 25),
                        this,
                    )
                } else {
                    true
                }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        7 -> {
            val ye3Var = c as ye3
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val iw3Var = d.l0
                val str5 = y10.c.a
                c = ye3Var
                b = 1
                val result = iw3Var.A(str5, this)
                if (result === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
            } else {
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                CoroutineResultAbi.throwOnFailure(value)
            }
            val o10Var3 = d
            if (!o10Var3.a1) {
                qce.f(ye3Var, null, null, lz(o10Var3, null, 4), 3)
            }
            d.J0.h0()
            val n1: b75? = d.n1
            if (n1 != null) n1.invoke()
            val r1: b75? = d.r1
            if (r1 != null) r1.invoke()
            Unit
        }

        8 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str6 = c as String
                val q7Var4: q7 = d.N
                c = null
                b = 1
                val mapSingletonMap = Collections.singletonMap("voice", u96(str6))
                val result = startSuspend {
                    q7Var4.c("POST", "api/character", mapSingletonMap)
                }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        9 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val gh8Var = c as gh8
                val fg1Var = d.u
                c = null
                b = 1
                val result = fg1Var.j(gh8Var, this)
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        10 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str7 = c as String
                val o10Var4 = d
                c = null
                b = 1
                val result = o10Var4.t(str7, this)
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        11 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str8 = c as String
                val mVar = d.r
                c = null
                b = 1
                val result = startSuspend { mVar.c(str8) }
                if (result === COROUTINE_SUSPENDED) return COROUTINE_SUSPENDED
            } else {
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                CoroutineResultAbi.throwOnFailure(value)
            }
            Unit
        }

        12 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val jcbVar = c as jcb
                val q7Var5: q7 = d.N
                c = null
                b = 1
                val result = startSuspend { q7Var5.h(jcbVar) }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        13 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val map = c as Map<*, *>
                val q7Var6: q7 = d.N
                c = null
                b = 1
                val result = startSuspend {
                    q7Var6.c("POST", "api/character/body", map)
                }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        14 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val geaVar = c as gea
                val neaVar2 = d.T
                c = null
                b = 1
                val result = neaVar2.d(geaVar, this)
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        15 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val geaVar2 = c as gea
                val neaVar3 = d.T
                c = null
                b = 1
                val result = neaVar3.c(geaVar2, this)
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        16 -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val str9 = c as String
                val fdVar = d.D0
                c = null
                b = 1
                val as3Var3 = j54.a
                val result = qce.g(
                    Dispatchers.IO,
                    m6(fdVar, str9, null, 4),
                    this,
                )
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }

        else -> {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                val list3 = c as List<*>
                val q7Var7: q7 = d.N
                c = null
                b = 1
                @Suppress("UNCHECKED_CAST")
                val result = startSuspend { q7Var7.a(list3 as List<String>) }
                return if (result === COROUTINE_SUSPENDED) COROUTINE_SUSPENDED else result
            }
            if (b != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
            }
            CoroutineResultAbi.throwOnFailure(value)
            value
        }
    }
}
