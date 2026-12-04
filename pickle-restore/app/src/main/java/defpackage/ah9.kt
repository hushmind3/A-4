package defpackage

import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

// Original ah9.java: HKDF-extract with zero salt; HMAC-SHA256 expand(info || 0x01).
class ah9(roomSecret: String) {
    @JvmField val a: SecretKeySpec
    @JvmField var b: String?=null
    // The original replay-counter state remains vq(4), whose mixed SDK implementation is not duplicated here.
    @JvmField val c=vq(4)
    init {
        val input=roomSecret.toByteArray(Charsets.UTF_8)
        val info="pickle-room-data-v1".toByteArray(Charsets.UTF_8)
        val extract=Mac.getInstance("HmacSHA256")
        extract.init(SecretKeySpec(ByteArray(32),"HmacSHA256"))
        val prk=extract.doFinal(input)
        val expand=Mac.getInstance("HmacSHA256")
        expand.init(SecretKeySpec(prk,"HmacSHA256"))
        val key=expand.doFinal(info+byteArrayOf(1))
        a=SecretKeySpec(key,"HmacSHA256")
    }
    companion object {
        @JvmField val d="PKD1".toByteArray(Charsets.UTF_8)
        const val e=44
    }
}
