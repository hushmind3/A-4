package defpackage

import android.graphics.Bitmap
import android.os.SystemClock
import java.util.LinkedHashMap
import java.util.concurrent.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request

/**
 * Original: src/sources/defpackage/oa9.java (classes2.dex) and
 * apktool/smali_classes2/oa9.smali.
 *
 * Portrait/image memory + disk cache and downloader. Fields, construction
 * order, static n and all methods (a..n) are restored from Java and Smali.
 *
 * App-owned collaborators that are still owned by other files and therefore
 * referenced here with their original names: fo5 (disk store; J/M/S/T),
 * da9 (variant key), ba9 (per-portrait state), aa9 (in-flight request),
 * ca9 (LOADING/LOADED/UNAVAILABLE), rq5 (bitmap LruCache) and mk4.d/e
 * (slot-listener notification; only c exists in mk4.kt today).
 *
 * R8 lambda bodies belonging to this class are inlined as suspend calls:
 *   aw3 case 23 (pq3.c)        -> withContext(Dispatchers.IO) { a.J(key) }
 *   ga9 cases 0/1 (j54.a)      -> withContext(Dispatchers.Default) { ui1.d(b, side) }
 *   ia9                        -> download(url) with OkHttp
 *   kc1 case 5                 -> launch body in c()
 *   ja9 cases 0/1 (z77.a)      -> c.launch(Dispatchers.Main) { i(...) }
 *   f63 case 1                 -> launch body in i()
 *   g6 case 26 (z77.a)         -> reset of l/m after the timing window
 *   zb0 case 5 (j54.a)         -> withContext(Dispatchers.Default) { ui1.d(b, 0) }
 *   im7 case 21                -> rq5.b filter on the active identity set
 *
 * Library helpers are mapped to official APIs:
 *   m1f.a(0L) -> MutableStateFlow<Any?>(0L)   zj4.a -> emptySet()
 *   n.b()     -> CompletableDeferred()        z77.a -> Dispatchers.Main
 *   pq3.c     -> Dispatchers.IO               j54.a -> Dispatchers.Default
 *   zs2.*     -> kotlin.collections           x16.d -> ==
 *   xce.h(ctx)-> currentCoroutineContext().ensureActive()
 *   ea9.a     -> ordinal mapping 0->1, 1->3, 2->2
 */
