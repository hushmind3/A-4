package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("com.pickle.client.protocol.wire.NameSuggestionDto")
data class nt7(
    @SerialName("name") @JvmField val a: String
) {
    override fun hashCode(): Int {
        var result = a.hashCode()
        return result
    }
    override fun toString() = "NameSuggestionDto(name=$a)"
}
