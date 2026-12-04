package defpackage

import kotlin.math.*

// Original app geometry, prop definition and pose types.
data class vy4(@JvmField val a: uy4, @JvmField val b: uy4) {
    override fun toString() = "Float2x2(column0=$a, column1=$b)"
}
data class k56(@JvmField val a: uy4, @JvmField val b: Float, @JvmField val c: Float, @JvmField val d: wy4, @JvmField val e: Float) {
    override fun toString() = "Light(at=$a, depth=$b, radius=$c, color=$d, white=$e)"
}
data class l56(@JvmField val a: String, @JvmField val b: String, @JvmField val c: uy4, @JvmField val d: Float,
               @JvmField val e: ArrayList<uy4>, @JvmField val f: Boolean, @JvmField val g: uy4,
               @JvmField val h: k56?, @JvmField val i: LinkedHashMap<c56, LinkedHashMap<a56, xy4>>) {
    override fun hashCode(): Int {
        var result = a.hashCode()
        for (value in arrayOf<Any?>(b,c,d,e,f,g,h,i)) result = 31 * result + (value?.hashCode() ?: 0)
        return result
    }
    override fun toString() = "JaumProp(id=$a, texture=$b, size=$c, pixelsPerUnit=$d, outline=$e, grounded=$f, anchor=$g, light=$h, placements=$i)"
}
data class n56(@JvmField val a: String, @JvmField val b: uy4, @JvmField val c: Float, @JvmField val d: Float, @JvmField val e: Float) {
    override fun toString() = "JaumPropPose(id=$a, position=$b, rotation=$c, scale=$d, opacity=$e)"
}
enum class o56(@JvmField val a: String) {
    Icon("icon"), Portrait("portrait"), Stage("stage");
    companion object { @JvmField val d = values().asList() }
}
class q36(@JvmField val a: String, @JvmField val b: JaumMotionFrames, @JvmField val c: String?, @JvmField val d: Boolean)
class p36(@JvmField val a: Float, @JvmField val b: LinkedHashMap<String,l56>,
          @JvmField val c: LinkedHashMap<String,q36>, @JvmField val d: LinkedHashMap<String,LinkedHashMap<c56,LinkedHashMap<a56,wy4>>>) {
    companion object {
        // Original p36.java: asset callback registration and synchronized lazy parser.
        @Volatile @JvmField var e: ((String) -> ByteArray)? = null
        @JvmField val f: Lazy<p36> = lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
            val reader = e ?: throw IllegalStateException(
                "jaum-activities.json의 자원 읽기가 설치되지 않았다"
            )
            AvatarActivitiesLoader.load(reader)
        }
    }
}

// y36 and app-owned rbe.b: transform a glyph point around the ground anchor.
class y36(shape: b56, motion: e56, @JvmField val a: j56) {
    @JvmField val b=uy4((shape.b.a+shape.b.c)/2f,(shape.b.b+shape.b.d)/2f)
    @JvmField val c=uy4((shape.b.c-shape.b.a)/2f,(shape.b.d-shape.b.b)/2f)
    @JvmField val d=uy4(b.a,shape.b.b)
    @JvmField val e: vy4 = run {
        val cosine=cos(motion.a); val sine=sin(motion.a)
        val x=exp(motion.b.a); val y=exp(motion.b.b); val shear=motion.c*y
        vy4(uy4(-sine*0f+cosine*x,0f*cosine+x*sine),uy4(-sine*y+cosine*shear,cosine*y+sine*shear))
    }
    @JvmField val f=motion.d
    @JvmField val g=motion.e
    fun a(point: uy4): uy4 {
        val x=(point.b-d.b)*a.c+point.a
        return uy4(d.a+(x-d.a)*a.b.a,d.b+(point.b-d.b)*a.b.b).c(a.a)
    }
    companion object { @JvmField val h=0 }
}
