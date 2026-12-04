package defpackage

// Original jrb.java: transcription segment; hash intentionally depends only on id.
class jrb(@JvmField val a: String,@JvmField val b: String,@JvmField val c: String,
    @JvmField val d: Boolean,@JvmField val e: Long) {
    @JvmField val f: Long = java.util.Date().time
    override fun equals(other: Any?)=this===other ||
        (other is jrb && a==other.a && b==other.b && c==other.c &&
            d==other.d && e==other.e && f==other.f)
    override fun hashCode(): Int=a.hashCode()
    override fun toString()="TranscriptionSegment(id=$a, text=$b, language=$c, final=$d, firstReceivedTime=$e, lastReceivedTime=$f)"
}
