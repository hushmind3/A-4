package defpackage

import com.pickle.client.protocol.account.AccountAuthorizationError
import android.os.SystemClock
import kotlinx.serialization.json.Json
import com.pickle.client.app.auth.k as LoginSeal
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.Collections
import okhttp3.OkHttpClient
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn

/**
 * PARTIAL original u47 login session coordinator.
 *
 * Sources: src/sources/defpackage/u47.java,
 * apktool/smali_classes2/u47.smali.
 *
 * Original constructor, all 17 non-static fields, and synchronous j/h/l/m/o/q
 * paths restored. Coroutine paths e/f/g/i/p restored from original u47 and l47/f47.
 * Session acceptance a follows g47.smali. Authorization methods b,c,d,k,n
 * are NOT YET PORTED and MUST NOT be replaced with guessed defaults.
 */
class u47(
    @JvmField val b: a47,
    @JvmField val c: hl6,
    @JvmField val d: File,
    sessionState: t2a,
    @JvmField val e: iz,
    @JvmField val f: OkHttpClient,
    market: mda
) : v6 {
    companion object {
        @JvmField val s: c47 = c47()
    }

    @JvmField val g: (ByteArray) -> ByteArray = { LoginSeal.a.g(d.parentFile, it) }
    @JvmField val h: () -> t2a = { c47.e(d) }
    @JvmField val i: () -> Double = { SystemClock.elapsedRealtime() / 1000.0 }
    @JvmField var j: dh1? = null
    @JvmField val k: Mutex = Mutex()
    @JvmField val l: Any = Any()
    @JvmField val m: Mutex = Mutex()
    @JvmField var n: s26? = (sessionState as? r2a)?.a
    @JvmField var o: Boolean = sessionState != s2a.a
    @JvmField var p: Double? = null
    @JvmField var q: List<d47> = emptyList()
    @JvmField var r: Long = 0L

    /** Original u47.a / g47: persist before publishing, then notify and latch the same generation. */
    suspend fun a(session: s26?, requestKey: fc9?, acceptedAt: Double) {
        val expiresAt = c47.c(acceptedAt, session!!.c)
        withContext(NonCancellable) {
            val generation = m.withLock {
                withContext(Dispatchers.IO) { q(session) }
                synchronized(l) {
                    r += 1
                    n = session
                    o = true
                    p = expiresAt
                    q = c47.f(emptyList(), session.c, requestKey, expiresAt, this@u47.i.invoke())
                    r
                }
            }
            suspendCoroutineUninterceptedOrReturn<Any?> { continuation ->
                e.invoke(session.a, continuation)
            }
            withContext(Dispatchers.Main.immediate) {
                if (synchronized(l) { r } == generation) c.a(session.a)
            }
        }
    }

    /** Original u47.e + l47(mode 0): generation-guarded sealed file removal. */
    suspend fun e(generation: Long) {
        m.withLock {
            withContext(Dispatchers.IO) {
                if (synchronized(l) { r } == generation) d.delete()
            }
        }
    }

    /** Original u47.f: invalidate only the expected generation, then reconcile persistent state. */
    suspend fun f(expectedGeneration: Long?) {
        val generation = synchronized(l) {
            if (expectedGeneration != null && r != expectedGeneration) return
            r += 1
            n = null
            o = true
            p = null
            q = emptyList()
            r
        }
        withContext(NonCancellable) {
            e(generation)
            withContext(Dispatchers.Main.immediate) {
                if (synchronized(l) { r } == generation) {
                    c.clear()
                }
            }
        }
    }

    /** Original u47.g: generation-specific session invalidation and terminal error. */
    suspend fun g(generation: Long): AccountAuthorizationError.SessionEnded {
        f(generation)
        return AccountAuthorizationError.SessionEnded.a
    }

    /** Original u47.i: lazily load sealed state and reconcile the login-user latch. */
    suspend fun i(): e47 {
        val snapshot = o()
        if (snapshot.d) return snapshot
        val state = withContext(Dispatchers.IO) { h() }
        if (state == s2a.a) throw AccountAuthorizationError.AppKeyUnavailable.a
        synchronized(l) {
            if (!o) {
                n = (state as? r2a)?.a
                o = true
            }
        }
        withContext(Dispatchers.Main.immediate) { j() }
        return o()
    }

    /** Original u47.p + f47(mode 1): serialize only the current session generation. */
    suspend fun p(session: s26, generation: Long): Boolean = m.withLock {
        withContext(Dispatchers.IO) {
            if (synchronized(l) { r } != generation) {
                false
            } else {
                try {
                    q(session)
                    true
                } catch (failure: Exception) {
                    Log.w("LoginSessionController", "login_session_write_failed error=" + failure.javaClass.simpleName)
                    false
                }
            }
        }
    }

    /** Original u47.h: 30s lifetime safety margin, app-key and JWT expiry. */
    fun h(snapshot: e47, jwt: String, threshold: Long): Boolean {
        val expiry = snapshot.c ?: return false
        val now = this.i.invoke()
        if (expiry - now <= 30.0) return false
        if (l(jwt) == null && c47.d(jwt)) return false
        if (threshold <= 0L) return true
        val payload = c47.b(jwt) ?: return false
        val expires = payload.h("exp")?.c() ?: return false
        return expires > threshold.toDouble()
    }

    /** Original u47.j: reconcile the persisted login-user latch. */
    fun j(): Boolean {
        val session: s26? = synchronized(l) { n }
        if (session == null || c.b == session.a) return false
        val hadLatch = (c.b as String?) != null
        c.a(session.a)
        val telemetry = j
        if (telemetry != null) {
            val fields = Collections.singletonMap("had_latch", ufb(hadLatch))
            telemetry.i("login_latch_reconciled", fields)
        }
        return true
    }

    /** Original u47.l: reverse scan and expiry filter without reordering. */
    fun l(jwt: String): fc9? {
        val now = this.i.invoke()
        synchronized(l) {
            val cursor = q.listIterator(q.size)
            while (cursor.hasPrevious()) {
                val entry = cursor.previous()
                if (entry.a == jwt &&
                    (entry.c == null || entry.c!! > now)
                ) {
                    return entry.b
                }
            }
        }
        return null
    }

    /** Original u47.m: replace login latch callback. */
    fun m(callback: () -> Unit) {
        c.c = callback
    }

    /** Original u47.o: atomic snapshot of four coordinated fields. */
    fun o(): e47 =
        synchronized(l) {
            e47(n, r, p, o)
        }

    /** Original u47.q: sealed file save, fsync, same-dir tmp, rename/delete. */
    fun q(session: s26) {
        val json = Json.encodeToString(s26.serializer(), session)
        val payload = g(json.toByteArray(Charsets.UTF_8))
        val parent = d.parentFile
        parent?.mkdirs()
        val temp = File(parent, d.name + ".tmp")
        try {
            FileOutputStream(temp).use { stream ->
                stream.write(payload)
                stream.fd.sync()
            }
            if (!temp.renameTo(d)) {
                throw IOException("sealed file rename failed")
            }
        } catch (failure: Exception) {
            temp.delete()
            throw failure
        }
    }
}
