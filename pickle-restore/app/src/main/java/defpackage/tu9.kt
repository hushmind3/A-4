package defpackage

import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.concurrent.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.serialization.json.JsonElement

/**
 * Original: src/sources/defpackage/tu9.java (564 lines) and
 * apktool/smali_classes2/tu9.smali.
 *
 * App-owned request/cache worker used by k83 (j), wv9 (d, l), r83 (b, c, d,
 * f, g, h, m), bz9 (b), s53 (d, f, m) and zz9 (constructor).
 *
 * Restored members: fields a..o; constructor; a, b, c, d, e, f, g, h, j, l,
 * m, n, q. The suspend request body i is kept as a private helper of j with
 * the same version/context/dedupe checks, because its only active caller is j
 * and it still uses the original ew9 context element and nu9 in-flight entry.
 * The j body was JADX-failed (351 units) and is restored from Smali lines
 * 2392..3154. m's lambda body was JADX-failed and is restored from
 * se0.smali (case 6): join the job, then remove its id from k on both paths.
 *
 * vb8 is kotlin.Pair (see build/library-mapping.md); d/l return Pair so the
 * active Kotlin callers (wv9 .first/.second) keep working.
 *
 * Omitted app members (no active call site):
 * - o(List, mc3): its only dependency q25 case 22 has a JADX-failed body
 *   (1,742 units).
 * - k(Function1): phone-call hook, no active caller.
 * - static method p: called only from ywc (not an active source); also needs
 *   sv9, which is not restored.
 * - static p Duration field: only used by the omitted o.
 * - synthetic q marker: only read from a16 (not an active source).
 */
class tu9(@JvmField val a: ye3) {

    @JvmField
    val b = LinkedHashMap<String, ku9>()

    @JvmField
    var c: Int = 0

    @JvmField
    val d = LinkedHashMap<String, MutableList<nu9>>()

    @JvmField
    val e = LinkedHashMap<String, vu9>()

    @JvmField
    var f: Int = 0

    @JvmField
    val g = LinkedHashMap<String, Int>()

    @JvmField
    val h = ArrayList<yu9>()

    @JvmField
    val i = ArrayList<mu9>()

    @JvmField
    val j = LinkedHashMap<wv9, lu9>()

    @JvmField
    val k = LinkedHashMap<Long, Job>()

    @JvmField
    var l: Long = 0L

    @JvmField
    val m = ArrayList<ou9>()

    @JvmField
    var n: Long = 0L

    @JvmField
    val o = LinkedHashMap<String, xu9>()

    /** tu9.a: re-run every active updater of this kind and publish the new value. */
    fun a(i: Int, function1: (JsonElement) -> JsonElement, str: String) {
        val linkedHashMap = b
        for (entry in ArrayList(linkedHashMap.entries)) {
            val str2 = entry.key
            val ku9Var = entry.value
            if (ku9Var.b == str) {
                val value = ku9Var.a as? JsonElement
                if (value != null) {
                    val next = function1(value)
                    if (next != value) {
                        linkedHashMap[str2] = ku9(ku9Var.c, i, ku9Var.e, next, str)
                    }
                }
            }
        }
        for (lu9Var in j.values) {
            if (lu9Var.a == str && !lu9Var.c.f) {
                lu9Var.d?.invoke(i, function1)
            }
        }
    }

    /** tu9.b: register a per-kind updater and keep only the newest 64. */
    fun b(str: String, function1: (JsonElement) -> JsonElement): Int {
        val id = f + 1
        f = id
        val yu9Var = yu9(id, function1, str)
        val arrayList = h
        arrayList.add(yu9Var)
        if (arrayList.size > 64) {
            val size = arrayList.size - 64
            for (index in 0 until size) {
                arrayList.removeAt(0)
            }
        }
        a(id, function1, str)
        return id
    }

    /** tu9.c: mark the updater as completed at the current counter. */
    fun c(i: Int) {
        val yu9Var = h.firstOrNull { it.b == i } ?: return
        yu9Var.c = f
    }

    /** tu9.d: cached validated value plus its revision. */
    fun d(str: String): Pair<Any?, Int>? {
        val ku9Var = b[str] ?: return null
        val obj = ku9Var.a
        val value = if (obj == null) null else obj as JsonElement
        if (value == null) return null
        val next = c + 1
        c = next
        ku9Var.e = next
        return Pair(value, ku9Var.d)
    }

