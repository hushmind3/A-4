package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.chat.ChatRoomSummary")
data class hl2(
    @SerialName("room_id") @JvmField val a:String,
    @SerialName("kind") @JvmField val b:String,
    @SerialName("title") @JvmField val c:String,
    @SerialName("peer") @JvmField val d:qd2?=null,
    @SerialName("member_count") @JvmField val e:Int,
    @SerialName("last_seq") @JvmField val f:Int,
    @SerialName("read_seq") @JvmField val g:Int,
    @SerialName("role") @JvmField val h:String,
    @SerialName("last_event_at") @JvmField val i:String?=null,
    @SerialName("log_epoch") @JvmField val j:String?=null,
    @SerialName("projection_version") @JvmField val k:Int?=null,
    @SerialName("observer") @JvmField val l:Boolean?=null,
    @SerialName("unread") @JvmField val m:Int?=null,
    @SerialName("muted") @JvmField val n:Boolean?=null,
    @SerialName("pinned_at") @JvmField val o:String?=null,
    @SerialName("peer_read_seq") @JvmField val p:Int?=null,
    @SerialName("peer_read_at") @JvmField val q:String?=null,
    @SerialName("request_id") @JvmField val r:String?=null,
    @SerialName("request_role") @JvmField val s:String?=null,
    @SerialName("peer_joined_at") @JvmField val t:String?=null,
    @SerialName("extra_conversation_unread") @JvmField val u:Boolean?=null
) {
    override fun toString()="ChatRoomSummary(roomId=$a, kind=$b, title=$c, peer=$d, memberCount=$e, lastSeq=$f, readSeq=$g, role=$h, lastEventAt=$i, logEpoch=$j, projectionVersion=$k, observer=$l, unread=$m, muted=$n, pinnedAt=$o, peerReadSeq=$p, peerReadAt=$q, requestId=$r, requestRole=$s, peerJoinedAt=$t, extraConversationUnread=$u)"
}
