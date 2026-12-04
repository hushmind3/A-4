package defpackage

data class eca(@JvmField val a: String, @JvmField val b: Int, @JvmField val c: Int, @JvmField val d: Int?) {
    override fun toString() = "SendTextReplyTo(targetId=$a, targetSeq=$b, partIndex=$c, resumeSeq=$d)"
}
