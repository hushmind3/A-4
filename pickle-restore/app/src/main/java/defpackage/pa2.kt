package defpackage

/**
 * Original: src/sources/defpackage/pa2.java
 * Bytecode: apktool/smali_classes2/pa2.smali
 * ChatPhoto: exact mask defaults, filename, extension, duration and value contract.
 */
class pa2(
    path: String,
    pixelWidth: Int?,
    pixelHeight: Int?,
    blurhash: String?,
    animated: Boolean,
    name: String?,
    byteSize: Long?,
    pageCount: Int?,
    durationSeconds: Double?,
    mask: Int
) {
    companion object {
        // g40.T(String[]) constructs a LinkedHashSet in declaration order.
        @JvmField val j: Set<String> =
            linkedSetOf("png", "jpg", "jpeg", "gif", "webp", "heic", "heif", "bmp", "tif", "tiff")
        @JvmField val k: Set<String> = linkedSetOf("md", "markdown")

        /**
         * Original ome.d, reconciled with apktool/smali_classes2/ome.smali.
         * Only remove -[8 or 32 hexadecimal Unicode-decimal-digit] suffixes,
         * in order 32 first, 8 second, from the basename before its extension.
         */
        private fun stripTrailingContentHash(name: String): String {
            for (digits in intArrayOf(32, 8)) {
                val suffixLength = digits + 1
                if (name.length <= suffixLength) continue
                val suffix = name.takeLast(suffixLength)
                if (suffix[0] != '-') continue
                val isHex = suffix.substring(1).all { ch ->
                    ch.isDigit() || ch in 'a'..'f' || ch in 'A'..'F'
                }
                if (isHex) return name.dropLast(suffixLength)
            }
            return name
        }
    }

    // Original APK exposes only the 10-argument mask constructor.
    @JvmField val a: String = path
    @JvmField val b: Int? = if (mask and 2 != 0) null else pixelWidth
    @JvmField val c: Int? = if (mask and 4 != 0) null else pixelHeight
    @JvmField val d: String? = if (mask and 8 != 0) null else blurhash
    @JvmField val e: Boolean = if (mask and 16 != 0) false else animated
    @JvmField val f: String? = if (mask and 32 != 0) null else name
    @JvmField val g: Long? = if (mask and 64 != 0) null else byteSize
    @JvmField val h: Int? = if (mask and 128 != 0) null else pageCount
    @JvmField val i: Double? = if (mask and 256 != 0) null else durationSeconds

    fun a(): Double? {
        val width = b ?: return null
        val height = c ?: return null
        if (height <= 0) return null
        return width.toDouble() / height.toDouble()
    }

    fun b(): String {
        val storedName = f
        if (storedName != null) return storedName
        return a.substringAfterLast('/')
    }

    fun c(): String {
        val name = b()
        val index = name.lastIndexOf('.')
        return if (index < 0) {
            stripTrailingContentHash(name)
        } else {
            stripTrailingContentHash(name.substring(0, index)) + name.substring(index)
        }
    }

    fun d(): String? {
        val seconds = i ?: return null
        val rounded = Math.round(seconds).toInt()
        val hours = rounded / 3600
        val minutes = (rounded % 3600) / 60
        val remainder = rounded % 60
        return if (hours > 0) {
            String.format("%d:%02d:%02d", hours, minutes, remainder)
        } else {
            String.format("%d:%02d", minutes, remainder)
        }
    }

    fun e(): Boolean = f() == "pdf" || k.contains(f())

    // ome.e: last dot must be neither the first nor last character.
    fun f(): String {
        val name = b()
        val position = name.lastIndexOf('.')
        return if (position <= 0 || position == name.lastIndex) "" else
            name.substring(position + 1).lowercase(java.util.Locale.ROOT)
    }

    fun g(): Boolean = i != null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is pa2) return false
        return a == other.a &&
            b == other.b &&
            c == other.c &&
            d == other.d &&
            e == other.e &&
            f == other.f &&
            g == other.g &&
            h == other.h &&
            i == other.i
    }

    override fun hashCode(): Int {
        var result = a.hashCode() * 31
        result = (result + (b?.hashCode() ?: 0)) * 31
        result = (result + (c?.hashCode() ?: 0)) * 31
        result = (result + (d?.hashCode() ?: 0)) * 31
        result = (result + java.lang.Boolean.hashCode(e)) * 31
        result = (result + (f?.hashCode() ?: 0)) * 31
        result = (result + (g?.hashCode() ?: 0)) * 31
        result = (result + (h?.hashCode() ?: 0)) * 31
        return result + (i?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "ChatPhoto(path=$a, pixelWidth=$b, pixelHeight=$c, blurhash=$d, animated=$e, name=$f, byteSize=$g, pageCount=$h, durationSeconds=$i)"
}
