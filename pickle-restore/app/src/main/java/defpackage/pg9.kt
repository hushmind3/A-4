package defpackage

// Original pg9.java: sealed room challenge; participantSid required.
class pg9(@JvmField val a: String?,@JvmField val b: String,@JvmField val c: String?,@JvmField val d: Long):qg9 {
    override fun equals(other: Any?)=this===other || (other is pg9 &&
        a!!.equals(other.a) && b==other.b && c!!.equals(other.c) && d==other.d)
    override fun hashCode(): Int=(((a!!.hashCode()*31+b.hashCode())*31+c!!.hashCode())*31)+d.hashCode()
    override fun toString()="Challenge(sessionId=$a, participantSid=$b, nonce=$c, expiresAfter=$d)"
}
