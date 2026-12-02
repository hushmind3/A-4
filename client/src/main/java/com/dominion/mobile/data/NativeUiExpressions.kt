package com.dominion.mobile.data

import com.google.gson.JsonElement
import com.google.gson.JsonNull
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive

/** Bounded UI expressions, never JavaScript, reflection, URLs or tool execution.
 * A-4's transport adapter implements the recovered local/runtime expression
 * boundary. Unsupported syntax is rejected before mounting the screen. */
sealed interface UiExpression {
    fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>): JsonElement

    data class Constant(val value: JsonElement) : UiExpression {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>) = value.deepCopy()
    }
    data class Reference(val scope: String, val name: String) : UiExpression {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>) =
            requireNotNull((if (scope == "local") local else runtime)[name]).deepCopy()
    }
    data class Not(val operand: UiExpression) : UiExpression {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>) =
            JsonPrimitive(!boolean(operand.evaluate(local, runtime)))
    }
    data class Conditional(val condition: UiExpression, val yes: UiExpression, val no: UiExpression) : UiExpression {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>) =
            (if (boolean(condition.evaluate(local, runtime))) yes else no).evaluate(local, runtime)
    }
    data class Binary(val operator: String, val left: UiExpression, val right: UiExpression) : UiExpression {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>): JsonElement {
            val a = left.evaluate(local, runtime)
            if (operator == "&&" && !boolean(a)) return JsonPrimitive(false)
            if (operator == "||" && boolean(a)) return JsonPrimitive(true)
            val b = right.evaluate(local, runtime)
            return JsonPrimitive(when (operator) {
                "&&", "||" -> boolean(b)
                "==" -> a == b
                "!=" -> a != b
                else -> {
                    require(a.isJsonPrimitive && a.asJsonPrimitive.isNumber && b.isJsonPrimitive && b.asJsonPrimitive.isNumber)
                    val comparison = a.asBigDecimal.compareTo(b.asBigDecimal)
                    when (operator) { "<" -> comparison < 0; "<=" -> comparison <= 0; ">" -> comparison > 0; ">=" -> comparison >= 0; else -> error("Invalid UI operator") }
                }
            })
        }
    }

    companion object {
        fun boolean(value: JsonElement): Boolean {
            require(value.isJsonPrimitive && value.asJsonPrimitive.isBoolean)
            return value.asBoolean
        }
        fun compile(source: String, locals: Set<String>, runtime: Set<String>): UiExpression =
            Parser(source, locals, runtime).parse()
    }

    private class Parser(source: String, private val locals: Set<String>, private val runtime: Set<String>) {
        private val tokens: List<String>
        private var position = 0
        private var nesting = 0
        init {
            require(source.length in 1..512)
            val token = Regex("\\s+|&&|\\|\\||==|!=|<=|>=|[!?():<>]|-?[0-9]+(?:\\.[0-9]+)?|'(?:[^'\\\\]|\\\\['\\\\])*'|[A-Za-z_][A-Za-z0-9_.]*")
            var consumed = 0
            val result = mutableListOf<String>()
            token.findAll(source).forEach {
                require(it.range.first == consumed) { "Unsupported UI expression" }
                consumed = it.range.last + 1
                if (it.value.isNotBlank()) result += it.value
            }
            require(consumed == source.length && result.size in 1..128)
            tokens = result
        }
        fun parse(): UiExpression = conditional().also { require(position == tokens.size) }
        private fun conditional(): UiExpression {
            val condition = or()
            if (!take("?")) return condition
            val yes = conditional()
            require(take(":"))
            return Conditional(condition, yes, conditional())
        }
        private fun take(value: String): Boolean = if (tokens.getOrNull(position) == value) { position++; true } else false
        private fun or(): UiExpression { var result = and(); while (take("||")) result = Binary("||", result, and()); return result }
        private fun and(): UiExpression { var result = compare(); while (take("&&")) result = Binary("&&", result, compare()); return result }
        private fun compare(): UiExpression {
            val left = atom()
            val operator = tokens.getOrNull(position)
            return if (operator in listOf("==", "!=", "<", "<=", ">", ">=")) {
                position++; Binary(requireNotNull(operator), left, atom())
            } else left
        }
        private fun atom(): UiExpression {
            require(++nesting <= 16)
            try {
                if (take("!")) return Not(atom())
                if (take("(")) return conditional().also { require(take(")")) }
                val value = tokens.getOrNull(position++) ?: error("Missing UI expression")
                if (value == "true" || value == "false") return Constant(JsonPrimitive(value == "true"))
                if (value == "null") return Constant(JsonNull.INSTANCE)
                if (value.startsWith("'")) return Constant(JsonPrimitive(value.substring(1, value.lastIndex)
                    .replace("\\'", "'").replace("\\\\", "\\")))
                value.toBigDecimalOrNull()?.let { return Constant(JsonPrimitive(it)) }
                val parts = value.split('.')
                require(parts.size == 2 && parts[0] in setOf("local", "runtime"))
                require(parts[1] in if (parts[0] == "local") locals else runtime) { "Unknown UI state reference" }
                return Reference(parts[0], parts[1])
            } finally { nesting-- }
        }
    }
}

