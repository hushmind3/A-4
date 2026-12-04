package defpackage

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.SerializationException
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder

@Serializable
@SerialName("com.pickle.client.protocol.wire.AgentRequestContent")
private data class AgentRequestWire(
    @SerialName("kind") val a: String,
    @SerialName("question") val b: String? = null,
    @SerialName("options") val c: List<fh>? = null,
    @SerialName("site") val d: String? = null,
    @SerialName("service") val e: String? = null,
    @SerialName("source") val f: String? = null,
    @SerialName("label") val g: String? = null,
    @SerialName("icon_asset") val h: String? = null,
    @SerialName("auth_kind") val i: String? = null,
    @SerialName("attachments") val j: List<String>? = null,
    @SerialName("screenshot") val k: String? = null,
    @SerialName("icon_image") val l: String? = null,
    @SerialName("images") val m: List<String?>? = null,
    @SerialName("recommended") val n: Int? = null,
    @SerialName("multiple") val o: Boolean? = null,
    @SerialName("password") val p: Boolean? = null,
    @SerialName("username") val q: String? = null,
    @SerialName("sources") val r: List<z83>? = null,
    @SerialName("label_ko") val s: String? = null
) {
    fun content(extra:JsonObject=JsonObject(emptyMap()))=bh(a,b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,extra)
}

// Original ch retains unknown JSON keys and prevents collision with declared fields.
@OptIn(ExperimentalSerializationApi::class)
class ch : KSerializer<bh> {
    private val delegate=AgentRequestWire.serializer()
    override val descriptor=delegate.descriptor
    private val keys=(0 until descriptor.elementsCount).map{descriptor.getElementName(it)}.toSet()
    override fun deserialize(decoder:Decoder):bh {
        if(decoder !is JsonDecoder)return delegate.deserialize(decoder).content()
        val obj=decoder.decodeJsonElement() as? JsonObject
            ?: throw SerializationException("AgentRequestContent는 JSON 객체다")
        val value=decoder.json.decodeFromJsonElement(delegate,obj)
        return value.content(JsonObject(obj.filterKeys{it !in keys}))
    }
    override fun serialize(encoder:Encoder,value:bh) {
        val wire=AgentRequestWire(value.a,value.b,value.c,value.d,value.e,value.f,value.g,value.h,value.i,value.j,value.k,value.l,value.m,value.n,value.o,value.p,value.q,value.r,value.s)
        if(encoder !is JsonEncoder){delegate.serialize(encoder,wire);return}
        val obj=encoder.json.encodeToJsonElement(delegate,wire) as JsonObject
        encoder.encodeJsonElement(JsonObject(obj+value.t.filterKeys{it !in keys}))
    }
    companion object { @JvmField val a=ch() }
}
