package defpackage

/** Original audio state model (src/sources/defpackage/cr0.java). */
class cr0(
    @JvmField val a: Boolean,
    entries: Map<*, *>?,
    progress: Map<*, *>?,
    failed: Set<*>?
) {
    @JvmField val b: Map<*, *> = entries!!
    @JvmField val c: Map<*, *> = progress!!
    @JvmField val d: Set<*> = failed!!

    override fun equals(other: Any?): Boolean =
        this === other || (other is cr0 &&
            a == other.a && b == other.b && c == other.c && d == other.d)

    override fun hashCode(): Int =
        (((java.lang.Boolean.hashCode(a) * 31 + b.hashCode()) * 31 + c.hashCode()) * 31) +
            d.hashCode()

    override fun toString(): String =
        "State(ready=$a, entries=$b, progress=$c, failed=$d)"

    companion object {
        /** Original default-argument bitmask: 1 ready, 2 entries, 4 progress, 8 failed. */
        @JvmStatic
        fun a(original: cr0, entries: Map<*, *>?, progress: Map<*, *>?,
              failed: LinkedHashSet<*>?, mask: Int): cr0 {
            val ready = if (mask and 1 != 0) original.a else true
            val chosenEntries = if (mask and 2 != 0) original.b else entries
            val chosenProgress = if (mask and 4 != 0) original.c else progress
            val chosenFailed: Set<*>? = if (mask and 8 != 0) original.d else failed
            return cr0(ready, chosenEntries, chosenProgress, chosenFailed)
        }
    }
}
