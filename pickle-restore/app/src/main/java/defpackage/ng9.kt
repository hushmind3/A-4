package defpackage
// Source: src/sources/defpackage/ng9.java
class ng9(@JvmField val a: String,@JvmField val b: String,@JvmField val c: String) {
    override fun equals(other: Any?)=this===other || (other is ng9 && a==other.a && b==other.b && c==other.c)
    override fun hashCode(): Int=(a.hashCode()*31+b.hashCode())*31+c.hashCode()
    override fun toString()="RoomAdmission(participantSid=$a, agentSid=$b, channelEpoch=$c)"
}
