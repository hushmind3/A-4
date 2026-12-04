package defpackage

import com.pickle.client.secure.SecureBridgeError
import java.util.Base64
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive

/**
 * Original: src/sources/defpackage/i6a.java
 * Pickle secure bridge argument parser: all original a-j methods.
 * Uses v3b Boolean parsing and the official Kotlin numeric parser corresponding
 * to the original j4b.m (isValidFloat followed by Double.parseDouble).
 * Source acquisition only; native execution wiring is intentionally untouched.
 */
class i6a(@JvmField val a: Map<String, JsonElement>) {
    companion object {
        @JvmStatic
        fun d(value: JsonElement): Double? {
            if (value !is JsonPrimitive || value.isString) return null
            if (v3b.b(value.content) != null) return null
            return value.content.toDoubleOrNull()
        }

        @JvmStatic
        fun e(value: JsonElement): String? =
            if (value is JsonPrimitive && value.isString) value.content else null
    }

    fun a(key: String): Boolean? {
        val value = a[key]
        if (value !is JsonPrimitive || value.isString) return null
        return v3b.b(value.content)
    }

    fun b(key: String): ByteArray {
        val value = a[key] ?: throw SecureBridgeError(
            "invalid_argument", "$key must be a base64url string"
        )
        val raw = e(value) ?: throw SecureBridgeError(
            "invalid_argument", "$key must be a base64url string"
        )
        var encoded = raw.replace('-', '+').replace('_', '/')
        while (encoded.length % 4 != 0) encoded += "="
        val decoded = try {
            Base64.getDecoder().decode(encoded)
        } catch (_: IllegalArgumentException) {
            null
        }
        return decoded ?: throw SecureBridgeError(
            "invalid_argument", "$key must be a base64url string"
        )
    }

    fun c(key: String): List<ByteArray> {
        val value = a[key]
        if (value == null || value === JsonNull) return emptyList()
        if (value !is JsonArray) {
            throw SecureBridgeError("invalid_argument", "$key must be an array")
        }
        val output = ArrayList<ByteArray>(value.size)
        for (item in value) {
            val raw = e(item) ?: throw SecureBridgeError(
                "invalid_argument", "$key must contain base64url strings"
            )
            var encoded = raw.replace('-', '+').replace('_', '/')
            while (encoded.length % 4 != 0) encoded += "="
            val decoded = try {
                Base64.getDecoder().decode(encoded)
            } catch (_: IllegalArgumentException) {
                null
            }
            output.add(decoded ?: throw SecureBridgeError(
                "invalid_argument", "$key must contain base64url strings"
            ))
        }
        return output
    }

    fun f(key: String): Long {
        val numeric = a[key]?.let { d(it) }
        if (numeric != null &&
            Math.rint(numeric) == numeric &&
            Math.abs(numeric) < 1.0E15
        ) {
            return numeric.toLong()
        }
        throw SecureBridgeError("invalid_argument", "$key must be an integer")
    }

    fun g(key: String): ByteArray {
        val value = a[key]
        if (value == null || value === JsonNull) return ByteArray(0)
        val raw = e(value) ?: throw SecureBridgeError(
            "invalid_argument", "$key must be a base64url string"
        )
        var encoded = raw.replace('-', '+').replace('_', '/')
        while (encoded.length % 4 != 0) encoded += "="
        val decoded = try {
            Base64.getDecoder().decode(encoded)
        } catch (_: IllegalArgumentException) {
            null
        }
        return decoded ?: throw SecureBridgeError(
            "invalid_argument", "$key must be a base64url string"
        )
    }

    fun h(key: String): Double? = a[key]?.let { d(it) }

    fun i(key: String): String? = a[key]?.let { e(it) }

    fun j(key: String): String =
        a[key]?.let { e(it) } ?: throw SecureBridgeError(
            "invalid_argument", "$key must be a string"
        )
}
