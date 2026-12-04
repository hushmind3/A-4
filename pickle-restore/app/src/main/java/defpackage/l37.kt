package defpackage

import kotlinx.serialization.json.JsonObject

// Original: src/sources/defpackage/l37.java — account HTTP request carrier.
// The original primitive field i starts at the Java default 0.0.
class l37(
    @JvmField val a: i20?,
    @JvmField val b: String,
    @JvmField val c: String?,
    @JvmField val d: JsonObject,
    @JvmField val e: Map<*, *>?,
    @JvmField val f: String?
) {
    @JvmField val g: Lazy<fc9> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
        AccountProofKeypair.generate()
    }
    @JvmField val h: (() -> String)? = if (a!!.b) ({ g.value.b }) else null
    @JvmField var i: Double = 0.0
}
