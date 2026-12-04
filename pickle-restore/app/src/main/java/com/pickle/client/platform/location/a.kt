package com.pickle.client.platform.location

import defpackage.*
import java.security.GeneralSecurityException
import java.security.ProviderException
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient

// Source: src/sources/com/pickle/client/platform/location/a.java
// PARTIAL: original network suspend f(...) is unresolved in JADX; c/d/e depend on f.
class a(
    @JvmField val a: e6,
    @JvmField val b: OkHttpClient,
    @JvmField val c: vp
) {
    companion object {
        @JvmField val e: MediaType = "application/json".toMediaType()
        @JvmField val f: Set<String> = setOf("invalid_token", "stale_activation")

        @JvmStatic fun a(bytes: ByteArray): String {
            val json = q96.c(bytes) ?: return String(bytes, Charsets.UTF_8)
            json.h("detail")?.e()?.let { return it }
            return json.h("error")?.e() ?: ""
        }
    }

    @JvmField var d: b75 = { false }

    fun b(): String? {
        synchronized(c.d!!) {
            if (!c.a) {
                val stored = (c.b as t8).d("location.collection_token")
                var decoded: String? = null
                if (stored != null) {
                    try {
                        val raw = Base64.getDecoder().decode(stored)
                        if (raw.size > 12) {
                            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
                            cipher.init(
                                Cipher.DECRYPT_MODE, qme.a(),
                                GCMParameterSpec(128, raw, 0, 12)
                            )
                            decoded = String(cipher.doFinal(raw, 12, raw.size - 12), Charsets.UTF_8)
                        }
                    } catch (_: IllegalArgumentException) {
                    } catch (_: GeneralSecurityException) {
                    } catch (_: ProviderException) {
                    }
                }
                c.e = decoded
                c.a = true
            }
            return c.e as String?
        }
    }
}
