package defpackage

import java.security.KeyFactory
import java.security.MessageDigest
import java.security.interfaces.ECPublicKey
import java.security.spec.X509EncodedKeySpec
import java.util.Base64
import kotlinx.serialization.json.*

/** Pickle release signature and public-key format helpers; original i7a.java + i7a.smali. */
abstract class i7a {
    companion object {
        @JvmField val a: Map<String,String> = mapOf(
            "c0d23d6ad406973f9559f3ba2d1ca01f84147d8ffc5b8445c224f98b9591801d" to
            "-----BEGIN PUBLIC KEY-----\nMFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE2G2Y+2tabdTV5BcGiBIx0a9fAFwr\nkBbmLSGtks4L3qX6yYY0zufBnhC8Ur/iy55GhWP/9A/bY2LhC30M9+RYtw==\n-----END PUBLIC KEY-----"
        )
        @JvmField val b: ByteArray = i("3059301306072a8648ce3d020106082a8648ce3d030107034200")

        @JvmStatic fun a(value: JsonElement): String?=(value as? JsonPrimitive)?.takeIf { it.isString }?.content
        @JvmStatic fun b(value: JsonElement): Long?=(value as? JsonPrimitive)?.let {
            if(it.isString) null else it.content.toLongOrNull()
        }
        @JvmStatic fun c(value: ByteArray): String =
            value.joinToString(separator="") { "%02x".format(it.toInt() and 0xff) }

        // Smali requires every character to be a lowercase hexadecimal digit (JADX lost a branch).
        @JvmStatic fun d(text: String): Boolean = text.length==64 && text.all { it in '0'..'9' || it in 'a'..'f' }
        @JvmStatic fun e(text: String): Boolean =
            text.all { (it.isLetterOrDigit() && it.code<128) || it=='+' || it=='/' || it=='=' }

        @JvmStatic fun f(pem: String): ECPublicKey? {
            val encoded=pem.lines().filter { it.isNotBlank() && !it.startsWith("-----") }.joinToString("")
            val bytes=h(encoded) ?: return null
            if(bytes.size!=91 || !bytes.copyOfRange(0,b.size).contentEquals(b)) return null
            return try { KeyFactory.getInstance("EC").generatePublic(X509EncodedKeySpec(bytes)) as? ECPublicKey }
            catch (_: Exception) { null }
        }
        @JvmStatic fun g(value: ByteArray): ByteArray = MessageDigest.getInstance("SHA-256").digest(value)
        @JvmStatic fun h(text: String): ByteArray? {
            if(!e(text)) return null
            return try { Base64.getDecoder().decode(text) } catch (_: IllegalArgumentException) { null }
        }
        @JvmStatic fun i(hex: String): ByteArray = ByteArray(hex.length/2) { at ->
            hex.substring(at*2,at*2+2).toInt(16).toByte()
        }
    }
}
