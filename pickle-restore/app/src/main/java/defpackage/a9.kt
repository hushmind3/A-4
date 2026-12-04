package defpackage

import java.util.UUID
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.account.AccountSubmission")
data class a9(
    @SerialName("kind") @JvmField val a: z8,
    @SerialName("value") @JvmField val b: String,
    @SerialName("target") @JvmField val c: String,
    @SerialName("id") @JvmField val d: String = UUID.randomUUID().toString()
) {
    override fun hashCode() = ((a.hashCode()*31+b.hashCode())*31+c.hashCode())*31+d.hashCode()
    override fun toString() = "AccountSubmission(kind=$a, value=$b, target=$c, id=$d)"
}
