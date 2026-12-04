package defpackage

import java.util.LinkedHashMap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/** Original u6a.java / u6a.smali: runtime state, version and publication counter.
 * The per-user key/value methods c/d remain in the original reference sources.
 */
class u6a(@JvmField val a: Function1<String, Any?>) {
    @JvmField val b = Any()
    @JvmField var c: String? = null
    @JvmField var d: Map<String, JsonElement> = emptyMap()
    @JvmField var e: Map<String, JsonElement> = emptyMap()
    @JvmField var f = false
    @JvmField var g = false
    @JvmField var h: Int? = null
    @JvmField var i: String? = null
    @JvmField val j = MutableStateFlow<Any?>(0L)
    @JvmField val k = j.asStateFlow()

    fun a() {
        do {
            val value = j.value
            val changed = j.compareAndSet(value, (value as Number).toLong() + 1L)
        } while (!changed)
    }

    fun b(version: Int?, digest: String?) {
        val changed = synchronized(b) {
            if (h == version && i == digest) false else {
                h = version
                i = digest
                true
            }
        }
        if (changed) a()
    }

    fun e(name: String): JsonElement = synchronized(b) {
        when (name) {
            "sync_pending" -> JsonPrimitive(g)
            "program_digest" -> i?.let(::JsonPrimitive) ?: JsonNull
            "available" -> JsonPrimitive(f)
            "state" -> JsonObject(d)
            "program_version" -> h?.let(::JsonPrimitive) ?: JsonNull
            "runtime" -> JsonObject(e)
            else -> JsonNull
        }
    }

    /** Original c: read the per-user map, apply one key, and persist it. */
    fun c(str: String, str2: String, str3: String?) {
        synchronized(b) {
            val map = LinkedHashMap<String, String>()
            for ((key, value) in d(str)) map[key] = value
            if (str3 == null) map.remove(str2) else map[str2] = str3

            val json = JsonObject(map.mapValues { JsonPrimitive(it.value) })
            val encoded = if (map.isEmpty()) null else Json.encodeToString(JsonObject.serializer(), json)
            val store = (a.invoke(str) as ri9).b as t8
            store.f("secure.kv", encoded)
        }
    }

    /** Original d: decode the per-user string map; malformed data is ignored. */
    fun d(str: String): Map<String, String> {
        val store = (a.invoke(str) as ri9).b as t8
        val encoded = store.d("secure.kv") ?: return emptyMap()
        return try {
            val json = Json.parseToJsonElement(encoded) as? JsonObject ?: return emptyMap()
            val result = LinkedHashMap<String, String>()
            for ((key, value) in json) {
                val primitive = value as? JsonPrimitive ?: continue
                if (!primitive.isString) continue
                result[key] = primitive.content
            }
            result
        } catch (_: Exception) {
            emptyMap()
        }
    }

    companion object {
        @JvmField val l = setOf("available", "sync_pending", "state", "runtime", "program_version", "program_digest")
    }
}
