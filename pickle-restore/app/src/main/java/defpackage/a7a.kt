package defpackage

import android.util.Log
import java.util.Locale
import java.util.concurrent.atomic.AtomicReference
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import okhttp3.OkHttpClient

/** a7a.java coroutine states reconstructed from apktool/smali_classes2/a7a.smali. */
class a7a(
    @JvmField val f: Int,
    @JvmField val g: c7a,
    @JvmField val X: String,
    @JvmField val Y: f7a,
    completion: lc3<*>?
) : h9b(2, completion), q75 {
    @JvmField var a: f7a? = null
    @JvmField var b: cv5? = null
    @JvmField var c: x7a? = null
    @JvmField var d: Int? = null
    @JvmField var e: Int = 0

    fun create(scope: Any?, next: lc3<*>?): lc3<*> = a7a(f, g, X, Y, next)
    override fun invoke(first: Any?, second: Any?): Any? =
        (create(first as ye3, second as lc3<*>) as a7a).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        val unit = Unit
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        val manager = g
        var executable: f7a?
        var shared: cv5?
        var secure: x7a?
        var version: Int?
        var digest: String?

        when (e) {
            0, 1 -> {
                var response: Any? = result
                if (e == 0) {
                    CoroutineResultAbi.throwOnFailure(response)
                    e = 1
                    response = qce.g(j54.a, aw3(Y, manager, null, 26), this)
                    if (response === suspended) return suspended
                } else {
                    CoroutineResultAbi.throwOnFailure(response)
                }
                executable = response as f7a?
                if (executable == null || f != manager.t) return unit
                // Original cv5 case 21 stores AtomicReference(k6a.a) in b; active cv5 is a holder.
                shared = cv5(AtomicReference<Any?>(k6a.a), 21)
                val current = executable
                val server = manager.a
                val device = manager.e
                val eventStore = manager.f
                val runtime = manager.g
                val account = manager.l
                val hook = q1(1, manager, c7a::class.java,
                    "applyPublish", "applyPublish(Ljava/util/Map;)V", 0, 23)
                val session: e6 = manager.b
                val http: OkHttpClient = manager.j
                val bridge = manager.h
                val identity = manager.i
                X.javaClass
                server.javaClass
                // Original getClass() null checks; account's u6a type is not restored.
                (account as Any).javaClass
                session.javaClass
                http.javaClass

                val params = JsonObject(linkedMapOf(
                    "platform" to JsonPrimitive("android"),
                    "app_version" to JsonPrimitive("1.1.19"),
                    "app_build" to JsonPrimitive("462543"),
                    "system_version" to JsonPrimitive(device.a),
                    "model" to JsonPrimitive(device.b),
                    "server_target" to JsonPrimitive(server.a),
                    "user_id" to JsonPrimitive(X),
                    "program_origin" to JsonPrimitive(current.c.a),
                    "locale" to JsonPrimitive(Locale.getDefault().toString()),
                    "debug_build" to JsonPrimitive(false)
                ))
                secure = x7a(
                    q6a(
                        l6a(shared, eventStore, runtime, params, account, X, hook),
                        m6a(shared, session, http, bridge, identity, null)
                    )
                )
                a = current
                b = shared
                c = secure
                e = 2
                val checked = qce.g(secure.c, n7a(secure, current.a, null, 1), this)
                if (checked === suspended) return suspended
                version = checked as Int?
            }
            2 -> {
                secure = c!!
                shared = b!!
                executable = a!!
                CoroutineResultAbi.throwOnFailure(result)
                version = result as Int?
            }
            3 -> {
                version = d
                secure = c!!
                shared = b!!
                executable = a!!
                CoroutineResultAbi.throwOnFailure(result)
                digest = result as String?
                return finish(manager, secure, shared, executable, version, digest, unit)
            }
            else -> {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
        }

        a = executable
        b = shared
        c = secure
        d = version
        e = 3
        val signature = qce.g(j54.a, g6(executable, null, 29), this)
        if (signature === suspended) return suspended
        digest = signature as String?
        return finish(manager, secure!!, shared!!, executable!!, version, digest, unit)
    }

    private fun finish(
        manager: c7a,
        secure: x7a,
        shared: cv5,
        current: f7a,
        version: Int?,
        digest: String?,
        unit: Unit
    ): Any? {
        if (f != manager.t) {
            secure.a()
            return unit
        }
        if (version == null) {
            Log.e("SecureExecutor", "secure program failed to evaluate")
            secure.a()
            return unit
        }
        if (current.c === e7a.Server) {
            val storage = manager.d.b as t8
            val raw = storage.d("secure.program_version")
            val savedVersion = if (raw == null) 0 else raw.toIntOrNull() ?: 0
            val minimum = maxOf(savedVersion, manager.c)
            if (version < minimum) {
                Log.e("SecureExecutor", "secure program rejected: version " + version + " is below " + minimum)
                secure.a()
                return unit
            }
            if (version > savedVersion) storage.f("secure.program_version", version.toString())
        }
        val state = shared.b as AtomicReference<Any?>
        val loading = k6a.a
        val opened = k6a.b
        while (!state.compareAndSet(loading, opened) && state.get() === loading) {
        }
        manager.q = shared
        manager.p = secure
        manager.l.b(version, digest)
        val runtime = manager.l
        val execute: Boolean = synchronized(runtime.b) {
            if (runtime.f) false
            else {
                runtime.f = true
                true
            }
        }
        if (execute) runtime.a()
        x7a.j
        secure.f("session_ready", emptyMap<String, Any?>(), null)
        return unit
    }
}
