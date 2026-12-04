package defpackage

// Source restoration: src/sources/defpackage/x61.java and m4c.java.
// Keep the original JVM constructor order and field names until all call sites are migrated.
class x61(j: Long, str: String, str2: String, str3: String, str4: String) {
    @JvmField val a: String = str
    @JvmField val b: String = str2
    @JvmField val c: Long = j
    @JvmField val d: String = str3
    @JvmField val e: String = str4

    override fun equals(other: Any?): Boolean =
        this === other || (other is x61 && a == other.a && b == other.b &&
            c == other.c && d == other.d && e == other.e)

    override fun hashCode(): Int {
        var result = a.hashCode()
        result = 31 * result + b.hashCode()
        result = 31 * result + c.hashCode()
        result = 31 * result + d.hashCode()
        return 31 * result + e.hashCode()
    }

    override fun toString(): String =
        "CallEntrySoundPolicy(name=$a, sha256=$b, bytes=$c, calls=$d, devices=$e)"
}

class m4c(i: Int, i2: Int, i3: Int, i4: Int, j: Long) {
    @JvmField val a: Long = j
    @JvmField val b: Int = i
    @JvmField val c: Int = i2
    @JvmField val d: Int = i3
    @JvmField val e: Int = i4

    override fun equals(other: Any?): Boolean =
        this === other || (other is m4c && a == other.a && b == other.b &&
            c == other.c && d == other.d && e == other.e)

    override fun hashCode(): Int {
        var result = a.hashCode()
        result = 31 * result + b
        result = 31 * result + c
        result = 31 * result + d
        return 31 * result + e
    }

    override fun toString(): String =
        "VideoAttachmentPolicy(maxBytes=$a, maxLongEdge=$b, videoKbps=$c, audioKbps=$d, maxFps=$e)"
}
