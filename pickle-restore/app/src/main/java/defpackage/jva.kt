package defpackage

import com.pickle.client.protocol.account.AccountApiRequestError
import java.util.HashMap
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.Locale
import java.util.concurrent.CancellationException
import kotlin.coroutines.intrinsics.startCoroutineUninterceptedOrReturn
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn
import kotlin.jvm.JvmField
import kotlin.jvm.JvmStatic
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.reflect.KProperty1
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Original: src/sources/defpackage/jva.java (1,688 lines) and
 * apktool/smali_classes2/jva.smali.
 *
 * Restores the app-owned social-graph state holder, limited to the members that
 * the active app sources call (aia, r83, bz9, s53, uy, cz9, fz9, kz9, lz9, mz9)
 * plus the helpers those members use.
 *
 * Suspend entry points keep the original continuation-first JVM ABI because the
 * restored call sites are transcription-level state machines that pass the
 * continuation explicitly. Each one starts a real suspend body through
 * startCoroutineUninterceptedOrReturn (the same approach used by k83).
 *
 * Omitted members (no active call site, see report): J (JADX body missing,
 * 1,062 instruction units), A/a static payload helpers, S, W, b, g, h, k, o,
 * r, s, t, z, and the M (ie3) field. Their Java bodies are unchanged in the
 * original dump and can be added when a caller appears.
 */
