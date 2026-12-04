package defpackage

// Original data contract: src/sources/defpackage/sfa.java.
data class sfa(@JvmField val a: String?) : gga {
    override fun toString(): String = "RoomAdmissionChanged(channelEpoch=" + a + ")"
}
