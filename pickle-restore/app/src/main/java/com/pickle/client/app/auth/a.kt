package com.pickle.client.app.auth

import android.content.Context
import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.util.Log
import com.google.android.play.core.integrity.IntegrityManagerFactory
import com.google.android.play.core.integrity.StandardIntegrityException
import com.google.android.play.core.integrity.StandardIntegrityManager
import java.util.concurrent.CancellationException
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import defpackage.mda
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.PrivateKey
import java.security.Signature
import java.security.cert.Certificate
import java.security.spec.ECGenParameterSpec

/**
 * Application attestation key management. Key creation, recovery and signatures
 * follow original a.java; Play Integrity token flow d follows mj.java and a.smali.
 */
class a(context: Context, market: mda) {
    companion object {
        @JvmField val f = setOf(-1, -2, -6)
        @JvmField val g = "pickle.app.key.control".toByteArray(Charsets.UTF_8)

        @JvmStatic fun b(privateKey: PrivateKey, payload: ByteArray): ByteArray {
            val signature = Signature.getInstance("SHA256withECDSA")
            signature.initSign(privateKey)
            signature.update(payload)
            return signature.sign()
        }

        @JvmStatic fun c(alias: String): KeyPair {
            val parameters = KeyGenParameterSpec.Builder(alias, 4)
                .setAlgorithmParameterSpec(ECGenParameterSpec("secp256r1"))
                .setDigests("SHA-256").build()
            return KeyPairGenerator.getInstance("EC", "AndroidKeyStore")
                .apply { initialize(parameters) }.generateKeyPair()
        }

        @JvmStatic fun f(owner: a, required: Boolean): ByteArray? {
            val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
            val key = store.getKey("pickle.app.key", null) as? PrivateKey
            if (key == null) {
                if (!required || Build.VERSION.SDK_INT >= 31) return null
                throw AppKeyVendorError.Failed(null)
            }
            owner.d = key
            val encoded = store.getCertificate("pickle.app.key")?.publicKey?.encoded
                ?: throw AppKeyVendorError.Failed(null)
            return encoded
        }
    }

    @JvmField val a: Context = context.applicationContext
    @JvmField val b: Long? = when (market.ordinal) {
        0 -> 779715102257L
        1 -> 293334706619L
        2 -> 857164824177L
        else -> throw IllegalArgumentException("Unsupported market ordinal")
    }
    @JvmField val c: Lazy<StandardIntegrityManager> = lazy { IntegrityManagerFactory.createStandard(a) }
    @Volatile @JvmField var d: PrivateKey? = null
    @JvmField val e = Any()

    /** Probe Android's key vendor with a temporary key and always clean it up. */
    fun a(): Boolean = synchronized(e) {
        val store = KeyStore.getInstance("AndroidKeyStore")
        var valid = false
        try {
            val temporary = c("pickle.app.key.control").private
            b(temporary, g)
            valid = true
        } catch (_: Exception) {
            valid = false
        } finally {
            try {
                store.load(null)
                store.deleteEntry("pickle.app.key.control")
            } catch (_: Exception) {
                valid = false
            }
        }
        valid
    }

    fun e(required: Boolean): ByteArray? {
        try {
            return f(this, required)
        } catch (error: AppKeyVendorError) {
            val valid = try {
                a()
            } catch (probeError: AppKeyVendorError) {
                throw AppKeyVendorError.Invalidated(probeError)
            }
            if (!valid) throw error
            try {
                return f(this, required)
            } catch (retryError: AppKeyVendorError) {
                throw AppKeyVendorError.Invalidated(retryError)
            }
        } catch (error: Exception) {
            throw AppKeyVendorError.Failed(error)
        }
    }

    fun g(payload: ByteArray): ByteArray {
        fun sign(): ByteArray {
            val key = d ?: run {
                val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
                (store.getKey("pickle.app.key", null) as? PrivateKey)
                    ?.also { d = it }
                    ?: throw AppKeyVendorError.Failed(null)
            }
            return b(key, payload)
        }
        try {
            return sign()
        } catch (error: Exception) {
            d = null
            val failure = if (error is AppKeyVendorError) error else AppKeyVendorError.Failed(error)
            if (!a()) throw failure
            try {
                return sign()
            } catch (retryError: Exception) {
                d = null
                val wrapped = if (retryError is AppKeyVendorError) retryError else AppKeyVendorError.Failed(retryError)
                throw AppKeyVendorError.Invalidated(wrapped)
            }
        }
    }

    /**
     * Original a.d / mj.invokeSuspend:
     * 60,000ms bound; Google Play Integrity prepare -> requestHash-bound token.
     * Unsupported only for the original -1/-2/-6 StandardIntegrityException codes.
     * Cancellation propagates and is never rewritten as an enrollment failure.
     */
    suspend fun d(requestHash: String): String {
        try {
            val cloudProject = b ?: throw AppKeyVendorError.Unsupported(null)
            val token = withTimeoutOrNull(60_000L) {
                val manager = c.value
                val provider = manager.prepareIntegrityToken(
                    StandardIntegrityManager.PrepareIntegrityTokenRequest
                        .builder()
                        .setCloudProjectNumber(cloudProject)
                        .build()
                ).await()
                provider.request(
                    StandardIntegrityManager.StandardIntegrityTokenRequest
                        .builder()
                        .setRequestHash(requestHash)
                        .build()
                ).await().token()
            }
            return token ?: throw AppKeyVendorError.Failed(null)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            val code = (failure as? StandardIntegrityException)?.errorCode
            Log.w(
                "AndroidAppKeyVendor",
                "play_integrity_error code=" + (code?.toString() ?: failure.javaClass.simpleName)
            )
            if (code != null && code in f) throw AppKeyVendorError.Unsupported(failure)
            throw AppKeyVendorError.Failed(failure)
        }
    }

}
