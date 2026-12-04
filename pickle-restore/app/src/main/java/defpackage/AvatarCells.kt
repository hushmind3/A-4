package defpackage

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

// Original cell metadata types (k46 through p46, j46).
data class k46(@JvmField val a: Float, @JvmField val b: Float, @JvmField val c: Float) {
    override fun toString() = "Encoding(mMax=$a, wMax=$b, hMax=$c)"
}
data class l46(@JvmField val a: uy4, @JvmField val b: uy4, @JvmField val c: Float, @JvmField val d: xy4) {
    override fun toString() = "Eye(center=$a, size=$b, tilt=$c, highlight=$d)"
}
data class m46(@JvmField val a: xy4, @JvmField val b: List<Int>) {
    override fun toString() = "Halo(rect=$a, size=$b)"
}
data class o46(@JvmField val a: Float, @JvmField val b: Float, @JvmField val c: wy4) {
    override fun toString() = "Recolor(scale=$a, white=$b, offset=$c)"
}
data class n46(@JvmField val a: String, @JvmField val b: String,
               @JvmField val c: LinkedHashMap<String, List<Float>>, @JvmField val d: LinkedHashMap<a56, String>) {
    override fun toString() = "PlainInputs(matcapSHA256=$a, outlinesSHA256=$b, surface=$c, sheetColors=$d)"
}
data class j46(@JvmField val a: xy4, @JvmField val b: List<Int>, @JvmField val c: l46,
               @JvmField val d: l46, @JvmField val e: wy4, @JvmField val f: LinkedHashMap<q46, o46>, @JvmField val g: m46?) {
    override fun toString() = "Cell(rect=$a, size=$b, leftEye=$c, rightEye=$d, eyeColor=$e, recolor=$f, halo=$g)"
}
class p46(@JvmField val a: Float, @JvmField val b: LinkedHashMap<c56, k46>,
          @Suppress("UNUSED_PARAMETER") plainInputs: LinkedHashMap<c56, n46>,
          @JvmField val c: LinkedHashMap<c56, LinkedHashMap<a56, j46>>) {
    fun a(glyph: a56, material: c56): j46 = c.getValue(material).getValue(glyph)
    companion object {
        @Volatile @JvmField var d: ((String) -> ByteArray)? = null
        @JvmField val e: Lazy<p46> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
            val reader = d ?: throw IllegalStateException(
                "jaum-cells.json의 자원 읽기가 설치되지 않았다"
            )
            AvatarCellsLoader.load(reader)
        }
    }
}