    /** tu9.e: per-kind version holder. */
    fun e(str: String): vu9 = e.getOrPut(str) { vu9() }

    /** tu9.f: true when the stored activity revision is newer than the caller's. */
    fun f(i: Int): Boolean {
        for (ku9Var in b.values) {
            if (ku9Var.b == "activity" && ku9Var.c > i) {
                return true
            }
        }
        return false
    }

    /** tu9.g: bump the caller's revisions, drop stale entries, then run m. */
    fun g(list: List<*>) {
        for (element in list) {
            val str = element as String
            b.values.removeAll { it.b == str }
            g[str] = f
            val vu9Var = e(str)
            vu9Var.a.value = vu9Var.a() + 1
        }
        m { str: String -> list.contains(str) }
    }

    /** tu9.h: newest revision recorded for the kind. */
    fun h(str: String): Int {
        val arrayList = ArrayList<yu9>()
        for (element in h) {
            if (element.a == str) {
                arrayList.add(element)
            }
        }
        var max: Int? = null
        for (element in arrayList) {
            val candidate = maxOf(element.b, element.c ?: 0)
            if (max == null || max < candidate) {
                max = candidate
            }
        }
        return max ?: 0
    }

    /**
     * tu9.i: deduplicated request. Same version key, same ew9 revision context
     * and same in-flight nu9 entry; the async child wraps the validated value
     * in Result and appends it to nu9.g. Uses the original finally-like cleanup:
     * n(nu9Var, id, key) on both success and throw.
     */
    private suspend fun i(
        str: String,
        str2: String,
        obj: Any?,
        i: Int,
        validator: suspend () -> pu9,
    ): xu9 {
        currentCoroutineContext().ensureActive()
        val fromContext = currentCoroutineContext()[ew9.c]?.b
        val iMax = maxOf(i, fromContext ?: 0)
        val iA = e(str2).a()
        val iIntValue = h(str2)
        val key = str
        val list = d[key]
        var nu9Var: nu9? = null
        if (list != null) {
            for (candidate in list) {
                if (candidate.a > iMax &&
                    candidate.b >= iMax &&
                    candidate.c == iA &&
                    candidate.d == iIntValue &&
                    candidate.e == obj
                ) {
                    nu9Var = candidate
                    break
                }
            }
        }
        if (nu9Var == null) {
            val id = f + 1
            f = id
            val deferred: Deferred<Result<xu9>> = a.async(ew9(iMax)) {
                try {
                    Result.success(xu9(validator(), id))
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    Result.failure(error)
                }
            }
            val created = nu9(id, iMax, iA, iIntValue, obj, deferred)
            val existing = d[key]
            val target = existing ?: ArrayList<nu9>().also { d[key] = it }
            target.add(created)
            nu9Var = created
        }
        val tracked = nu9Var
        val id = n + 1
        n = id
        tracked.g.add(id)
        try {
            val result = tracked.f.await()
            val value = result.getOrThrow()
            currentCoroutineContext().ensureActive()
            n(tracked, id, key)
            return value
        } catch (error: Throwable) {
            n(tracked, id, key)
            throw error
        }
    }

    /**
     * tu9.j: read-through cache over i. The request is retried with the same
     * minimum revision while e(kind) or h(kind) changes during the request;
     * the cache entry is only replaced when it is not older than the response.
     */
    suspend fun j(
        str: String,
        str2: String,
        num: Int?,
        block: suspend (String?) -> Pair<*, *>,
    ): JsonElement? {
        val fromContext = currentCoroutineContext()[ew9.c]?.b
        val minimal = maxOf(num ?: fromContext ?: f, fromContext ?: 0)
        while (true) {
            val serverVersion = e(str2).a()
            val localVersion = h(str2)
            val cached = (o[str]?.a) as pu9?
            val result = i("\u0000http|$str", str2, null, minimal) {
                val pair = block(cached?.b)
                var value = pair.first as JsonElement?
                val etag = pair.second as String?
                if (value == null) {
                    value = cached?.a
                }
                if (value == null) {
                    throw IllegalArgumentException("Required value was null.")
                }
                pu9(etag, value)
            }
            if (serverVersion == e(str2).a() && localVersion == h(str2)) {
                val current = o[str]
                if (current != null && current.b > result.b) {
                    return (current.a as pu9).a
                }
                val data = result.a as pu9
                if (data.b != null) {
                    o[str] = result
                    while (o.size > 64) {
                        var smallestKey: String? = null
                        var smallestRevision = Int.MAX_VALUE
                        for ((key, entry) in o) {
                            if (entry.b < smallestRevision) {
                                smallestRevision = entry.b
                                smallestKey = key
                            }
                        }
                        if (smallestKey == null) {
                            break
                        }
                        o.remove(smallestKey)
                    }
                } else {
                    o.remove(str)
                }
                return data.a
            }
        }
    }

