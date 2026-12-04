package defpackage

/**
 * APK source: src/sources/defpackage/tfb.java
 * TelemetryEvent. Preserves the original UTF-8 byte size calculation
 * (including unpaired UTF-16 surrogates), 32-byte overhead, per-value sizes
 * and Kotlin NoWhenBranchMatchedException for unknown telemetry kinds.
 */
class tfb(
    @JvmField val a: String?,
    @JvmField val b: Double,
    @JvmField val c: Map<String, yfb>
) {
    /** Original tfb.a(). */
    fun a(): Int {
        val name = a!!
        var nameLength = 0
        var offset = 0
        while (offset < name.length) {
            val cp = Character.codePointAt(name, offset)
            val bytes = when {
                cp < 128 -> 1
                cp < 2048 -> 2
                cp in 55296 until 57344 -> 1
                cp < 65536 -> 3
                else -> 4
            }
            nameLength += bytes
            offset += Character.charCount(cp)
        }

        var entriesLength = 0
        for ((key, value) in c) {
            var keyLength = 0
            var index = 0
            while (index < key.length) {
                val cp = Character.codePointAt(key, index)
                val bytes = when {
                    cp < 128 -> 1
                    cp < 2048 -> 2
                    cp in 55296 until 57344 -> 1
                    cp < 65536 -> 3
                    else -> 4
                }
                keyLength += bytes
                index += Character.charCount(cp)
            }

            val valueLength = when (value) {
                is xfb -> {
                    val str = value.a
                    var textLength = 0
                    var textIndex = 0
                    while (textIndex < str.length) {
                        val cp = Character.codePointAt(str, textIndex)
                        val bytes = when {
                            cp < 128 -> 1
                            cp < 2048 -> 2
                            cp in 55296 until 57344 -> 1
                            cp < 65536 -> 3
                            else -> 4
                        }
                        textLength += bytes
                        textIndex += Character.charCount(cp)
                    }
                    textLength + 2
                }
                is vfb -> 8
                is ufb -> 5
                else -> {
                    if (value != wfb.a) throw NoWhenBranchMatchedException()
                    4
                }
            }
            entriesLength += keyLength + valueLength
        }
        return nameLength + 32 + entriesLength
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is tfb &&
            a!!.equals(other.a) &&
            java.lang.Double.compare(b, other.b) == 0 &&
            c == other.c)

    override fun hashCode(): Int =
        c.hashCode() + (a!!.hashCode() * 31 + java.lang.Double.hashCode(b)) * 31

    override fun toString(): String =
        "TelemetryEvent(name=$a, monotonicTime=$b, fields=$c)"
}
