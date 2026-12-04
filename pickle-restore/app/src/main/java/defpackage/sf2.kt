package defpackage

import java.util.LinkedHashMap
import java.util.LinkedHashSet
import kotlin.Function1
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * Original: src/sources/defpackage/sf2.java (classes2.dex).
 *
 * R8 merged unrelated lambdas into a single `(Object, int)` switch. Only the
 * app branches with active callers are restored:
 * 7 (profile avatar URL), 8 (add a seen flag), 11 (character name),
 * 14/16 (accepted explore-section update) and 15 (avatar upload result).
 * The remaining branches target other merged library callbacks.
 */
class sf2(
    @JvmField val b: String?,
    @JvmField val a: Int,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (a) {
        7, 15 -> (obj as t43).copy(f0 = b)
        8 -> {
            val old = obj as t43
            val seen = LinkedHashSet<Any?>(old.X)
            seen.add(b)
            old.copy(X = seen)
        }
        11 -> (obj as t43).copy(l = b!!)
        14 -> k83.i(obj as JsonArray, sf2(b, 16))
        16 -> {
            val section = obj as JsonObject
            if (k83.j(section) != b) {
                section
            } else {
                val state = JsonPrimitive("accepted")
                if (section.isEmpty()) {
                    JsonObject(mapOf("state" to state))
                } else {
                    JsonObject(LinkedHashMap(section).apply { put("state", state) })
                }
            }
        }
        else -> throw IllegalStateException("sf2 case $a is not restored")
    }
}
