package com.dominion.mobile.data

import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParser

enum class UiLocalType {
    STRING, BOOL, NUMBER, OBJECT;
    fun accepts(value: JsonElement) = when (this) {
        STRING -> value.isJsonPrimitive && value.asJsonPrimitive.isString && value.asString.length <= 6000
        BOOL -> value.isJsonPrimitive && value.asJsonPrimitive.isBoolean
        NUMBER -> value.isJsonPrimitive && value.asJsonPrimitive.isNumber &&
            value.asBigDecimal.abs() <= java.math.BigDecimal("1000000000000")
        OBJECT -> value.isJsonObject && value.toString().length <= 16000
    }
}
data class UiLocal(val type: UiLocalType, val initial: UiParameter)
data class UiAction(
    val opcode: String, val condition: UiExpression?, val busy: String?, val error: String?, val result: String?,
    val arguments: UiParameter.Fields, val success: List<UiAction>, val failure: List<UiAction>,
    val steps: List<UiAction>, val abort: List<UiAction>, val cue: List<UiAction>
)
data class UiNode(val id: String, val atom: String, val props: JsonObject, val style: JsonObject,
    val condition: UiExpression?, val expressions: Map<String, UiExpression>, val templates: Map<String, UiTemplate>,
    val children: List<UiNode>, val events: Map<String, List<UiAction>>)
data class NativeUiScreen(val route: String, val revision: String, val title: UiTemplate,
    val locals: Map<String, UiLocal>, val runtimeNames: Set<String>, val body: UiNode,
    val fingerprint: String = revision)

fun interface UiScreenCompiler {
    fun compile(json: String, actions: Set<String>, systemKinds: Set<String>): NativeUiScreen
}

/** Closed first capability set. New atoms/commands require a real renderer or
 * host adapter before the server may use them; no fake placeholder execution. */
object NativeUiCompiler : UiScreenCompiler {
    val atoms = setOf("screen", "stack", "scroll", "text", "button", "slider", "text_input", "toggle", "spacer", "progress_spinner")
    private val core = setOf("set_local", "sequence", "delay", "detach")
    private val propertyNames = mapOf(
        "screen" to emptySet(), "stack" to setOf("axis", "spacing", "align"), "scroll" to setOf("axis"),
        "text" to setOf("content", "line_limit"), "button" to setOf("disabled", "accessibility_label"),
        "slider" to setOf("value", "value_local", "min", "max", "stops", "disabled"),
        "text_input" to setOf("value_local", "placeholder", "disabled", "axis", "line_limit"),
        "toggle" to setOf("value_local", "label"), "spacer" to setOf("min_length", "weight"), "progress_spinner" to emptySet())
    private val baseActions = setOf("action", "when", "busy_local", "error_local", "result_local", "on_success", "on_failure")
    private fun objectOf(value: JsonElement?): JsonObject = requireNotNull(value).also { require(it.isJsonObject) }.asJsonObject
    private fun string(value: JsonElement?, max: Int = 160): String {
        require(value != null && value.isJsonPrimitive && value.asJsonPrimitive.isString)
        return value.asString.also { require(it.isNotBlank() && it.length <= max) }
    }
    private fun keys(row: JsonObject, allowed: Set<String>) { require(row.keySet().all { it in allowed }) { "Unsupported UI field" } }