    /** tu9.l: apply the registered transforms and store the new value. */
    fun l(str: String, str2: String, obj: Any, i: Int): Pair<Any?, Int> {
        val json = obj as? JsonElement
        val vb8Var: Pair<Any?, Int>
        if (json == null) {
            vb8Var = Pair(obj, i)
        } else {
            var value: JsonElement = json
            var iMax = i
            val size = h.size
            var index = 0
            while (index < size) {
                val yu9Var = h[index]
                index++
                val revision = yu9Var.c
                if (yu9Var.a == str2 && (revision == null || i <= revision)) {
                    val next = yu9Var.d.invoke(value)
                    if (next != value) {
                        iMax = maxOf(iMax, yu9Var.b)
                        value = next
                    }
                }
            }
            val phoneCallSize = this.i.size
            var phoneCallIndex = 0
            while (phoneCallIndex < phoneCallSize) {
                val mu9Var = this.i[phoneCallIndex]
                phoneCallIndex++
                if (str2 == "phone_call") {
                    value = mu9Var.a.invoke(value)
                }
            }
            vb8Var = Pair(value, iMax)
        }
        val ku9Var = b[str]
        val storedRevision = g[str2]
        if ((ku9Var != null && ku9Var.c > i) ||
            (storedRevision != null && i <= storedRevision)
        ) {
            return vb8Var
        }
        c += 1
        val value = vb8Var.first
        b[str] = ku9(i, vb8Var.second, c, value!!, str2)
        val completed = ArrayList<ou9>()
        for (ou9Var in m) {
            if (str2 == "activity" && i > ou9Var.a) {
                completed.add(ou9Var)
            }
        }
        m.removeAll { str2 == "activity" && i > it.a }
        for (ou9Var in completed) {
            ou9Var.b.complete(true)
        }
        q()
        return vb8Var
    }

    /** tu9.m: drop closed listeners and join every started job. */
    fun m(function1: (String) -> Boolean) {
        val linkedHashMap = j
        for ((obj, lu9Var) in ArrayList(linkedHashMap.entries)) {
            if (lu9Var.c.f) {
                linkedHashMap.remove(obj)
            } else if (function1(lu9Var.a)) {
                val job = lu9Var.f.invoke() ?: continue
                val id = l + 1
                l = id
                val launched = a.launch(start = CoroutineStart.LAZY) {
                    try {
                        job.join()
                        k.remove(id)
                    } catch (error: Throwable) {
                        k.remove(id)
                        throw error
                    }
                }
                k[id] = launched
                launched.start()
            }
        }
    }

    /** tu9.n: release one in-flight reference and cancel when it was the last. */
    fun n(nu9Var: nu9, id: Long, str: String) {
        if (nu9Var.g.remove(id) && nu9Var.g.isEmpty()) {
            nu9Var.f.cancel(null)
            val linkedHashMap = d
            linkedHashMap[str]?.remove(nu9Var)
            val remaining = linkedHashMap[str]
            if (remaining == null || remaining.isNotEmpty()) {
                return
            }
            linkedHashMap.remove(str)
        }
    }

    /** tu9.q: trim b down to 64 entries, oldest ku9.e first. */
    fun q() {
        val linkedHashMap = b
        if (linkedHashMap.size <= 64) {
            return
        }
        val active = ArrayList<lu9>()
        for (lu9Var in j.values) {
            if (!lu9Var.c.f) {
                active.add(lu9Var)
            }
        }
        val kinds = ArrayList<String>()
        for (lu9Var in active) {
            kinds.add(lu9Var.b)
        }
        val keep = kinds.toSet()
        val candidates = LinkedHashMap<String, ku9>()
        for ((key, value) in linkedHashMap) {
            if (!keep.contains(key)) {
                candidates[key] = value
            }
        }
        for (entry in candidates.entries.sortedBy { it.value.e }) {
            if (linkedHashMap.size <= 64) {
                return
            }
            linkedHashMap.remove(entry.key)
        }
    }
}
