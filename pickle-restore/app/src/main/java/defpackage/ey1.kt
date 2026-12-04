package defpackage

// Original ey1.java: text commit callback and conditional submission callback.
class ey1(
    @JvmField val a: Int,
    @JvmField val b: (String) -> Unit,
    @JvmField val c: String,
) : (Any) -> Unit {
    override fun invoke(value: Any) {
        if (a == 0) {
            val text = value as String
            var result = c
            if (text.isNotEmpty()) {
                val last = result.lastOrNull()
                result = if (last == null || Character.isWhitespace(last) || Character.isSpaceChar(last))
                    result + text else "$result $text"
            }
            b(result)
        } else if (value as Boolean) {
            b(c)
        }
    }
}
