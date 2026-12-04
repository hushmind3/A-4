package defpackage

/**
 * Original ome.java f/g + cb7.java d isolated from unrelated SDK functionality.
 * Converts wire metadata into actual pa2 ChatPhoto instances.
 */
object ChatPhotoMetadata {
    /** ome.g: keep image geometry only when both dimensions are positive. */
    @JvmStatic fun image(path: String, metadata: j12?): pa2 {
        val valid = metadata?.takeIf { it.a > 0 && it.b > 0 }
        return pa2(
            path, valid?.a, valid?.b, metadata?.c,
            metadata?.d == true, null, null, null, null, 480
        )
    }

    /** ome.f: file metadata with optional video duration and original mask. */
    @JvmStatic fun file(path: String, metadata: vz1?, video: io2?): pa2 {
        val valid = video?.takeIf { it.b > 0 && it.c > 0 }
        return pa2(
            path, valid?.b, valid?.c, video?.d, false,
            metadata?.a?.takeIf { it.isNotEmpty() },
            metadata?.b?.takeIf { it > 0L },
            metadata?.c?.takeIf { it > 0 },
            video?.a, 16
        )
    }

    /** Original cb7.d: Kotlin map-capacity computation before LinkedHashMap. */
    @JvmStatic fun mapCapacity(size: Int): Int = when {
        size < 0 -> size
        size < 3 -> size + 1
        size < 1073741824 -> ((size / 0.75f) + 1.0f).toInt()
        else -> Int.MAX_VALUE
    }
}
