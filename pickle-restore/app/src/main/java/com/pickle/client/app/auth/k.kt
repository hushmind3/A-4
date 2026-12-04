package com.pickle.client.app.auth

import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.util.Log
import java.io.File
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * Login session sealing and legacy-key validation.
 * Original: src/sources/com/pickle/client/app/auth/k.java.
 * Recovered missing directory logic against apktool/smali_classes2/com/pickle/client/app/auth/k.smali.
 */
class k private constructor() {
    companion object {
        @JvmField val a = k()
        @JvmField val b = listOf("login_session.", "app_attestation.")
        @JvmField val c: ByteArray = "pickle.login.wrap.control".toByteArray(Charsets.UTF_8)

        /** Format: 12-byte random GCM nonce, ciphertext, 16-byte authentication tag. */
        @JvmStatic fun a(secretKey: SecretKey, envelope: ByteArray): ByteArray {
            require(envelope.size >= 28) { "invalid AES-GCM envelope" }
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, secretKey, GCMParameterSpec(128, envelope, 0, 12))
            return cipher.doFinal(envelope, 12, envelope.size - 12)
        }

        @JvmStatic fun b(secretKey: SecretKey, plaintext: ByteArray): ByteArray {
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.ENCRYPT_MODE, secretKey)
            val iv = cipher.iv
            require(iv.size == 12) { "Unexpected AES-GCM nonce length" }
            return iv + cipher.doFinal(plaintext)
        }

        @JvmStatic fun c(requireExisting: Boolean): SecretKey? {
            try {
                val key = e().getKey("pickle.login.wrap", null) as? SecretKey
                if (key == null && requireExisting && Build.VERSION.SDK_INT < 31) {
                    throw SealUnavailableException(null)
                }
                return key
            } catch (error: SealUnavailableException) {
                throw error
            } catch (error: Exception) {
                throw SealUnavailableException(error)
            }
        }

        @JvmStatic fun d(alias: String): SecretKey {
            val generator = KeyGenerator.getInstance("AES", "AndroidKeyStore")
            generator.init(
                KeyGenParameterSpec.Builder(alias, 3)
                    .setBlockModes("GCM")
                    .setEncryptionPaddings("NoPadding")
                    .setKeySize(256)
                    .build()
            )
            return generator.generateKey()
        }

        @JvmStatic fun e(): KeyStore =
            KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

        private fun probeControlKey(): Boolean {
            return try {
                val probeKey = d("pickle.login.wrap.control")
                a(probeKey, b(probeKey, c)).contentEquals(c)
            } catch (_: Exception) {
                false
            } finally {
                try { e().deleteEntry("pickle.login.wrap.control") } catch (_: Exception) {}
            }
        }

        /**
         * The original retries once when AndroidKeystore's vendor-key probe works,
         * then discards an invalidated login wrap key. Other failures stay visible.
         */
        @JvmStatic fun <T> h(operation: (SecretKey) -> T, requireExisting: Boolean): T? {
            fun attempt(): T? {
                val key = c(requireExisting) ?: return null
                return try {
                    operation(key)
                } catch (error: Exception) {
                    throw SealUnavailableException(error)
                }
            }
            return try {
                attempt()
            } catch (first: SealUnavailableException) {
                if (!probeControlKey()) throw first
                try {
                    attempt()
                } catch (_: SealUnavailableException) {
                    try { e().deleteEntry("pickle.login.wrap") } catch (_: Exception) {}
                    Log.w("LoginSessionController", "seal_key_discarded")
                    null
                }
            }
        }
    }

    @Synchronized fun f(envelope: ByteArray): ByteArray? {
        if (envelope.size < 28) return null
        return h({ secretKey -> a(secretKey, envelope) }, true)
    }

    /**
     * Smali confirms required-key mode is activated by a matching .bin file
     * with one of the two original prefixes; null/unlistable directory also requires it.
     */
    @Synchronized fun g(directory: File?, plaintext: ByteArray): ByteArray {
        val entries = directory?.list()
        val requireExisting = entries == null ||
            entries.any { entry -> entry.endsWith(".bin") && b.any(entry::startsWith) }
        return h({ secretKey -> b(secretKey, plaintext) }, requireExisting)
            ?: b(d("pickle.login.wrap"), plaintext)
    }
}
