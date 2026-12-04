package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

// Original Java/serializer contract; SOURCE_PRESENT, runtime parity unverified.
@Serializable
@SerialName("com.pickle.client.protocol.wire.TaskProgressContent")
class `zeb`(
    @SerialName("headline") @JvmField val `a`: String,
    @SerialName("detail") @JvmField val `b`: String,
    @SerialName("tone") @JvmField val `c`: String,
    @SerialName("badge") @JvmField val `d`: String,
    @SerialName("glyph") @JvmField val `e`: String,
    @SerialName("site_host") @JvmField val `f`: String,
    @SerialName("progress") @JvmField val `g`: Double,
    @SerialName("marks") @JvmField val `h`: List<Double>,
    @SerialName("complete") @JvmField val `i`: Boolean
) {
    override fun equals(other: Any?): Boolean = this===other || (other is `zeb` && `a`==other.`a` && `b`==other.`b` && `c`==other.`c` && `d`==other.`d` && `e`==other.`e` && `f`==other.`f` && java.lang.Double.compare(`g`, other.`g`)==0 && `h`==other.`h` && `i`==other.`i`)
    override fun hashCode(): Int = ((((((((`a`.hashCode())*31+`b`.hashCode())*31+`c`.hashCode())*31+`d`.hashCode())*31+`e`.hashCode())*31+`f`.hashCode())*31+`g`.hashCode())*31+`h`.hashCode())*31+java.lang.Boolean.hashCode(`i`)
    override fun toString(): String = "TaskProgressContent(headline=${`a`}, detail=${`b`}, tone=${`c`}, badge=${`d`}, glyph=${`e`}, siteHost=${`f`}, progress=${`g`}, marks=${`h`}, complete=${`i`})"
}
