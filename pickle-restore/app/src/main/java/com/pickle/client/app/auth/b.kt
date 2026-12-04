package com.pickle.client.app.auth

import android.content.Context
import android.os.SystemClock
import android.util.Log
import defpackage.a47
import defpackage.ec3
import defpackage.fc6
import defpackage.j2b
import defpackage.mda
import defpackage.nm4
import defpackage.u10
import defpackage.zye
import java.io.File
import java.io.FileOutputStream
import java.security.KeyStore
import java.security.MessageDigest
import java.util.Base64
import java.util.concurrent.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Deferred
import kotlinx.serialization.json.Json

// Source: src/sources/com/pickle/client/app/auth/b.java
// Enrollment controller: original a/g/h reconstructed from b.java and b.smali.
// External a47 request executor and key vendor remain separate dependencies.
class b(@JvmField val a: a47, context: Context, environment: mda) {
    companion object {
        @JvmField val t: List<Double> = listOf(15.0, 60.0, 300.0, 900.0)
        @JvmField val u: Set<String> = setOf("invalid_input", "invalid_proof")
    }

    @JvmField val b: a = a(context, environment)
    @JvmField val c: File = File(context.filesDir, "app_attestation." + environment.a + ".bin")
    @JvmField val d: (ByteArray) -> ByteArray = { bytes ->
        com.pickle.client.app.auth.k.a.g(context.filesDir, bytes)
    }
    @JvmField val e: (ByteArray) -> ByteArray? = com.pickle.client.app.auth.k.a::f
    @JvmField val f: () -> Double = { System.currentTimeMillis() / 1000.0 }
    @JvmField val g: () -> Double = { SystemClock.elapsedRealtime() / 1000.0 }
    @JvmField val h: CoroutineDispatcher = kotlinx.coroutines.Dispatchers.IO.limitedParallelism(1)
    @JvmField val i: ec3 = zye.a(kotlinx.coroutines.SupervisorJob() + h)
    @JvmField var j: String? = null
    @JvmField var k: Boolean = false
    @JvmField var l: j2b = j2b(null, 3)
    @JvmField var m: Boolean = false
    @JvmField var n: Deferred<*>? = null
    @JvmField var o: Pair<*, *>? = null
    @JvmField var p: Int = 0
    @JvmField var q: Pair<*, *>? = null
    @JvmField var r: Boolean = false
    @JvmField var s: Boolean = false

    fun b(): fc6? {
        val pending = l.a ?: return null
        return if (pending.d == j) pending else null
    }

    fun c() {
        val existing = l
        if (existing.a != null && !i(j2b.a(existing, null, null, 2))) return
        try {
            b.d = null
            try {
                val keys = KeyStore.getInstance("AndroidKeyStore")
                keys.load(null)
                keys.deleteEntry("pickle.app.key")
                j = null
                k = true
                r = true
            } catch (vendor: AppKeyVendorError) {
                throw vendor
            } catch (failure: Exception) {
                throw AppKeyVendorError.Failed(failure)
            }
        } catch (_: AppKeyVendorError) {
            // Matches the original controller's protected clean-up path.
        }
    }

    fun d(): u10? {
        val result = o ?: return null
        val state = result.first as u10
        val time = (result.second as Number).toDouble()
        val delay = if (state == u10.a) 60.0
            else t[kotlin.math.min(p, t.size) - 1]
        return if ((g.invoke() as Number).toDouble() - time < delay) state else null
    }

    fun e(interval: Double): Boolean {
        val current = l.b ?: return false
        if (current.a != j) return false
        val age = (f.invoke() as Number).toDouble() - current.b
        return age >= 0.0 && age < interval
    }

    @Throws(Exception::class)
    fun f(): Boolean {
        if (m) {
            if (k) return true
            val raw = b.e(l.a != null)
            j = raw?.let { Base64.getEncoder().encodeToString(it) }
            k = true
            return true
        }

        val restored: j2b? = if (c.isFile) {
            try {
                val opened = e.invoke(c.readBytes()) as? ByteArray
                if (opened == null) j2b(null, 3)
                else try {
                    Json.decodeFromString(j2b.Companion.serializer(), String(opened, Charsets.UTF_8)) as j2b
                } catch (_: Exception) {
                    j2b(null, 3)
                }
            } catch (_: Exception) {
                null
            }
        } else {
            j2b(null, 3)
        }

        if (restored != null) {
            l = restored
            m = true
            if (k) return true
            try {
                val bytes = b.e(l.a != null)
                j = bytes?.let { Base64.getEncoder().encodeToString(it) }
                k = true
                return true
            } catch (failure: AppKeyVendorError) {
                if (failure is AppKeyVendorError.Invalidated) c()
            }
        }
        return false
    }

