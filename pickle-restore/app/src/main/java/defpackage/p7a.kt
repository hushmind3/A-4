package defpackage

import com.dokar.quickjs.QuickJs
import com.dokar.quickjs.QuickJsException
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

// Sources: src/sources/defpackage/p7a.java; apktool/smali_classes2/p7a.smali
// Two original host-bridge constructor variants, not an SDK reimplementation.
class p7a : com.dokar.quickjs.binding.FunctionBinding<Any?> {
    @JvmField val a: Int
    @JvmField val b: QuickJs
    @JvmField val c: Any

    constructor(quickJs: QuickJs, host: x7a) {
        a = 1
        b = quickJs
        c = host
    }

    constructor(quickJs: QuickJs, @Suppress("UNUSED_PARAMETER") host: x7a, callback: q6a) {
        a = 0
        b = quickJs
        c = callback
    }

    @Throws(QuickJsException::class)
    override fun invoke(args: Array<Any?>): Any? {
        if (a == 0) {
            val callback = (c as q6a).a
            val command = args[0] as String
            val parsed = try { kotlinx.serialization.json.Json.parseToJsonElement(args[1] as String) } catch (_: Exception) { null }
            val data = i6a(if (parsed is JsonObject) parsed.toMap() else emptyMap())
            val result = x7a.h(unboxCoroutineResult(callback.invoke(command, data) as Result<*>))
            return result
        }

        val id = (args[0] as Number).toInt()
        val success = args[1] as Boolean
        val parsed = try { kotlinx.serialization.json.Json.parseToJsonElement(args[2] as String) } catch (_: Exception) { null }
        val payload = parsed as? JsonObject
        val host = c as x7a
        if (success) {
            host.b(id, l7a(if (payload == null) emptyMap() else payload.toMap()))
        } else {
            val code = (payload?.get("code") as? JsonPrimitive)
                ?.takeIf { it.isString }?.content ?: "program_error"
            val message = (payload?.get("message") as? JsonPrimitive)
                ?.takeIf { it.isString }?.content ?: ""
            host.b(id, k7a(code, message))
        }
        val result = Unit
        return result
    }
}
