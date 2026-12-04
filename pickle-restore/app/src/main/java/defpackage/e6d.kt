package defpackage

/** Original e6d.h and ome.e: append the lower-case filename extension. */
abstract class e6d {
    companion object {
        @JvmStatic fun h(id: String, name: String): String {
            val dot = name.lastIndexOf('.')
            val extension = if (dot <= 0 || dot == name.lastIndex) "" else
                name.substring(dot + 1).lowercase(java.util.Locale.ROOT)
            return if (extension.isEmpty()) id else "$id.$extension"
        }
    }
}
