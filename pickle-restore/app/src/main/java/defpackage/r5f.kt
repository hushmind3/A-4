package defpackage
import kotlinx.serialization.json.*

// Original app-owned JSON methods c-h; SDK branches excluded.
object r5f {
    @JvmStatic fun c(value: JsonElement): JsonArray? = value as? JsonArray
    @JvmStatic fun d(value: JsonElement): Boolean? = (value as? JsonPrimitive)?.takeUnless { it.isString }
        ?.content?.let { when { it.equals("true",true) -> true; it.equals("false",true) -> false; else -> null } }
    @JvmStatic fun e(value: JsonElement): Double? = (value as? JsonPrimitive)?.takeUnless { it.isString || it === JsonNull }
        ?.content?.toDoubleOrNull()
    @JvmStatic fun f(value: JsonElement): JsonObject? = value as? JsonObject
    @JvmStatic fun g(value: JsonElement): String? = (value as? JsonPrimitive)?.takeIf { it.isString }?.content
    @JvmStatic fun h(left: JsonElement,right: JsonElement): Boolean = when {
        left is JsonObject && right is JsonObject -> left.size==right.size && left.all { (key,v) -> right[key]?.let { h(v,it) } == true }
        left is JsonArray && right is JsonArray -> left.size==right.size && left.indices.all { h(left[it],right[it]) }
        left is JsonPrimitive && right is JsonPrimitive -> pr4.f(left,right)
        else -> false
    }
}
