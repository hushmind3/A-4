package defpackage

import com.pickle.client.app.auth.SealUnavailableException
import com.pickle.client.app.auth.k
import java.io.File
import java.io.IOException
import kotlinx.serialization.json.Json
import java.util.ArrayList
import java.util.Base64

/**
 * Original: src/sources/defpackage/c47.java.
 * First-party login-session helpers, not a replacement for any external SDK.
 * Uses existing restored Pickle k seal/open and s26 serializer contracts.
 */
class c47 {
    companion object {
        @JvmStatic fun a(token: String): String = "Bearer $token"

        // Original checks exactly three JWT parts; trims terminal '=' padding from payload.
        @JvmStatic fun b(token: String): v96? {
            val sections = token.split('.')
            if (sections.size != 3) return null
            val decoded = try {
                Base64.getUrlDecoder().decode(sections[1].trimEnd('='))
            } catch (_: Throwable) {
                return null
            }
            return q96.c(decoded)
        }

        // Expires relative to the supplied monotonic/request time, not wall-clock now.
        @JvmStatic fun c(now: Double, token: String): Double? {
            val payload = b(token) ?: return null
            val issuedAt = payload.h("iat")?.c() ?: return null
            val expiresAt = payload.h("exp")?.c() ?: return null
            return (expiresAt - issuedAt) + now
        }

        @JvmStatic fun d(token: String): Boolean =
            b(token)?.h("apk")?.c() == 1.0

        /**
         * Original: legacy login_session.bin moves to caller's file path.
         * Absent, sealed-unreadable and valid-held are distinct outcomes.
         */
        @JvmStatic fun e(file: File): t2a {
            try {
                val legacy = File(file.parentFile, "login_session.bin")
                if (!file.isFile && legacy.isFile) {
                    file.parentFile?.mkdirs()
                    if (!legacy.renameTo(file)) {
                        file.writeBytes(legacy.readBytes())
                        legacy.delete()
                    }
                }
                if (!file.isFile) return q2a.a
                val opened = k.a.f(file.readBytes()) ?: return q2a.a
                val parsed: s26? = try {
                    Json.decodeFromString(s26.serializer(), String(opened, Charsets.UTF_8))
                } catch (_: Throwable) {
                    null
                }
                return if (parsed != null) r2a(parsed) else q2a.a
            } catch (_: SealUnavailableException) {
                return s2a.a
            } catch (_: IOException) {
                return s2a.a
            }
        }

        // Keep the original input order. Do not filter an entry lacking expiresAt
        // as if it were valid, and append the request key only for apk=1 JWTs.
        @JvmStatic fun f(
            items: List<d47>, jwt: String, requestKey: fc9?,
            jwtExpiresAt: Double?, now: Double
        ): ArrayList<d47> {
            val filtered = ArrayList<d47>()
            for (candidate in items) {
                val expiresAt = candidate.c
                if (expiresAt != null && expiresAt > now) filtered.add(candidate)
            }
            if (requestKey == null || !d(jwt)) return filtered
            filtered.add(d47(jwt, requestKey, jwtExpiresAt))
            return filtered
        }
    }
}
