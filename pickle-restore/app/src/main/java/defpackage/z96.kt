package defpackage

import kotlinx.serialization.*
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*
import kotlinx.serialization.json.*

@OptIn(ExperimentalSerializationApi::class)
class z96 : KSerializer<v96> {
    companion object { @JvmField val a = z96() }
    override val descriptor = SerialDescriptor("com.pickle.client.protocol.support.JsonValue", JsonElement.serializer().descriptor)
    override fun deserialize(decoder: Decoder): v96 {
        val json = decoder as? JsonDecoder ?: throw SerializationException("JsonValue는 JSON 디코더로만 읽는다")
        return q96.a(json.decodeJsonElement())
    }
    override fun serialize(encoder: Encoder, value: v96) {
        val json = encoder as? JsonEncoder ?: throw SerializationException("JsonValue는 JSON 인코더로만 쓴다")
        json.encodeJsonElement(value.g())
    }
}