    override fun compile(json: String, actions: Set<String>, systemKinds: Set<String>): NativeUiScreen {
        require(json.length in 1..96000)
        val root = objectOf(JsonParser.parseString(json))
        keys(root, setOf("schema", "route", "revision", "title", "runtime", "locals", "body"))
        require(string(root["schema"]) == "a4-screen/v1")
        val route = string(root["route"]).also { require(it.matches(Regex("[a-z][a-z0-9_/-]{0,119}"))) }
        val revision = string(root["revision"], 80)
        val runtime = requireNotNull(root["runtime"]).also { require(it.isJsonArray && it.asJsonArray.size() <= 32) }
            .asJsonArray.map { string(it, 64) }.toSet()
        val definitions = objectOf(root["locals"])
        require(definitions.size() <= 64)
        val locals = definitions.keySet().toSet()
        require((runtime + locals).all { it.matches(Regex("[A-Za-z_][A-Za-z0-9_]{0,63}")) })
        val declarations = definitions.entrySet().associate { (name, value) ->
            val row = objectOf(value); keys(row, setOf("type", "initial"))
            name to UiLocal(UiLocalType.valueOf(string(row["type"]).uppercase()),
                UiParameter.compile(requireNotNull(row["initial"]), emptySet(), runtime))
        }
        fun local(value: JsonElement?, type: UiLocalType? = null): String? = value?.let {
            string(it, 64).also { name -> require(name in declarations && (type == null || declarations.getValue(name).type == type)) }
        }
        fun condition(value: JsonElement?): UiExpression? = value?.let { UiExpression.compile(string(it, 512), locals, runtime) }
        var actionCount = 0
        fun actionList(value: JsonElement?, depth: Int, cleanup: Boolean = false): List<UiAction> {
            if (value == null) return emptyList()
            require(depth <= 12 && value.isJsonArray && value.asJsonArray.size() <= 64)
            return value.asJsonArray.map { entry ->
                require(++actionCount <= 512)
                val row = objectOf(entry)
                val opcode = string(row["action"], 64)
                require(opcode in core || opcode in actions) { "UI action adapter unavailable" }
                if (cleanup) require(opcode in setOf("set_local", "sequence")) { "Abort cleanup must be local" }
                val fields = when (opcode) {
                    "set_local" -> setOf("name", "value")
                    "sequence" -> setOf("steps", "on_abort")
                    "detach" -> setOf("steps")
                    "delay" -> setOf("ms")
                    "system_action" -> setOf("kind", "params", "on_cue")
                    else -> setOf("params")
                }
                keys(row, baseActions + fields)
                if (opcode == "set_local") { requireNotNull(local(row["name"])); require(row.has("value")) }
                if (opcode == "system_action") require(string(row["kind"], 80) in systemKinds) { "UI system adapter unavailable" }
                if (opcode in setOf("sequence", "detach")) require(row["steps"]?.isJsonArray == true)
                val argumentFields = row.entrySet().filter { it.key in fields - setOf("steps", "on_abort", "on_cue") }
                    .associate { it.key to UiParameter.compile(it.value, locals, runtime) }
                UiAction(opcode, condition(row["when"]), local(row["busy_local"], UiLocalType.BOOL),
                    local(row["error_local"], UiLocalType.STRING), local(row["result_local"], UiLocalType.OBJECT),
                    UiParameter.Fields(argumentFields), actionList(row["on_success"], depth + 1, cleanup),
                    actionList(row["on_failure"], depth + 1, cleanup), actionList(row["steps"], depth + 1, cleanup),
                    actionList(row["on_abort"], depth + 1, true), actionList(row["on_cue"], depth + 1, cleanup))
            }
        }
        var nodeCount = 0
        val ids = mutableSetOf<String>()
        fun node(value: JsonElement, depth: Int): UiNode {
            require(depth <= 16 && ++nodeCount <= 256)
            val row = objectOf(value); keys(row, setOf("id", "atom", "props", "style", "when", "children", "events"))
            val id = string(row["id"], 64).also { require(it.matches(Regex("[A-Za-z0-9_-]{1,64}")) && ids.add(it)) }
            val atom = string(row["atom"], 40).also { require(it in atoms) { "UI renderer unavailable" } }
            val props = row["props"]?.let(::objectOf) ?: JsonObject()
            keys(props, propertyNames.getValue(atom))
            val style = row["style"]?.let(::objectOf) ?: JsonObject()
            keys(style, setOf("padding", "gap", "radius", "fill", "tone", "font", "full_width", "min_height", "weight"))
            for (key in listOf("padding", "gap", "radius", "min_height")) style[key]?.let { require(it.isJsonPrimitive && it.asJsonPrimitive.isNumber && it.asDouble in 0.0..128.0) }
            style["fill"]?.let { require(string(it) in setOf("screen", "raised", "control")) }
            style["font"]?.let { require(string(it) in setOf("body", "label", "title", "headline")) }
            style["full_width"]?.let { require(it.isJsonPrimitive && it.asJsonPrimitive.isBoolean) }
            style["weight"]?.let { require(it.isJsonPrimitive && it.asJsonPrimitive.isNumber && it.asFloat in 0.01f..10f) }
            val expressions = mutableMapOf<String, UiExpression>()
            style["tone"]?.let {
                val tone = string(it,512)
                if (tone !in setOf("primary", "secondary", "tertiary", "accent", "danger"))
                    expressions["style.tone"] = UiExpression.compile(tone,locals,runtime)
            }
            for (key in listOf("disabled", "value")) props[key]?.let {
                expressions[key] = if (it.isJsonPrimitive && it.asJsonPrimitive.isString)
                    UiExpression.compile(string(it, 512), locals, runtime) else UiExpression.Constant(it.deepCopy())
            }
            val templates = listOf("content", "placeholder", "label", "accessibility_label").mapNotNull { key ->
                props[key]?.let { key to UiTemplate.compile(it, locals, runtime) }
            }.toMap()
            if (atom == "slider") {
                requireNotNull(local(props["value_local"], UiLocalType.NUMBER)); require("value" in expressions)
                val min = props["min"]?.asFloat ?: 0f; val max = props["max"]?.asFloat ?: 1f
                require(min.isFinite() && max.isFinite() && min < max && max - min <= 100000f)
                props["stops"]?.let { stops ->
                    require(stops.isJsonArray && stops.asJsonArray.size() in 2..64)
                    val values = stops.asJsonArray.map { require(it.isJsonPrimitive && it.asJsonPrimitive.isNumber); it.asFloat }
                    require(values.all { it.isFinite() && it in min..max } && values.zipWithNext().all { (a,b) -> a < b })
                }
            }
            if (atom == "text_input") requireNotNull(local(props["value_local"], UiLocalType.STRING))
            if (atom == "toggle") requireNotNull(local(props["value_local"], UiLocalType.BOOL))
            if (atom == "stack") require(string(props["axis"]) in setOf("v", "h", "z"))
            if (atom == "scroll") props["axis"]?.let { require(string(it) in setOf("v", "h")) }
            val children = row["children"]?.let {
                require(it.isJsonArray); it.asJsonArray.map { child -> node(child, depth + 1) }
            }.orEmpty()
            if (atom !in setOf("screen", "stack", "scroll", "button")) require(children.isEmpty())
            if (atom == "button") require(children.isNotEmpty() && children.all { it.atom == "text" && it.events.isEmpty() })
            val events = row["events"]?.let { events ->
                val eventRows = objectOf(events)
                val allowed = when (atom) { "slider", "text_input", "toggle" -> setOf("change", "commit"); "button", "text", "stack" -> setOf("tap"); else -> emptySet() }
                keys(eventRows, allowed)
                eventRows.entrySet().associate { it.key to actionList(it.value, 0) }
            }.orEmpty()
            return UiNode(id, atom, props.deepCopy(), style.deepCopy(), condition(row["when"]), expressions, templates, children, events)
        }
        return NativeUiScreen(route, revision, UiTemplate.compile(requireNotNull(root["title"]), locals, runtime),
            declarations, runtime, node(requireNotNull(root["body"]), 0),
            java.security.MessageDigest.getInstance("SHA-256").digest(root.toString().toByteArray(Charsets.UTF_8))
                .joinToString(""){"%02x".format(it.toInt() and 255)})
    }
}
