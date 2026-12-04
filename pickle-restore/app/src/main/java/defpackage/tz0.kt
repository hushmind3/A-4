package defpackage

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.serialization.json.JsonPrimitive
import kotlin.coroutines.intrinsics.suspendCoroutineUninterceptedOrReturn

/** Original BrowserLiveViewUrlResult (uz0.java). */
class uz0(@JvmField val a: String, @JvmField val b: String?, @JvmField val c: String?) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is uz0 && a == other.a && b == other.b && c == other.c)
    override fun hashCode(): Int = (a.hashCode() * 31 + (b?.hashCode() ?: 0)) * 31 + (c?.hashCode() ?: 0)
    override fun toString(): String = "BrowserLiveViewUrlResult(status=$a, error=$b, url=$c)"
}

/** Original nz0.java: names of server-driven local bindings. */
class nz0(
    @JvmField val a: String?,
    @JvmField val b: String?,
    @JvmField val c: String?,
    @JvmField val d: String?,
    @JvmField val e: String?,
    @JvmField val f: String?
)

/** The l01 browser view boundary; implemented by the actual native view, not simulated here. */
interface BrowserLiveViewPort {
    val closed: Boolean
    suspend fun isConnected(): Boolean
    fun load(url: String, reload: Boolean)
    fun setActive(active: Boolean)
}

/**
 * Original tz0.java / tz0.smali (a-j), lz0 mode 1.
 * Host-specific js0, ay5, l01 adapters must be composed by the original caller.
 * All UI and server operations go through those ports.
 */
class tz0(
    @JvmField val a: String,
    @JvmField val b: nz0,
    @JvmField val c: (String, JsonPrimitive) -> Unit,
    @JvmField var d: ay5,
    @JvmField val e: CoroutineScope,
    @JvmField val f: BrowserLiveViewPort,
    @JvmField val g: () -> String?
) {
    @JvmField var h = false
    @JvmField var i: String? = null
    @JvmField var j = false
    @JvmField var k: Job? = null
    @JvmField var l: String? = null
    @JvmField var m = false
    @JvmField var n = false
    @JvmField var o = false
    @JvmField var p = false
    @JvmField var q = false
    @JvmField var r: String? = null

    fun a(message: String) {
        if (r != null || m) return
        if (r != message) {
            r = message
            e(b.e, JsonPrimitive(message))
        }
        e(b.f, JsonPrimitive(false))
        f.setActive(false)
        e.launch {
            delay(1400L)
            d()
        }
    }

    suspend fun b() {
        if (q) return
        j(true)
        try {
            while (currentCoroutineContext().isActive && !m && r == null) {
                val answer = l ?: return
                val result = suspendCoroutineUninterceptedOrReturn<Any?> { next ->
                    d.c!!.invoke(kq1(a, answer, null, 124), next)
                } as zx5
                if (result.a) {
                    l = null
                    h(false)
                    d()
                    return
                }
                if (result.b != "transport") {
                    l = null
                    h(false)
                    return
                }
                h(true)
                delay(5000L)
            }
        } finally {
            j(false)
        }
    }

    suspend fun c() {
        val previousUrl = i ?: return
        if (r != null || m || f.closed) return
        if (f.isConnected()) return
        val result = (suspendCoroutineUninterceptedOrReturn<Any?> { next ->
            d.a!!.invoke(a, next)
        } as uz0?) ?: return
        if (result.a == "ok") {
            f.load(previousUrl, true)
        } else {
            when (result.b) {
                "not_pending" -> a("This request is no longer active.")
                "browser_gone" -> a("The browser session has ended.")
            }
        }
    }

    fun d() {
        if (m) return
        m = true
        d.d!!.invoke(a)
    }

    fun e(key: String?, value: JsonPrimitive) {
        if (key != null) c(key, value)
    }

    suspend fun f() {
        while (currentCoroutineContext().isActive && !m) {
            if (!j) {
                g()
                c()
            }
            if (l != null) b()
            delay(if (i == null) 5000L else 60000L)
        }
    }

    suspend fun g() {
        if (r != null || m) return
        val result = suspendCoroutineUninterceptedOrReturn<Any?> { next ->
            d.a!!.invoke(a, next)
        } as uz0?
        if (result == null) {
            if (i == null) i(true)
            return
        }
        val url = result.c
        if (result.a == "ok" && url != null) {
            i(false)
            if (i == null) {
                i = url
                f.load(url, false)
            }
            return
        }
        when (result.b) {
            "not_pending" -> a("This request is no longer active.")
            "browser_gone" -> a("The browser session has ended.")
            else -> if (i == null) i(true)
        }
    }

    fun h(value: Boolean) {
        if (p == value) return
        p = value
        e(b.c, JsonPrimitive(value))
    }

    fun i(value: Boolean) {
        if (o == value) return
        o = value
        e(b.b, JsonPrimitive(value))
    }

    fun j(value: Boolean) {
        if (q == value) return
        q = value
        e(b.d, JsonPrimitive(value))
    }
}
