package defpackage

/** Original src/sources/defpackage/hd5.java: tag/prefix holder. */
class hd5(str: String, str2: String?, i: Int) {
    @JvmField var a: String
    @JvmField var b: String?

    init {
        when (i) {
            2 -> {
                a = str
                b = str2
            }
            else -> {
                require(str.length <= 23) {
                    String.format("tag \"%s\" is longer than the %d character maximum", str, 23)
                }
                a = str
                b = if (str2 == null || str2.isEmpty()) null else str2
            }
        }
    }

    fun a(str: String): String {
        val prefix = b
        return if (prefix == null) str else prefix + str
    }
}
