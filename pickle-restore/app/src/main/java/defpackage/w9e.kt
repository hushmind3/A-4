package defpackage

/**
 * Original w9e.java shared interpreter action outcome parent.
 * The R8-merged object's JSON wire-value accessors are retained here; its
 * separate Compose presentation and session decode branches remain to restore.
 */
abstract class w9e {
    companion object {
        @JvmStatic fun d(key: String, fields: Map<String, v96>): Boolean =
            fields[key]?.f() ?: false

        @JvmStatic fun e(key: String, fields: Map<String, v96>): Double =
            fields[key]?.c() ?: 0.0

        @JvmStatic fun f(key: String, fields: Map<String, v96>): String? =
            fields[key]?.e()

        @JvmStatic fun h(key: String, fields: Map<String, v96>): List<String> =
            fields[key]?.b()?.mapNotNull { it.e() } ?: emptyList()

        @JvmStatic fun i(key: String, fields: Map<String, v96>): String =
            fields[key]?.e() ?: ""
    }
}