class jva(
    @JvmField val a: jc5,
    @JvmField val b: ec3,
    @JvmField val c: sy,
) {
    @JvmField
    val d: v0b

    @JvmField
    val e: i59

    @JvmField
    var f: gua? = null

    @JvmField
    var g: iz? = null

    @JvmField
    var h: b75? = null

    // Plain properties (not @JvmField) are the ones whose names also belong to a
    // parameterized member function of this class. Kotlin cannot emit a public
    // field and a same-named parameterized method for one class.
    var i: uy? = null

    var j: b75 = { false }

    @JvmField
    var l: Map<tm2, List<um2>>

    @JvmField
    var m: Map<String?, String?>

    @JvmField
    var n: Map<String, String?>

    @JvmField
    val o: JvaProperty

    @JvmField
    val p: JvaProperty

    @JvmField
    val q: JvaProperty

    @JvmField
    val r: JvaProperty

    @JvmField
    var s: Map<String, kva>

    @JvmField
    val t: HashMap<String, kva>

    var u: msa? = null

    var v: JvaProperty

    var w: JvaProperty

    var x: JvaProperty

    var y: JvaProperty

    @JvmField
    val z: JvaProperty

    @JvmField
    val A: JvaProperty

    var B: JvaProperty

    @JvmField
    var C: Set<String>

    @JvmField
    val D: JvaProperty

    @JvmField
    val E: JvaProperty

    var F: JvaProperty

    var G: JvaProperty

    var H: JvaProperty

    var I: Int = 0

    @JvmField
    var J: Boolean = false

    var K: Int = 0

    var L: q92? = null

    var N: Job? = null

    var O: Set<rva>

    var P: Set<rva>

    var Q: Set<rva>

    var R: Int = 0

    @JvmField
    var S: Int = 0

    var T: Job? = null

    var U: HashMap<String, Job>

    var V: Deferred<Any?>? = null

    @JvmField
    var W: Deferred<Any?>? = null

    var X: Int = 0

    @JvmField
    var Y: Boolean? = null

    @JvmField
    var Z: String? = null

    init {
        val version = MutableStateFlow<Any?>(0L)
        this.d = version
        this.e = version.asStateFlow()

        this.l = emptyMap()
        this.m = emptyMap()
        this.n = emptyMap()

        this.o = JvaProperty(this, null)
        this.p = JvaProperty(this, null)
        val flag = false
        this.q = JvaProperty(this, flag)
        this.r = JvaProperty(this, emptyList<Any?>())
        this.s = emptyMap()
        this.t = HashMap()
        this.v = JvaProperty(this, o96(emptyList()))
        this.w = JvaProperty(this, o96(emptyList()))
        this.x = JvaProperty(this, o96(emptyList()))
        this.y = JvaProperty(this, o96(emptyList()))
        val emptyIds = emptySet<String>()
        this.z = JvaProperty(this, emptyIds)
        this.A = JvaProperty(this, emptyIds)
        this.B = JvaProperty(this, flag)
        this.C = emptyIds
        this.D = JvaProperty(this, flag)
        this.E = JvaProperty(this, 0.0)
        this.F = JvaProperty(this, flag)
        this.G = JvaProperty(this, "")
        this.H = JvaProperty(this, 0)
        this.O = emptySet()
        this.P = emptySet()
        this.Q = emptySet()
        this.U = HashMap()
    }

    /**
     * App-owned part of the R8-merged kr9 delegate (case 9): observable holder
     * that bumps jva's version flow when the value changes. The other kr9 cases
     * are library code (CameraX/Media3/keystore/...) and are not restored here.
     */
    class JvaProperty(private val owner: jva, initial: Any?) {
        @JvmField
        var b: Any? = initial

        fun N(value: Any?, property: KProperty1<*, *>) {
            property.javaClass
            if (b == value) return
            b = value
            owner.f()
        }
    }

    // ------------------------------------------------------------------
    // version / snapshot notifications
    // ------------------------------------------------------------------

    fun f() {
        val version = this.d
        version.value = (version.value as Number).toLong() + 1L
    }

    /** Original c / tua: capture non-cancellation failures in the Kotlin Result ABI. */
    fun c(action: ((lc3<*>) -> Any?)?, continuation: lc3<*>): Any? = runCoroutine(continuation) {
        try {
            suspendCoroutineUninterceptedOrReturn<Any?> { next -> action!!.invoke(next) }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            CoroutineResultAbi.failure(failure)
        }
    }

    /** Original J: social batch refresh; the decompiled body lives in jva_support.java. */
    fun J(values: LinkedHashSet<*>, generation: Int, continuation: lc3<*>): Any? =
        jva_support.J(this, values, generation, continuation as mc3)

    fun M(set: Set<String>) {
        val previous = this.C
        this.C = set
        if (set == previous) return
        E()
        f()
    }

    fun N(value: Boolean) {
        this.B.N(value, b0[10])
    }

    fun T(value: pva?) {
        this.o.N(value, b0[0])
    }

    // ------------------------------------------------------------------
    // delegated state reads
    // ------------------------------------------------------------------

    fun m(): Set<String> = this.A.b as Set<String>

    fun n(): Set<String> = this.z.b as Set<String>

    fun p(): pva? = this.o.b as pva?

    // ------------------------------------------------------------------
    // contact / relation projections
    // ------------------------------------------------------------------

    fun H(str: String): String {
        return this.n[str] ?: this.m[str] ?: "none"
    }

    fun i(entry: jsa): String {
        val userId = entry.a.a
        val fetched = this.n[userId]
        if (fetched != null) return fetched
        val stored = this.m[userId]
        val relationship = stored ?: "none"
        return if (relationship == "none") entry.b else relationship
    }

    fun l(): ArrayList<jsa> {
        val source: List<jsa> = this.u?.a ?: emptyList()
        val result = ArrayList<jsa>()
        for (entry in source) {
            if (!c0.contains(i(entry))) result.add(entry)
        }
        return result
    }

    fun q(): ArrayList<esa> {
        val source: List<esa> = this.u?.b ?: emptyList()
        val result = ArrayList<esa>()
        for (candidate in source) {
            if (!m().contains(candidate.a)) result.add(candidate)
        }
        return result
    }

    fun j(type: tm2): List<um2> {
        val source = this.l[type] ?: emptyList()
        val relationships = this.n
        if (relationships.isEmpty()) return source
        val result = ArrayList<um2>()
        for (item in source) {
            val relationship = relationships[item.a!!.a]
            if (relationship == null || relationship == hde.d(type)) result.add(item)
        }
        return result
    }

    fun D() {
        val candidates = q()
        val entries = ArrayList<v96>(candidates.size)
        for (candidate in candidates) {
            entries.add(
                t96(
                    mapOf(
                        "id" to u96(candidate.a),
                        "name" to u96(candidate.b),
                        "initial" to u96(candidate.c),
                        "photo_path" to u96(
                            if (candidate.e) "contact_thumbnail/" + candidate.a else ""
                        ),
                    )
                )
            )
        }
        this.w.N(o96(entries), b0[5])
        this.y.N(o96(entries.take(10)), b0[7])
    }

    @Suppress("UNCHECKED_CAST")
    fun E() {
        val entries = ArrayList<v96>()
        val suggestions = ArrayList<v96>()
        val matches = l()
        for (entry in matches) {
            val profile = entry.a
            val payload = LinkedHashMap<String, v96>()
            payload.putAll(ys6.p(profile) as Map<String, v96>)
            payload["relationship"] = u96(i(entry))
            payload["contact_name"] = u96(entry.c)
            payload["busy"] = p96(this.C.contains(profile.a))
            val value = t96(payload)
            entries.add(value)
            if (!n().contains(profile.a)) suggestions.add(value)
        }
        this.v.N(o96(entries), b0[4])
        this.x.N(o96(suggestions), b0[6])
    }

    // ------------------------------------------------------------------
    // social snapshot setters
    // ------------------------------------------------------------------

    fun P(values: Map<tm2, List<um2>>) {
        val scopes = if (this.j.invoke() as Boolean) f0 else g0
        val filtered = LinkedHashMap<tm2, List<um2>>()
        for ((key, value) in values) {
            if (scopes.contains(key)) filtered[key] = value
        }
        this.l = filtered

        val relationships = LinkedHashMap<String?, String?>()
        for (type in scopes) {
            val list = this.l[type] ?: emptyList()
            for (item in list) {
                relationships.putIfAbsent(item.a!!.a, hde.d(type))
            }
        }
        if (relationships != this.m) {
            this.m = relationships
            E()
        }
        f()
    }

    fun Q(values: Map<String, String?>) {
        val previous = this.n
        this.n = values
        if (values == previous) return
        E()
        f()
    }

    fun R(values: Map<String, kva>) {
        this.s = values
        for ((key, value) in values) {
            if (value.h) this.t[key] = value
        }
        f()
    }

    /** Original jva.t: update an observed user's profile or mark a missing user. */
    fun t(transport: gua, userId: String, continuation: lc3<*>): Any? = runCoroutine(continuation) {
        try {
            val lookup = awaitTransport { transport.H(userId, it) } as uva
            currentCoroutineContext().ensureActive()
            val previous = s[userId] ?: return@runCoroutine false
            val chat = lookup.d
            val next = kva.a(previous, lookup.a ?: previous.b, lookup.b,
                lookup.c ?: "not_found", chat?.a ?: "none", chat?.b ?: "", chat?.c ?: "", lookup.a == null, 1)
            if (next != s[userId]) {
                val values = if (s.isEmpty()) java.util.Collections.singletonMap(userId, next)
                    else LinkedHashMap(s).apply { put(userId, next) }
                R(values)
            }
            true
        } catch (failure: AccountApiRequestError) {
            if (failure.a != "not_found") return@runCoroutine false
            val previous = s[userId] ?: return@runCoroutine false
            val next = kva.a(previous, null, null, null, null, null, null, true, 127)
            val values = if (s.isEmpty()) java.util.Collections.singletonMap(userId, next)
                else LinkedHashMap(s).apply { put(userId, next) }
            R(values)
            true
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            false
        }
    }

    fun O(next: msa?) {
        val previous = this.u
        this.u = next
        if (next?.b != previous?.b) D()
        E()
        f()
    }

    fun U(str: String) {
        val snapshot = this.u ?: return
        val list = snapshot.a
        var index = -1
        for (position in list.indices) {
            if (list[position].a.a == str) {
                index = position
                break
            }
        }
        if (index < 0) return
        val updated = ArrayList(list)
        val entry = updated[index]
        updated[index] = jsa(entry.a, H(str), entry.c)
        O(msa(snapshot.c, updated, snapshot.b))
    }

    fun X(str: String) {
        val record = p() ?: return
        val profile = record.b
        if (profile?.a == str) {
            T(pva(record.a, record.b, H(str), record.d, record.e))
        }
    }

    fun Y(str: String, userIds: Set<String>, contactIds: Set<String>) {
        val first = userIds.sorted()
        val firstValues = ArrayList<v96>(first.size)
        for (id in first) firstValues.add(u96(id))

        val second = contactIds.sorted()
        val secondValues = ArrayList<v96>(second.size)
        for (id in second) secondValues.add(u96(id))

        val payload = LinkedHashMap<String, v96>()
        payload["user_ids"] = o96(firstValues)
        payload["contact_ids"] = o96(secondValues)
        this.a.L(str, t96(payload).i())
    }

    // ------------------------------------------------------------------
    // relationship batch refresh (original B / C / F)
    // ------------------------------------------------------------------

    fun B(values: Set<rva>) {
        if (this.L == null || this.f == null) return
        this.P = this.P + values
        if (!(this.j.invoke() as Boolean)) {
            this.P = this.P - rva.REQUESTS
            this.Q = this.Q - rva.REQUESTS
        }
        if (this.N != null) return
        val merged = this.P + this.Q
        if (merged.isEmpty()) return
        this.O = merged
        this.P = emptySet()
        this.T?.cancel(null)
        this.T = null
        val generation = this.R + 1
        this.R = generation
        val job = qce.f(this.b, null, cf3.b, a8(this, merged, generation, null, 16), 1)
        this.T = job
        job.start()
    }

    /** Original F: wait until the batch refresh job started by B is gone. */
    fun F(continuation: lc3<*>): Any? = runCoroutine(continuation) { waitForBatch() }

    private suspend fun waitForBatch() {
        C(this)
        while (true) {
            val job = this.N ?: return
            job.join()
        }
    }

    // ------------------------------------------------------------------
    // search / contact mutations
    // ------------------------------------------------------------------

    fun x(str: String, qd2Var: qd2?) {
        if (str.isEmpty()) return
        if (this.s[str] == null) {
            val map = this.s
            val self = this.i?.invoke() as qd2?
            val isSelf = self?.a == str
            val existing = this.t[str]

            val value: kva
            if (isSelf || existing == null) {
                var profile = this.i?.invoke() as qd2?
                if (profile?.a != str) {
                    profile = null
                    for (list in this.l.values) {
                        val found = list.firstOrNull { it.a!!.a == str }
                        if (found != null) {
                            profile = found.a
                            break
                        }
                    }
                    if (profile == null) {
                        val search = p()
                        val user = search?.b
                        if (user != null && user.a == str) profile = user
                    }
                }
                val resolved = profile ?: qd2Var

                var label = "none"
                val selfProfile = this.i?.invoke() as qd2?
                if (selfProfile != null && selfProfile.a == str) {
                    label = "self"
                } else {
                    val search = p()
                    val user = search?.b
                    if (user != null && user.a == str) label = search.c
                }

                var draft = kva(str, resolved, label, "not_found", "none", "", "", false, false)
                val search = p()
                if (search != null) {
                    val user = search.b
                    if (user != null && user.a == str) {
                        draft = kva.a(draft, null, null, search.d, null, null, null, false, 503)
                    }
                }
                value = draft
            } else {
                val stored = this.m[str]
                value = kva.a(existing, null, stored ?: "none", null, null, null, null, false, 507)
            }

            val next = if (map.isEmpty()) {
                mapOf(str to value)
            } else {
                LinkedHashMap(map).apply { put(str, value) }
            }
            R(next)
        }
        G(str)
    }

    fun G(str: String) {
        val transport = this.f
        if (transport == null || this.s[str] == null) return
        val jobs = this.U
        jobs[str]?.cancel(null)
        val deferred = CompletableDeferred<Unit>()
        val job = qce.f(this.b, null, null, aua(deferred, this, transport, str, null), 3)
        job.invokeOnCompletion { deferred.complete(Unit) }
        jobs[str] = job
    }

    // ------------------------------------------------------------------
    // suspend entry points (continuation-first ABI kept for existing callers)
    // ------------------------------------------------------------------

    fun I(str: String, str2: String?, continuation: lc3<*>): Any? =
        runCoroutine(continuation) { addRelation(str, str2) }

    fun K(str: String, str2: String?, str3: String?, continuation: lc3<*>): Any? =
        runCoroutine(continuation) { updateRelation(str, str2, str3) }

    fun L(str: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) { searchProfile(str) }

    fun u(str: String, continuation: lc3<*>): Any? =
        runCoroutine(continuation) { lookupContact(str) }

    fun v(continuation: lc3<*>): Any? =
        runCoroutine(continuation) { refreshProfile() }

    fun V(continuation: lc3<*>): Any? =
        runCoroutine(continuation) { acceptIncoming() }

    fun w(continuation: lc3<*>): Any? =
        runCoroutine(continuation) { sendOutgoing() }

    fun y(str: String, str2: String?, block: q75, continuation: lc3<*>): Any? =
        runCoroutine(continuation) { setRelationship(str, str2, block) }

    private suspend fun addRelation(str: String, str2: String?): String? {
        val transport = this.f ?: return "transport"
        M(this.C + str)
        try {
            try {
                try {
                    awaitTransport { continuation -> transport.t(str, str2, continuation) }
                    M(this.C - str)
                    return null
                } catch (e: AccountApiRequestError) {
                    M(this.C - str)
                    return e.a
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                M(this.C - str)
                return "transport"
            }
        } catch (t: Throwable) {
            M(this.C - str)
            throw t
        }
    }

    private suspend fun updateRelation(str: String, str2: String?, str3: String?): String? {
        val transport = this.f ?: return "transport"
        try {
            awaitTransport { continuation -> transport.A(str, str2, str3, continuation) }
            waitForBatch()
            return null
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val error = e as? AccountApiRequestError
            return error?.a ?: "transport"
        }
    }

    private suspend fun searchProfile(input: String): ova {
        var handle = input
        try {
            val normalized = ys6.o(handle)
            val lower = normalized.lowercase(Locale.ROOT)
            handle = lower.replace("@", "")
            if (handle.isEmpty()) return ova.b
            val transport = this.f ?: return ova.c
            val lookup = awaitTransport { continuation -> transport.w(handle, continuation) } as uva
            T(pva(handle, lookup.a, lookup.b, lookup.c ?: "not_found", lookup.e))
            return ova.a
        } catch (e: AccountApiRequestError) {
            if (e.a != "not_found") return ova.c
            T(pva(handle))
            return ova.a
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return ova.c
        }
    }

    private suspend fun lookupContact(input: String): ova {
        try {
            val normalized = ys6.o(input)
            if (normalized.isEmpty()) return ova.b
            val compact = ys6.o(normalized)

            var phoneLike = false
            for (ch in compact) {
                if (ch in '0'..'9') {
                    phoneLike = true
                    break
                }
            }
            if (!phoneLike) return searchProfile(normalized)

            var phoneChars = true
            for (ch in compact) {
                if (!(ch in '0'..'9') && !"+-(). ".contains(ch)) {
                    phoneChars = false
                    break
                }
            }
            if (!phoneChars) return searchProfile(normalized)

            val transport = this.f ?: return ova.c
            val handle = ys6.o(normalized).lowercase(Locale.ROOT).replace("@", "")
            var validHandle = handle.length in 3..20
            if (validHandle) {
                for (ch in handle) {
                    if (!(ch in '0'..'9') && !(ch in 'a'..'z') && ch != '_') {
                        validHandle = false
                        break
                    }
                }
            }

            try {
                val lookup = awaitTransport { continuation ->
                    transport.x(normalized, ys6.h(), continuation)
                } as uva
                val user = lookup.a
                // smali 0x021a/0x0221: user == null or validHandle -> store lookup;
                // only an invalid handle with a found user falls through to L.
                if (user == null || validHandle) {
                    T(pva(normalized, user, lookup.b, lookup.c ?: "not_found", lookup.e))
                    return ova.a
                }
            } catch (e: AccountApiRequestError) {
                if (e.a != "invalid_input") return ova.c
                if (validHandle) {
                    T(pva(normalized))
                    return ova.a
                }
            }
            return searchProfile(normalized)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return ova.c
        }
    }

    private suspend fun refreshProfile(): String? {
        val transport = this.f ?: return "transport"
        this.K++
        this.I++
        this.H.N(0, b0[15])

        var result: String?
        try {
            awaitTransport { continuation -> transport.p(continuation) }
            result = null
        } catch (e: CancellationException) {
            this.K--
            this.J = false
            if (this.K > 0) throw e
            this.I++
            val current = this.f
            if (current != null) {
                qce.f(this.b, null, null, a8(this, this.I, current, null, 17), 3)
            }
            throw e
        } catch (e: AccountApiRequestError) {
            result = e.a
        } catch (e: Exception) {
            result = "transport"
        }

        this.K--
        this.J = false
        if (this.K <= 0) {
            this.I++
            val current = this.f
            if (current != null) {
                qce.f(this.b, null, null, a8(this, this.I, current, null, 17), 3)
            }
        }
        return result
    }

    private suspend fun sendOutgoing(): Any? {
        val pending = this.V
        if (pending != null) return awaitBoolean(pending)

        val transport = this.f
        val observer = this.g
        if (transport == null || observer == null) {
            N(true)
            return false
        }
        N(false)
        val deferred = qce.a(this.b, null, null, ava(transport, observer, this, this.X, null, 0), 3)
        this.V = deferred
        return awaitBoolean(deferred)
    }

    private suspend fun acceptIncoming(): Any? {
        val pending = this.W
        if (pending != null) return awaitResult(pending)

        val transport = this.f
        val observer = this.g
        if (transport == null || observer == null) {
            N(true)
            return kcb("error", if (transport == null) "transport" else "rejected", null, 12)
        }
        N(false)
        val deferred = qce.a(this.b, null, null, ava(transport, observer, this, this.X, null, 1), 3)
        this.W = deferred
        return awaitResult(deferred)
    }

    private suspend fun awaitBoolean(deferred: Deferred<*>): Boolean {
        return try {
            deferred.await() as Boolean
        } catch (e: CancellationException) {
            currentCoroutineContext().ensureActive()
            false
        }
    }

    private suspend fun awaitResult(deferred: Deferred<*>): kcb {
        return try {
            deferred.await() as kcb
        } catch (e: CancellationException) {
            currentCoroutineContext().ensureActive()
            kcb("error", "transport", null, 12)
        }
    }

    /** Original y: apply a relationship change, refresh, then patch the cache. */
    private suspend fun setRelationship(str: String, str2: String?, block: q75): String? {
        val transport = this.f ?: return "transport"
        M(this.C + str)
        Q(
            if (this.n.isEmpty()) mapOf(str to str2)
            else LinkedHashMap(this.n).apply { put(str, str2) }
        )
        X(str)
        try {
            try {
                suspendCoroutineUninterceptedOrReturn<Any?> { continuation ->
                    block.invoke(transport, continuation)
                }
                waitForBatch()
                if (this.S == 0) Q(this.n - str)
                X(str)
                U(str)

                val record = this.s[str]
                if (record == null) {
                    this.t.remove(str)
                } else {
                    R(this.s + (str to kva.a(record, null, H(str), null, null, null, null, false, 507)))
                    G(str)
                }
                this.h?.invoke()
                M(this.C - str)
                return null
            } catch (e: AccountApiRequestError) {
                Q(this.n - str)
                X(str)
                M(this.C - str)
                return e.a
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Q(this.n - str)
                X(str)
                M(this.C - str)
                return "transport"
            }
        } catch (t: Throwable) {
            M(this.C - str)
            throw t
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun runCoroutine(continuation: lc3<*>, block: suspend () -> Any?): Any? =
        block.startCoroutineUninterceptedOrReturn(continuation as lc3<Any?>)

    /**
     * Bridges a continuation-first gua entry point (original ABI) into the
     * inlined suspend body. The original jva state machine passed its own
     * continuation to gua.t/A/w/p/x; this keeps that contract.
     */
    private suspend fun awaitTransport(block: (lc3<*>) -> Any?): Any? =
        suspendCoroutineUninterceptedOrReturn<Any?> { continuation -> block(continuation) }

    companion object {
        private const val SEARCH_RESULT = "getSearchResult()Lcom/pickle/client/protocol/account/SocialSearchResult;"
        private const val INVITE_OVERVIEW = "getInviteOverview()Lcom/pickle/client/protocol/wire/SocialInviteOverview;"
        private const val FRIENDS_REWARD_GRANTED = "getFriendsRewardGranted()Z"
        private const val FRIEND_BIRTHDAYS = "getFriendBirthdays()Ljava/util/List;"
        private const val CONTACT_MATCH_ELEMENTS = "getContactMatchElements()Lcom/pickle/client/protocol/support/JsonValue;"
        private const val CONTACT_CANDIDATE_ELEMENTS = "getContactCandidateElements()Lcom/pickle/client/protocol/support/JsonValue;"
        private const val CONTACT_MATCH_SUGGESTION_ELEMENTS = "getContactMatchSuggestionElements()Lcom/pickle/client/protocol/support/JsonValue;"
        private const val CONTACT_CANDIDATE_SUGGESTION_ELEMENTS = "getContactCandidateSuggestionElements()Lcom/pickle/client/protocol/support/JsonValue;"
        private const val DISMISSED_MATCH_IDS = "getDismissedContactMatchUserIds()Ljava/util/Set;"
        private const val DISMISSED_CANDIDATE_IDS = "getDismissedContactCandidateIds()Ljava/util/Set;"
        private const val CONTACTS_FAILED = "getContactsFailed()Z"
        private const val REFRESHING = "getRefreshing()Z"
        private const val REQUESTS_CHECKED_AT = "getRequestsCheckedAt()D"
        private const val RELATIONS_LOADED = "getRelationsLoaded()Z"
        private const val CONTACT_QUERY = "getContactCandidateQueryValue()Ljava/lang/String;"
        private const val ACTIVITY_UNREAD_COUNT = "getActivityUnreadCount()I"

        @JvmField
        val b0: Array<KProperty1<*, *>> = arrayOf(
            PropertyReference1Impl(jva::class.java, "searchResult", SEARCH_RESULT, 0),
            PropertyReference1Impl(jva::class.java, "inviteOverview", INVITE_OVERVIEW, 0),
            PropertyReference1Impl(jva::class.java, "friendsRewardGranted", FRIENDS_REWARD_GRANTED, 0),
            PropertyReference1Impl(jva::class.java, "friendBirthdays", FRIEND_BIRTHDAYS, 0),
            PropertyReference1Impl(jva::class.java, "contactMatchElements", CONTACT_MATCH_ELEMENTS, 0),
            PropertyReference1Impl(jva::class.java, "contactCandidateElements", CONTACT_CANDIDATE_ELEMENTS, 0),
            PropertyReference1Impl(jva::class.java, "contactMatchSuggestionElements", CONTACT_MATCH_SUGGESTION_ELEMENTS, 0),
            PropertyReference1Impl(jva::class.java, "contactCandidateSuggestionElements", CONTACT_CANDIDATE_SUGGESTION_ELEMENTS, 0),
            PropertyReference1Impl(jva::class.java, "dismissedContactMatchUserIds", DISMISSED_MATCH_IDS, 0),
            PropertyReference1Impl(jva::class.java, "dismissedContactCandidateIds", DISMISSED_CANDIDATE_IDS, 0),
            PropertyReference1Impl(jva::class.java, "contactsFailed", CONTACTS_FAILED, 0),
            PropertyReference1Impl(jva::class.java, "refreshing", REFRESHING, 0),
            PropertyReference1Impl(jva::class.java, "requestsCheckedAt", REQUESTS_CHECKED_AT, 0),
            PropertyReference1Impl(jva::class.java, "relationsLoaded", RELATIONS_LOADED, 0),
            PropertyReference1Impl(jva::class.java, "contactCandidateQueryValue", CONTACT_QUERY, 0),
            PropertyReference1Impl(jva::class.java, "activityUnreadCount", ACTIVITY_UNREAD_COUNT, 0),
        )

        @JvmField
        val a0: ys6 = ys6(9)

        @JvmField
        @Suppress("UNCHECKED_CAST")
        val c0: Set<String> = (arrayOf("friend", "incoming_request")).toSet() as Set<String>

        @JvmField
        @Suppress("UNCHECKED_CAST")
        val d0: Set<String> = (arrayOf("friend", "incoming_request", "blocked")).toSet() as Set<String>

        @JvmField
        val e0: List<Double> = listOf(1.0, 2.0, 4.0, 8.0, 15.0, 30.0)

        @JvmField
        val f0: List<tm2> = listOf(tm2.FRIENDS, tm2.BLOCKED, tm2.REQUESTS_IN, tm2.REQUESTS_OUT)

        @JvmField
        val g0: List<tm2> = listOf(tm2.FRIENDS, tm2.BLOCKED)

        @JvmField
        val h0: Set<String> = setOf("friends", "inviteSheet", "findFromContacts", "friendRequestDetail")

        @JvmField
        val i0: Set<String> = setOf("contacts", "contactAdd", "inviteSheet")

        @JvmField
        val j0: Set<Int> = setOf(8275, 8722)

        @JvmField
        val k0: List<String> = listOf("added", "updated", "linked")

        @JvmStatic
        fun C(jvaVar: jva) {
            jvaVar.B(rva.values().toSet())
        }
    }
}
