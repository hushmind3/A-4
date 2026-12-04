package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Original cb0.java and ab0.java descriptor: AttachmentOutboxItem. */
@Serializable
@SerialName("com.pickle.client.protocol.account.AttachmentOutboxItem")
data class cb0(
    @SerialName("upload_id") @JvmField val a: String,
    @SerialName("file") @JvmField val b: String,
    @SerialName("kind") @JvmField val c: String,
    @SerialName("name") @JvmField val d: String,
    @SerialName("mime") @JvmField val e: String,
    @SerialName("bytes") @JvmField val f: Long,
    @SerialName("target") @JvmField val g: String,
    @SerialName("normalize") @JvmField val h: Boolean? = null
) {
    fun a(bytes: Long, name: String, mime: String): cb0 = cb0(a, b, c, name, mime, bytes, g, h)

    override fun toString(): String =
        "AttachmentOutboxItem(uploadId=$a, file=$b, kind=$c, name=$d, mime=$e, bytes=$f, target=$g, normalize=$h)"
}
