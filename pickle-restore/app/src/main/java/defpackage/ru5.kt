package defpackage

/** Original ru5.java: five input slot rectangles and total height. */
class ru5(@JvmField val a: Double, @JvmField val b: mpa?, @JvmField val c: mpa?,
          @JvmField val d: mpa?, @JvmField val e: mpa?, @JvmField val f: mpa?) {
    override fun equals(other: Any?): Boolean = this === other || (other is ru5 &&
        java.lang.Double.compare(a, other.a) == 0 && b!!.equals(other.b) && c!!.equals(other.c) &&
        d!!.equals(other.d) && e!!.equals(other.e) && f!!.equals(other.f))
    override fun hashCode() = ((((a.hashCode() * 31 + b!!.hashCode()) * 31 + c!!.hashCode()) * 31 +
        d!!.hashCode()) * 31 + e!!.hashCode()) * 31 + f!!.hashCode()
    override fun toString() = "InputFrames(height=$a, leading=$b, text=$c, dictation=$d, mic=$e, trailing=$f)"
}
