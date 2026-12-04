package defpackage

import com.pickle.client.interpreter.compile.UiDefinitionCompileError
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

/**
 * PARTIAL original ez7 UI definition compiler restoration.
 *
 * Verified against src/sources/defpackage/ez7.java and
 * apktool/smali_classes2/ez7.smali.
 *
 * Fully transcribed methods here: a,s,u,A,b,h,q,r,v,x; original constructor
 * and all 8 instance fields. Remaining compiler methods B,c,d,e,f,g,i,
 * j,k,l,m,n,o,p,t,w,y,z are NOT YET PORTED. Do not claim full class parity.
 */
class ez7(
    @JvmField val a: ywb,
    @JvmField val b: gi0?,
    @JvmField val c: k21?,
    @JvmField val d: JsonObject?,
    @JvmField val e: LinkedHashMap<*, *>?,
    @JvmField val f: Set<*>?
) {
    companion object {
        @JvmField val i: Set<String> =
            linkedSetOf("action", "when", "busy_local", "on_success", "on_failure")

        @JvmStatic fun a(name: String, expectedType: String?, context: dz7, location: String) {
            val locals = context.g ?: return
            val actualType = locals[name] as String?
            if (actualType == null) s(location + ": undeclared local " + name)
            if (expectedType != null && actualType != expectedType)
                s(location + ": local " + name + " must be " + expectedType)
        }

        @JvmStatic fun s(message: String): Nothing = throw UiDefinitionCompileError(message)

        @JvmStatic fun u(expression: qw2, allowed: Set<*>): Boolean {
            val paths = LinkedHashSet<List<wf8>>()
            expression.b(paths)
            if (paths.isEmpty()) return false
            for (path in paths) {
                val first = path.firstOrNull()
                val key = (first as? sf8)?.a
                if (key != null && (key == "data" || allowed.contains(key))) return true
            }
            return false
        }
    }

    @JvmField val g: e96 = e96('\u0000', 7)
    @JvmField var h: Set<*> = emptySet<Any?>()

    fun A(expression: qw2) {
        val operators = LinkedHashSet<String>()
        expression.a(operators)
        val unknown = pia.e(operators, q("expression_operator"))
        if (unknown.isNotEmpty()) s("unknown expression operators " + unknown.sorted())
    }

    fun b(motion: en7) {
        val kind = motion.a ?: return
        val name = kind.a
        val declaration = a.j[name] as qwb?
        if (declaration == null || declaration.c) return
        s("motion kind '" + name + "' is not node declarable")
    }

    @Suppress("UNCHECKED_CAST")
    fun q(kind: String): Set<*> = (a.i[kind] as Set<*>?) ?: emptySet<Any?>()

    fun r(value: JsonElement, kind: String, description: String): fy2 {
        val text = r5f.g(value)
        if (text != null && q(kind).contains(text)) return fy2(text)
        s(description)
    }

    /** Original ez7.h: validate gradient shape, axis, stops and order. */
    fun h(location: String, value: JsonElement): tw2 {
        val gradient = r5f.f(value)
            ?: s(location + ": gradient must be an object")
        val unknown = pia.e(gradient.keys, linkedSetOf("axis", "stops"))
        if (unknown.isNotEmpty())
            s(location + ": unknown gradient keys " + unknown.sorted())

        val axis = gradient["axis"]?.let { r5f.g(it) }
        if (axis == null ||
            !linkedSetOf("vertical", "horizontal", "diagonal").contains(axis)
        ) s(location + ": gradient axis must be vertical, horizontal or diagonal")

        val stops = gradient["stops"]?.let { r5f.c(it) }
        if (stops != null && stops.size >= 2) {
            val result = ArrayList<sw2>()
            var previous: Double? = null
            for (item in stops) {
                val stop = r5f.f(item)
                    ?: s(location + ": gradient stop must be an object")
                val unknownKeys = pia.e(stop.keys, linkedSetOf("color", "location"))
                if (unknownKeys.isNotEmpty())
                    s(location + ": unknown gradient stop keys " + unknownKeys.sorted())
                val color = stop["color"]
                val at = stop["location"]?.let { r5f.e(it) }
                if (color == null || at == null || at < 0.0 || at > 1.0)
                    s(location + ": gradient stop requires color and location 0..1")
                if (previous != null && at < previous)
                    s(location + ": gradient stop locations must be non-decreasing")
                result.add(sw2(v(location, color), at))
                previous = at
            }
            return tw2(axis, result)
        }
        s(location + ": gradient stops must be a list of at least 2 entries")
    }

    fun v(location: String, value: JsonElement): hob {
        val text = r5f.g(value)
            ?: s(location + ": must be a color string, got " + value)
        if (text.startsWith("@")) {
            val token = (b!!.a as LinkedHashMap<*, *>)[text.substring(1)] as hob?
            if (token != null) return token
            s(location + ": unknown color token " + text)
        }
        val literal = cb7.f(text)
        if (literal != null) return literal
        s(location + ": invalid color literal " + text)
    }

    fun x(reference: String, kind: String): Double {
        val name = reference.substring(1)
        val resources = b!!
        if (kind == "font_size") {
            val style = (resources.b as LinkedHashMap<*, *>)[name] as kob?
            if (style != null) return style.a
            s(kind + ": unknown typography style @" + name)
        }
        if (kind == "tracking") {
            val tracking = (resources.c as Map<*, *>)[name] as Double?
            if (tracking != null) return tracking
            s(kind + ": unknown typography tracking @" + name)
        }
        val primary = (resources.d as Map<*, *>)[name] as Double?
        if (primary != null) return primary
        val fallback = (resources.f as Map<*, *>)[name] as Double?
        if (fallback != null) return fallback
        val secondary = (resources.e as Map<*, *>)[name] as Double?
        if (secondary != null) return secondary
        s(kind + ": unknown numeric token @" + name)
    }
}
