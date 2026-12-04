package defpackage

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/** Original mv9.java: append paginated screen data and fill the visible item count. */
class mv9 {
    fun c(initial: JsonElement?, visible: b75?, route: String?, params: Map<*, *>?,
          fetch: Function3<Any?, Any?, Any?, Any?>?, completion: lc3<*>?): Any? {
        val state = if (completion is lv9 && (completion.Z and Int.MIN_VALUE) != 0) {
            completion.apply { Z -= Int.MIN_VALUE }
        } else lv9(this, completion)
        var current: JsonElement
        var count: Int
        val provider: b75?
        val name: String?
        val arguments: Map<*, *>?
        val action: Function3<Any?, Any?, Any?, Any?>?
        when (state.Z) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(state.X)
                current = initial!!
                count = a(current)
                provider = visible; name = route; arguments = params; action = fetch
            }
            1 -> {
                count = state.g
                current = state.f!!
                provider = state.a; name = state.b; arguments = state.c; action = state.d
                CoroutineResultAbi.throwOnFailure(state.X)
                state.e!!.javaClass
                current = b(current, state.X as JsonElement)
                val nextCount = a(current)
                if (nextCount <= count) return current
                count = nextCount
            }
            else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
        }
        while (true) {
            val shown = provider!!.invoke() as JsonElement? ?: return current
            if (count >= a(shown)) return current
            val cursor = ((current as? JsonObject)?.get("cursor") as? JsonPrimitive)
                ?.let { if (it.isString) it.content else null } ?: return current
            val request = LinkedHashMap<Any?, Any?>(arguments!!)
            request["cursor"] = JsonPrimitive(cursor)
            state.a = provider; state.b = name; state.c = arguments; state.d = action
            state.e = this; state.f = current; state.g = count; state.Z = 1
            val response = action!!.invoke(name, request, state)
            if (response === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return response
            current = b(current, response as JsonElement)
            val nextCount = a(current)
            if (nextCount <= count) return current
            count = nextCount
        }
    }

    companion object {
        @JvmStatic fun a(value: JsonElement): Int {
            val data = value as? JsonObject ?: return 0
            (data["items"] as? JsonArray)?.let { return it.size }
            val sections = data["sections"] as? JsonArray ?: return 0
            var count = 0
            for (section in sections) count += ((section as? JsonObject)?.get("items") as? JsonArray)?.size ?: 0
            return count
        }

        @JvmStatic fun b(previous: JsonElement, next: JsonElement): JsonElement {
            val old = previous as? JsonObject ?: return next
            val incoming = next as? JsonObject ?: return next
            val merged = LinkedHashMap(old)
            for ((key, value) in incoming) {
                val existing = merged[key]
                merged[key] = when {
                    key == "items" && existing is JsonArray && value is JsonArray -> JsonArray(existing + value)
                    key == "sections" && existing is JsonArray && value is JsonArray -> {
                        val last = existing.lastOrNull() as? JsonObject
                        val first = value.firstOrNull() as? JsonObject
                        val identity = if (last?.get("key") != null && first?.get("key") != null) "key" else "date_label"
                        val label = last?.get(identity)
                        val oldItems = last?.get("items") as? JsonArray
                        val newItems = first?.get("items") as? JsonArray
                        if (label != null && label == first?.get(identity) && oldItems != null && newItems != null) {
                            val section = LinkedHashMap(last)
                            section["items"] = JsonArray(oldItems + newItems)
                            JsonArray(existing.dropLast(1) + JsonObject(section) + value.drop(1))
                        } else JsonArray(existing + value)
                    }
                    else -> value
                }
            }
            if (incoming["cursor"] == null) merged.remove("cursor")
            return JsonObject(merged)
        }
    }
}

/** Original lv9.java: fields and resumption for the cursor-fill loop. */
class lv9(@JvmField val Y: mv9, completion: lc3<*>?) : mc3(completion) {
    @JvmField var X: Any? = null
    @JvmField var Z = 0
    @JvmField var a: b75? = null
    @JvmField var b: String? = null
    @JvmField var c: Map<*, *>? = null
    @JvmField var d: Function3<Any?, Any?, Any?, Any?>? = null
    @JvmField var e: mv9? = null
    @JvmField var f: JsonElement? = null
    @JvmField var g = 0
    override fun invokeSuspend(value: Any?): Any? {
        X = value
        Z = Z or Int.MIN_VALUE
        return Y.c(null, null, null, null, null, this)
    }
}
