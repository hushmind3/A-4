package defpackage

// App color parsing methods f/g from src/sources/defpackage/cb7.java.
// Other R8-merged members are not restored here.
abstract class cb7 {
    companion object {
        /** Original cb7.d: LinkedHashMap capacity for an expected element count. */
        @JvmStatic
        fun d(i: Int): Int {
            if (i < 0) return i
            if (i < 3) return i + 1
            if (i < 1073741824) return (i / 0.75f).toInt() + 1
            return Int.MAX_VALUE
        }

        @JvmStatic
        fun f(str: String): hob? {
            if (str == "adaptive") return fob(1.0)
            if (str.startsWith("adaptive@")) {
                val alpha = str.substring("adaptive@".length).toDoubleOrNull() ?: return null
                if (alpha < 0.0 || alpha > 1.0) return null
                return fob(alpha)
            }
            val slash = str.indexOf('/')
            if (slash < 0) return g(str)
            val light = g(str.substring(0, slash)) ?: return null
            val dark = g(str.substring(slash + 1)) ?: return null
            return gob.a(light, dark)
        }

        @JvmStatic
        fun g(str: String): gob? {
            if (!str.startsWith("#")) return null
            var hex = str.substring(1)
            val separator = hex.indexOf('@')
            val alpha: Double
            if (separator >= 0) {
                val prefix = hex.substring(0, separator)
                val parsed = hex.substring(separator + 1).toDoubleOrNull() ?: return null
                if (parsed < 0.0 || parsed > 1.0) return null
                hex = prefix
                alpha = parsed
            } else {
                alpha = 1.0
            }
            if (hex.length != 6) return null
            val color = hex.toLongOrNull(16) ?: return null
            return gob(((color shr 16) and 255) / 255.0, ((color shr 8) and 255) / 255.0,
                (color and 255) / 255.0, alpha, null)
        }
    }
}
