package defpackage

import com.dokar.quickjs.QuickJs
import com.dokar.quickjs.QuickJsException
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

// Sources: src/sources/defpackage/q7a.java, apktool/smali_classes2/q7a.smali.
// QuickJS host async action bridge: arguments, JSON decode, metrics and dispatch.
class q7a(
    @JvmField val a: QuickJs,
    @JvmField val b: x7a,
    @JvmField val c: q6a
) : com.dokar.quickjs.binding.FunctionBinding<Any?> {
    @Throws(QuickJsException::class)
    override fun invoke(args: Array<Any?>): Any? {
        val command = args[0] as String
        val callId = (args[1] as Number).toLong()
        val json: JsonElement? = try {
            kotlinx.serialization.json.Json.parseToJsonElement(args[2] as String)
        } catch (_: Exception) {
            null
        }
        val values = i6a(if (json is JsonObject) json.toMap() else emptyMap())
        val measured = x7a.j.contains(command)
        if (measured) {
            synchronized(b.f) {
                val stats = b.g
                if (stats.c == 0) stats.e = System.nanoTime()
                stats.c += 1
            }
        }
        qce.f(b.e, null, null, t7a(b, c, command, values, measured, callId, null), 3)
        val result = Unit
        return result
    }
}
