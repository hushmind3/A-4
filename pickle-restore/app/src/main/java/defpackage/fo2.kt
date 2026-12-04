package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.wire.ChatTicketNotice")
data class fo2(@SerialName("event") @JvmField val a:String,
               @SerialName("catalog_id") @JvmField val b:String?=null,
               @SerialName("ticket_fraction_pct") @JvmField val c:Int?=null,
               @SerialName("tickets_remaining") @JvmField val d:Int?=null,
               @SerialName("label") @JvmField val e:String?=null,@SerialName("balance") @JvmField val f:Int?=null,
               @SerialName("period") @JvmField val g:String?=null) {
    override fun toString()="ChatTicketNotice(event=$a, catalogId=$b, ticketFractionPct=$c, ticketsRemaining=$d, label=$e, balance=$f, period=$g)"
}
