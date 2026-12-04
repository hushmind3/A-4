package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Original src/sources/defpackage/df2.java: a kotlinx.serialization data class
 * (generated serializer bf2, descriptor "com.pickle.client.protocol.wire.
 * ChatReplyDraft"), NOT a protobuf message. The Kotlin serialization plugin
 * regenerates the same descriptor, serializer constructor and Companion
 * serializer() contract used by q92.java.
 *
 * Fields keep the R8/JADX names because the restored call sites read them as
 * a/b/c/...; @SerialName preserves the original wire names.
 */
@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatReplyDraft")
data class df2(
    @SerialName("entryId") @JvmField val a: String,
    @SerialName("partIndex") @JvmField val b: Int,
    @SerialName("quoteText") @JvmField val c: String,
    @SerialName("quoteRole") @JvmField val d: String,
    @SerialName("quoteName") @JvmField val e: String? = null,
    @SerialName("targetSeq") @JvmField val f: Int? = null,
    @SerialName("resumeSeq") @JvmField val g: Int? = null,
    @SerialName("quoteKind") @JvmField val h: String? = null,
    @SerialName("quotePath") @JvmField val i: String? = null,
) {
    override fun toString(): String =
        "ChatReplyDraft(entryId=$a, partIndex=$b, quoteText=$c, quoteRole=$d, " +
            "quoteName=$e, targetSeq=$f, resumeSeq=$g, quoteKind=$h, quotePath=$i)"
}
