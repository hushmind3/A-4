package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatSnapshotMessage")
data class sm2(
    @SerialName("role") @JvmField val a: String,
    @SerialName("id") @JvmField val b: String,
    @SerialName("text") @JvmField val c: String? = null,
    @SerialName("at") @JvmField val d: Double,
    @SerialName("seq") @JvmField val e: Int? = null,
    @SerialName("channel") @JvmField val f: String? = null,
    @SerialName("attachments") @JvmField val g: List<String>? = null,
    @SerialName("files") @JvmField val h: List<String>? = null,
    @SerialName("pages") @JvmField val i: List<da2>? = null,
    @SerialName("parts") @JvmField val j: List<Int>? = null,
    @SerialName("reply_to") @JvmField val k: gf2? = null,
    @SerialName("duration_s") @JvmField val l: Int? = null,
    @SerialName("request") @JvmField val m: bh? = null,
    @SerialName("path") @JvmField val n: String? = null,
    @SerialName("title") @JvmField val o: String? = null,
    @SerialName("inline_images") @JvmField val p: Map<String,String>? = null,
    @SerialName("inline_files") @JvmField val q: Map<String,String>? = null,
    @SerialName("inline_pages") @JvmField val r: Map<String,da2>? = null,
    @SerialName("app_references") @JvmField val s: Map<String,String>? = null,
    @SerialName("app_reference_cards") @JvmField val t: Map<String,v96>? = null,
    @SerialName("image_meta") @JvmField val u: Map<String,j12>? = null,
    @SerialName("file_meta") @JvmField val v: Map<String,vz1>? = null,
    @SerialName("video_meta") @JvmField val w: Map<String,io2>? = null,
    @SerialName("mine") @JvmField val x: Boolean? = null,
    @SerialName("sender") @JvmField val y: qd2? = null,
    @SerialName("event") @JvmField val z: String? = null,
    @SerialName("actor") @JvmField val actor: qd2? = null,
    @SerialName("target") @JvmField val target: qd2? = null,
    @SerialName("input_seqs") @JvmField val inputSeqs: List<Int>? = null,
    @SerialName("reason") @JvmField val reason: String? = null,
    @SerialName("context") @JvmField val context: tl2? = null,
    @SerialName("notice") @JvmField val notice: fo2? = null,
    @SerialName("disclosure") @JvmField val disclosure: Map<String,String>? = null
) {
    override fun toString() = "ChatSnapshotMessage(role=$a, id=$b, text=$c, at=$d, seq=$e, channel=$f, attachments=$g, files=$h, pages=$i, parts=$j, replyTo=$k, durationS=$l, request=$m, path=$n, title=$o, inlineImages=$p, inlineFiles=$q, inlinePages=$r, appReferences=$s, appReferenceCards=$t, imageMeta=$u, fileMeta=$v, videoMeta=$w, mine=$x, sender=$y, event=$z, actor=$actor, target=$target, inputSeqs=$inputSeqs, reason=$reason, context=$context, notice=$notice, disclosure=$disclosure)"

}