    fun i(updated: j2b): Boolean {
        val temporary = File(c.parentFile, c.name + ".tmp")
        val replaced = try {
            val serialized = Json.encodeToString(j2b.Companion.serializer(), updated)
            val sealed = d.invoke(serialized.toByteArray(Charsets.UTF_8)) as ByteArray
            FileOutputStream(temporary).use { stream ->
                stream.write(sealed)
                stream.fd.sync()
            }
            temporary.renameTo(c)
        } catch (_: Exception) {
            false
        }
        if (replaced) {
            l = updated
            return true
        }
        temporary.delete()
        return false
    }

    fun j(problem: LoginSessionRequestError, challenge: String): u10 {
        val mapped = when {
            problem.b == 404 -> u10.b
            u.contains(problem.a) -> u10.c
            else -> u10.d
        }
        if (mapped == u10.c) {
            i(j2b.a(l, null, nm4((f.invoke() as Number).toDouble(), challenge), 1))
        }
        return mapped
    }

    fun k(bytes: ByteArray): String? =
        try {
            Base64.getEncoder().encodeToString(b.g(bytes))
        } catch (failure: AppKeyVendorError) {
            if (failure is AppKeyVendorError.Invalidated) c()
            null
        }

    /**
     * Original b.a: enrollment wrapper.
     * Cancellation is never swallowed, but other errors produce TRANSIENT_FAILURE.
     */
    suspend fun a(): u10 {
        return try {
            h()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            Log.w(
                "AppAttestationController",
                "app_key_enrollment error=" + failure.javaClass.simpleName
            )
            u10.d
        }
    }

    /**
     * Original b.g: fetch the attestation challenge, preserving the HTTP 404 latch.
     * The request executor a47.g has to be restored independently.
     */
    suspend fun g(): String {
        return try {
            a.g().a
        } catch (failure: LoginSessionRequestError) {
            if (failure.b == 404) s = true
            throw failure
        }
    }

    /**
     * Original b.h enrollment:
     * load/create AndroidKeyStore key -> challenge -> sign ->
     * SHA-256 requestHash -> 60s Play Integrity token -> ticket -> sealed record.
     * Response fields and counter retention match b.smali; no success on failed storage.
     */
    suspend fun h(): u10 {
        val transient = u10.d
        if (!f()) return transient

        val publicKey = j ?: try {
            val keypair = try {
                com.pickle.client.app.auth.a.c("pickle.app.key")
            } catch (vendor: AppKeyVendorError) {
                throw vendor
            } catch (failure: Exception) {
                throw AppKeyVendorError.Failed(failure)
            }
            b.d = keypair.private
            Base64.getEncoder().encodeToString(keypair.public.encoded).also { j = it }
        } catch (_: AppKeyVendorError) {
            return transient
        }

        val challenge = try {
            g()
        } catch (failure: LoginSessionRequestError) {
            return j(failure, publicKey)
        }

        val message = "pickle-app-key-v1\n$challenge\n$publicKey".toByteArray(Charsets.UTF_8)
        val proof = try {
            Base64.getEncoder().encodeToString(b.g(message))
        } catch (failure: AppKeyVendorError) {
            if (failure is AppKeyVendorError.Invalidated) c()
            return transient
        }

        val integrityHash = MessageDigest.getInstance("SHA-256")
            .digest(message)
            .joinToString(separator = "") { byte -> String.format("%02x", byte) }

        val integrityToken = try {
            b.d(integrityHash)
        } catch (_: AppKeyVendorError.Unsupported) {
            return u10.b
        } catch (_: AppKeyVendorError) {
            return transient
        }

        return try {
            val ticket = a.a(challenge, publicKey, proof, integrityToken)
            val counter = b()?.e ?: 0L
            val record = fc6(
                ticket.a,
                (f.invoke() as Number).toDouble(),
                ticket.b,
                publicKey,
                counter
            )
            if (i(j2b(record, 2))) u10.a else transient
        } catch (failure: LoginSessionRequestError) {
            j(failure, publicKey)
        }
    }

}