sealed interface UiParameter {
    fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>): JsonElement
    data class Value(val expression: UiExpression) : UiParameter {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>) = expression.evaluate(local, runtime)
    }
    data class Fields(val fields: Map<String, UiParameter>) : UiParameter {
        override fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>) = JsonObject().apply {
            fields.forEach { (key, value) -> add(key, value.evaluate(local, runtime)) }
        }
    }
    companion object {
        fun compile(value: JsonElement, locals: Set<String>, runtime: Set<String>, depth: Int = 0): UiParameter {
            require(depth <= 8)
            if (!value.isJsonObject) return Value(UiExpression.Constant(value.deepCopy()))
            val row = value.asJsonObject
            if (row.keySet() == setOf("expr")) {
                require(row["expr"].isJsonPrimitive && row["expr"].asJsonPrimitive.isString)
                return Value(UiExpression.compile(row["expr"].asString, locals, runtime))
            }
            require(row.size() <= 32)
            return Fields(row.entrySet().associate { it.key to compile(it.value, locals, runtime, depth + 1) })
        }
    }
}

class UiTemplate private constructor(private val pieces: List<Pair<String, UiExpression?>>,
    private val translations: Map<String, UiTemplate>? = null) {
    fun evaluate(local: Map<String, JsonElement>, runtime: Map<String, JsonElement>): String {
        translations?.let { rows ->
            val language = runtime["language"]?.asString ?: "ko"
            return (rows[language] ?: rows.getValue("ko")).evaluate(local, runtime)
        }
        return pieces.joinToString("") { (literal, expression) ->
        if (expression == null) literal else expression.evaluate(local, runtime).let {
            require(it.isJsonPrimitive || it.isJsonNull)
            if (it.isJsonNull) "" else it.asString
        }
        }.take(6000)
    }
    companion object {
        fun compile(value: JsonElement, locals: Set<String>, runtime: Set<String>): UiTemplate {
            if (value.isJsonPrimitive && value.asJsonPrimitive.isString) return compile(value.asString, locals, runtime)
            require(value.isJsonObject && value.asJsonObject.has("ko") && value.asJsonObject.keySet().all { it in setOf("ko", "en") })
            return UiTemplate(emptyList(), value.asJsonObject.entrySet().associate { (language, text) ->
                require(text.isJsonPrimitive && text.asJsonPrimitive.isString)
                language to compile(text.asString, locals, runtime)
            })
        }
        fun compile(source: String, locals: Set<String>, runtime: Set<String>): UiTemplate {
            require(source.length <= 6000)
            val result = mutableListOf<Pair<String, UiExpression?>>()
            var at = 0
            Regex("\\{\\{(.*?)\\}\\}", RegexOption.DOT_MATCHES_ALL).findAll(source).forEach { match ->
                result += source.substring(at, match.range.first) to null
                result += "" to UiExpression.compile(match.groupValues[1].trim(), locals, runtime)
                at = match.range.last + 1
            }
            result += source.substring(at) to null
            require(result.none { it.second == null && ("{{" in it.first || "}}" in it.first) })
            return UiTemplate(result)
        }
    }
}