class oa9(
    @JvmField val a: fo5,
    @JvmField val b: OkHttpClient,
    @JvmField val c: ec3,
) {
    @JvmField val d: v0b
    @JvmField val e: mk4
    @JvmField val f: LinkedHashMap<String, ba9>
    @JvmField val g: rq5
    @JvmField val h: LinkedHashMap<String, Long>
    @JvmField var i: Set<String>
    @JvmField val j: LinkedHashMap<String, aa9>
    @JvmField var k: Int = 0
    @JvmField var l: Double = 0.0
    @JvmField var m: Boolean = false

    init {
        // Original constructor: okHttpClient.getClass() (null check).
        d = MutableStateFlow<Any?>(0L)
        e = mk4(1)
        f = LinkedHashMap()
        val cache = rq5(50331648)
        g = cache
        h = LinkedHashMap()
        i = emptySet()
        j = LinkedHashMap()
        cache.b = { key -> i.contains((key as da9).a) }
    }

    /** Original oa9.a: disk first, then network; both decode and cache. */
    suspend fun a(variant: da9, url: String?, z: Boolean): Bitmap? {
        val generation = f[variant.a]?.b ?: 0
        val bytes = withContext(Dispatchers.IO) { a.J(variant.a) }
        if (bytes != null) {
            val bitmap = withContext(Dispatchers.Default) { ui1.d(bytes, variant.b) }
            if (bitmap != null) return bitmap
            if ((f[variant.a]?.b ?: 0) == generation) {
                a.M(variant.a)
            }
        }
        if (url == null) return null
        val downloaded = c(variant.a, url, z) ?: return null
        val bitmap = withContext(Dispatchers.Default) { ui1.d(downloaded, variant.b) }
        if (bitmap != null) return bitmap
        h[url] = SystemClock.elapsedRealtime()
        if ((f[variant.a]?.b ?: 0) == generation) {
            a.M(variant.a)
        }
        return null
    }

    /** Original oa9.c: join an in-flight request or start a download job. */
    suspend fun c(key: String, url: String, z: Boolean): ByteArray? {
        val generation = k
        val existing = j[key]
        if (existing != null) {
            val result = h(existing, key)
            if (result != null || url != existing.a || generation != k) return result
            val retry = j[key]
            if (retry != null) return h(retry, key)
        }
        if (z && !oa9.b(h[url])) return null
        val sequence = f[key]?.b ?: 0
        val request = aa9(CompletableDeferred(), url)
        j[key] = request
        c.launch(Dispatchers.Main) {
            val bytes = withContext(Dispatchers.IO) { download(url) }
            if (k != generation) {
                request.b.complete(null)
                return@launch
            }
            if (bytes == null) {
                h[url] = SystemClock.elapsedRealtime()
                request.b.complete(null)
                return@launch
            }
            if ((f[key]?.b ?: 0) == sequence) {
                a.T(key, bytes)
            }
            request.b.complete(bytes)
        }
        return h(request, key)
    }

    /** Original oa9.d: per-key state holder, created on demand. */
    fun d(key: String): ba9 {
        val existing = f[key]
        if (existing != null) return existing
        val created = ba9()
        f[key] = created
        return created
    }

    /** Original oa9.e: synchronous memory lookup, disk retry and schedule. */
    fun e(key: String, url: String?, d: Double?): Bitmap? {
        val size = ui1.h(d)
        val variant = da9(key, size)
        val states = d(key).a
        e.d(key)
        var bitmap = g.b(variant)
        if (bitmap == null && size != 0) {
            val candidates = ArrayList<Int>()
            for (candidate in states.keys) {
                if (candidate == 0 || candidate > size) candidates.add(candidate)
            }
            val ordered = candidates.sortedWith(compareBy { effectiveSize(it) })
            for (candidate in ordered) {
                val cached = g.b(da9(key, candidate))
                if (cached != null) {
                    bitmap = cached
                    break
                }
            }
        }
        if (bitmap != null) return bitmap

        val state = when (states[size]?.ordinal) {
            null -> -1
            0 -> 1
            1 -> 3
            2 -> 2
            else -> throw NoWhenBranchMatchedException()
        }
        when (state) {
            -1, 3 -> {
                val allowDisk = size != 0 && size <= 216 && l < 32.0
                val decoded = if (allowDisk) diskBitmap(variant) else null
                if (decoded != null) return decoded
                c.launch(Dispatchers.Main) { i(variant, url) }
            }

            1 -> Unit

            2 -> {
                if (url != null && oa9.b(h[url])) {
                    c.launch(Dispatchers.Main) { i(variant, url) }
                }
            }

            else -> throw NoWhenBranchMatchedException()
        }

        val ordered = states.keys.sortedWith(compareByDescending { effectiveSize(it) })
        for (candidate in ordered) {
            val cached = g.b(da9(key, candidate))
            if (cached != null) return cached
        }
        return null
    }

    /** Original oa9.g: true when the slot is known unavailable. */
    fun g(str: String, d: Double?): Boolean {
        e.d(str)
        val entry = f[str]
        return entry?.a?.get(ui1.h(d)) === ca9.c
    }

    /** Original oa9.h: await a shared request and drop it from the map. */
    suspend fun h(request: aa9, key: String): ByteArray? {
        var result: ByteArray? = null
        try {
            result = request.b.await()
        } catch (unused: CancellationException) {
            currentCoroutineContext().ensureActive()
        }
        if (j[key] === request) {
            j.remove(key)
        }
        return result
    }

    /** Original oa9.i: mark loading and run one fetch on the main dispatcher. */
    fun i(variant: da9, url: String?) {
        val key = variant.a
        val entry = d(key)
        val states = entry.a
        val state = when (states[variant.b]?.ordinal) {
            null -> -1
            0 -> 1
            1 -> 3
            2 -> 2
            else -> throw NoWhenBranchMatchedException()
        }
        if (state != -1) {
            if (state == 1) return
            if (state != 2) {
                if (state != 3) throw NoWhenBranchMatchedException()
                if (g.d(variant)) {
                    j(key)
                    return
                }
            } else if (url == null || !oa9.b(h[url])) {
                return
            }
        }
        states[variant.b] = ca9.a
        val generation = entry.b
        c.launch(Dispatchers.Main) {
            val bitmap = a(variant, url, false)
            if (f[variant.a] !== entry || entry.b != generation) return@launch
            if (bitmap != null) {
                l(variant, bitmap)
                return@launch
            }
            states[variant.b] = ca9.c
            j(variant.a)
        }
    }

    /** Original oa9.j: bump the generation and notify slot listeners. */
    fun j(key: String?) {
        while (true) {
            val current = d.value
            val next = (current as Number).toLong() + 1
            if (d.compareAndSet(current, next)) break
        }
        if (key == null) {
            e.e()
        } else {
            e.c(key)
        }
    }

    /** Original oa9.k: make sure side 0 is cached for a portrait url. */
    suspend fun k(str: String) {
        val key = ui1.a(str)
        val variant = da9(key, 0)
        if (g.d(variant)) return
        val entry = d(key)
        val generation = entry.b
        val bitmap = a(variant, str, true)
        if (bitmap != null && f[variant.a] === entry && entry.b == generation) {
            l(variant, bitmap)
        }
    }

    /** Original oa9.l: store a bitmap in both caches and notify listeners. */
    fun l(variant: da9, bitmap: Bitmap) {
        g.c(bitmap, variant, bitmap.allocationByteCount)
        d(variant.a).a[variant.b] = ca9.b
        j(variant.a)
    }

    /** Original oa9.m: replace a portrait with freshly decoded bytes. */
    suspend fun m(str: String, bytes: ByteArray) {
        val generation = k
        val bitmap = withContext(Dispatchers.Default) { ui1.d(bytes, 0) }
        if (bitmap == null || generation != k) return
        val key = ui1.a(str)
        val entry = d(key)
        val states = entry.a
        val sizes = states.keys.toList()
        for (size in sizes) {
            g.e(da9(key, size))
        }
        states.clear()
        entry.b++
        l(da9(key, 0), bitmap)
        a.T(key, bytes)
    }

    /** Original oa9.n: clear memory and disk caches, cancel in-flight work. */
    suspend fun n() {
        f.clear()
        g.f()
        h.clear()
        i = emptySet()
        k++
        val requests = j.values.toList()
        j.clear()
        for (request in requests) {
            request.b.cancel(null)
        }
        a.S()
        j(null)
    }

    /** Original ga9: decode on the Default dispatcher. */
    private fun diskBitmap(variant: da9): Bitmap? {
        val start = SystemClock.elapsedRealtimeNanos()
        var bitmap: Bitmap?
        try {
            val bytes = a.J(variant.a)
            bitmap = if (bytes == null) null else ui1.d(bytes, variant.b)
            if (bitmap != null) {
                g.c(bitmap, variant, bitmap.allocationByteCount)
                d(variant.a).a[variant.b] = ca9.b
            }
        } catch (th: Throwable) {
            recordLoad(start)
            throw th
        }
        recordLoad(start)
        return bitmap
    }

    /** Original g6 case 26: account disk time and reset the window. */
    private fun recordLoad(startNanos: Long) {
        l += (SystemClock.elapsedRealtimeNanos() - startNanos) / 1000000.0
        if (!m) {
            m = true
            c.launch(Dispatchers.Main) {
                l = 0.0
                m = false
            }
        }
    }

    /** Original ia9: OkHttp GET; only a decodable body counts as success. */
    private suspend fun download(url: String): ByteArray? {
        return try {
            val request = Request.Builder().url(url).build()
            val response = b.newCall(request).execute()
            response.use {
                if (it.isSuccessful) {
                    val bytes = it.body!!.bytes()
                    if (ui1.f(bytes) != null) bytes else null
                } else {
                    null
                }
            }
        } catch (th: Throwable) {
            null
        }
    }

    private fun effectiveSize(size: Int): Int = if (size == 0) Int.MAX_VALUE else size

    companion object {
        @JvmField
        val n: List<Int> = listOf(144, 216, 324, 486, 729)

        @JvmStatic
        fun b(l: Long?): Boolean =
            l == null || SystemClock.elapsedRealtime() - l >= 60000

        @JvmStatic
        fun f(oa9Var: oa9, str: String, d: Double?): Bitmap? =
            oa9Var.e(ui1.a(str), str, d)
    }
}
