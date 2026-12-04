package defpackage

import java.io.Serializable
import java.util.regex.Pattern

/** Original v89.java: regex constructor flags, matches, replaceAll and split. */
class v89 : Serializable {
    @JvmField val a: Pattern

    constructor(pattern: String) {
        a = Pattern.compile(pattern)
    }

    constructor(pattern: String, ignored: Int) {
        a = Pattern.compile(pattern, Pattern.CASE_INSENSITIVE or Pattern.UNICODE_CASE)
    }

    fun e(value: CharSequence): Boolean = a.matcher(value).matches()
    fun f(value: CharSequence, replacement: String): String = a.matcher(value).replaceAll(replacement)
    fun h(value: CharSequence): List<String> = a.split(value, -1).toList()
    override fun toString(): String = a.toString()
}
