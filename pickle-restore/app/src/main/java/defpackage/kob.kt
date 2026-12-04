package defpackage

// Direct transcription of src/sources/defpackage/kob.java.
class kob(@JvmField val a: Double, @JvmField val b: String?) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is kob) return false
        return java.lang.Double.compare(a, other.a) == 0 && b!!.equals(other.b)
    }

    override fun hashCode(): Int = b!!.hashCode() + java.lang.Double.hashCode(a) * 31

    override fun toString(): String = "TypographyStyle(size=$a, weight=$b)"
}
