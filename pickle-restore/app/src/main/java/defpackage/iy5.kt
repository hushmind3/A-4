package defpackage

/**
 * InterpreterMountContext.
 * Direct transcription of src/sources/defpackage/iy5.java,
 * cross-checked with apktool/smali_classes2/iy5.smali.
 */
class iy5(
    @JvmField val a: i9,
    @JvmField val b: Function3<Any?, Any?, Any?, Any?>?,
    @JvmField val c: Any?,
    @JvmField val d: Function1<Any?, Any?>?,
    @JvmField val e: hw9?,
    @JvmField val f: Map<*, *>
) {
    // Original R8 five-argument + mask constructor; localSeeds is always empty.
    constructor(
        capabilities: i9,
        loadScreenData: Function3<Any?, Any?, Any?, Any?>?,
        hostWiring: Any?,
        sessionHeadPending: Function1<Any?, Any?>?,
        presentation: hw9?,
        mask: Int
    ) : this(
        capabilities,
        loadScreenData,
        hostWiring,
        if (mask and 8 != 0) null else sessionHeadPending,
        if (mask and 16 != 0) null else presentation,
        emptyMap<Any?, Any?>()
    )

    fun b(hostWiring: gy5): iy5 = a(this, null, hostWiring, null, 59)

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is iy5) return false
        return a == other.a &&
            b == other.b &&
            c == other.c &&
            d == other.d &&
            e === other.e &&
            f == other.f
    }

    override fun hashCode(): Int {
        var result = a.hashCode() * 31 + (b?.hashCode() ?: 0)
        result = result * 31 + (c?.hashCode() ?: 0)
        result = result * 31 + (d?.hashCode() ?: 0)
        result = result * 31 + (e?.hashCode() ?: 0)
        return result * 31 + f.hashCode()
    }

    override fun toString(): String =
        "InterpreterMountContext(capabilities=$a, loadScreenData=$b, hostWiring=$c, " +
            "sessionHeadPending=$d, presentation=$e, localSeeds=$f)"

    companion object {
        @JvmStatic
        fun a(
            source: iy5,
            capabilities: i9?,
            hostWiring: Any?,
            presentation: hw9?,
            mask: Int
        ): iy5 {
            val resolvedCapabilities = if (mask and 1 != 0) source.a else capabilities!!
            val resolvedHostWiring = if (mask and 4 != 0) source.c else hostWiring
            val resolvedPresentation = if (mask and 16 != 0) source.e else presentation
            return iy5(
                resolvedCapabilities,
                source.b,
                resolvedHostWiring,
                source.d,
                resolvedPresentation,
                source.f
            )
        }
    }
}
