package defpackage

// Source: src/sources/defpackage/h27.java
data class h27(
    @JvmField val a: String,
    @JvmField val b: String,
    @JvmField val c: Double,
    @JvmField val d: Double,
    @JvmField val e: Double,
    @JvmField val f: Boolean,
    @JvmField val g: String
) {
    fun a(): t96 = t96(linkedMapOf(
        "observation_id" to u96(a),
        "kind" to u96(b),
        "latitude" to s96(c),
        "longitude" to s96(d),
        "accuracy_m" to s96(e),
        "precise" to p96(f),
        "observed_at" to u96(g)
    ))

    override fun hashCode(): Int {
        var result = a.hashCode()
        result = 31 * result + b.hashCode()
        result = 31 * result + c.hashCode()
        result = 31 * result + d.hashCode()
        result = 31 * result + e.hashCode()
        result = 31 * result + java.lang.Boolean.hashCode(f)
        return 31 * result + g.hashCode()
    }

    override fun toString(): String =
        "LocationObservation(observationId=$a, kind=$b, latitude=$c, longitude=$d, accuracyM=$e, precise=$f, observedAt=$g)"
}
