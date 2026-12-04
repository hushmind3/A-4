package defpackage

// Original resolved style fields, expression evaluation and scale transforms.
class bd9(
    @JvmField var a: Double?,
    @JvmField var b: Double?,
    @JvmField var c: Double?,
    @JvmField var d: Double?,
    @JvmField var e: Double?,
    @JvmField var f: Double?,
    @JvmField var g: Double,
    @JvmField var h: Double?,
    @JvmField var i: Double?,
    @JvmField var j: Boolean,
    @JvmField var k: Boolean,
    @JvmField var l: Double?,
    @JvmField var m: Double?,
    @JvmField var n: hob?,
    @JvmField var o: Double?,
    @JvmField var p: String?,
    @JvmField var q: hob?,
    @JvmField var r: qw2?,
    @JvmField var s: tw2?,
    @JvmField var t: Double?,
    @JvmField var u: ad9?,
    @JvmField var v: List<qw2?>?,
    @JvmField var w: String?,
    @JvmField var x: String?,
    @JvmField var y: String?,
    @JvmField var z: String?,
    @JvmField var A: hob?,
    @JvmField var B: qw2?,
    @JvmField var C: qw2?,
    @JvmField var D: Double?,
    @JvmField var E: Double?,
    @JvmField var F: hob?,
    @JvmField var G: Double?,
    @JvmField var H: String,
    @JvmField var I: Double?,
    @JvmField var J: Double?,
    @JvmField var K: Double?,
    @JvmField var L: String?,
    @JvmField var M: Boolean,
    @JvmField var N: String?,
    @JvmField var O: Double?,
    @JvmField var P: Set<*>?,
    @JvmField var Q: String?,
    @JvmField var R: Boolean,
    @JvmField var S: Boolean?,
    @JvmField var T: Boolean,
    @JvmField var U: Boolean,
    @JvmField var V: Boolean,
    @JvmField var W: Boolean?,
    @JvmField var X: List<job>?,
    @JvmField var Y: List<job>?,
    @JvmField var Z: hob?,
    @JvmField var a0: Double?,
    @JvmField var b0: Boolean,
    @JvmField var c0: Double?,
    @JvmField var d0: Double?,
    @JvmField var e0: Double?,
    @JvmField var f0: Double?,
    @JvmField var g0: Double?,
    @JvmField var h0: Double?,
    @JvmField var i0: Map<String,qw2>,
    @JvmField var j0: a28?,
    @JvmField var k0: gx2?
) {
    constructor() : this(
        null, null, null, null, null, null, 0.0, null, null,
        false, false, null, null, null, null, null, null, null,
        null, null, null, null, null, null, null, null, null,
        null, null, null, null, null, null, "regular", null, null,
        null, null, false, null, null, null, null, false, null,
        false, false, false, null, null, null, null, null, false,
        null, null, null, null, null, null, emptyMap(), null, null
    )

    // Original cb7.f/g: adaptive or paired RGBA color expressions.
    private fun parseStyleColor(value: String): hob? {
        if (value == "adaptive") return fob(1.0)
        if (value.startsWith("adaptive@")) {
            val alpha = value.removePrefix("adaptive@").toDoubleOrNull() ?: return null
            if (alpha < 0.0 || alpha > 1.0) return null
            return fob(alpha)
        }
        fun rgba(text: String): gob? {
            if (!text.startsWith("#")) return null
            var rgb = text.substring(1)
            val at = rgb.indexOf('@')
            val alpha = if (at >= 0) {
                val number = rgb.substring(at + 1).toDoubleOrNull() ?: return null
                if (number < 0.0 || number > 1.0) return null
                rgb = rgb.substring(0, at)
                number
            } else 1.0
            if (rgb.length != 6) return null
            val packed = rgb.toLongOrNull(16) ?: return null
            return gob(((packed shr 16) and 255L) / 255.0,
                ((packed shr 8) and 255L) / 255.0, (packed and 255L) / 255.0,
                alpha, null)
        }
        val slash = value.indexOf('/')
        if (slash < 0) return rgba(value)
        val light = rgba(value.substring(0, slash)) ?: return null
        val dark = rgba(value.substring(slash + 1)) ?: return null
        return gob.a(light, dark)
    }

    fun b(context: eo4): bd9 {
        if(i0.isEmpty() && B==null && r==null && C==null && v==null) return this
        val resolved=a(this,-1)
        B?.let { resolved.A=parseStyleColor(context.d(it)) }
        r?.let { resolved.q=parseStyleColor(context.d(it)) }
        C?.let { resolved.S=context.b(it) }
        val corners=u; val expressions=v
        if(corners!=null && expressions!=null) {
            val values=doubleArrayOf(corners.a,corners.b,corners.c,corners.d)
            for((index,expression) in expressions.withIndex()) expression?.let { context.c(it) }?.let { values[index]=it }
            resolved.u=ad9(values[0],values[1],values[2],values[3])
        }
        for((key,expression) in i0) {
            val number=context.c(expression) ?: continue
            when(key) {
                "max_width_fraction" -> { resolved.m=number }
                "translate_x" -> { resolved.g0=number }
                "translate_y" -> { resolved.f0=number }
                "padding_horizontal" -> { resolved.c=number; resolved.d=number }
                "font_size" -> { resolved.G=number }
                "padding_top" -> { resolved.a=number }
                "opacity" -> { resolved.D=number }
                "height" -> { resolved.i=number }
                "backdrop_blur" -> { resolved.d0=number }
                "padding" -> { resolved.a=number; resolved.b=number; resolved.c=number; resolved.d=number }
                "padding_trailing" -> { resolved.d=number }
                "stroke_width" -> { resolved.a0=number }
                "aspect_ratio" -> { resolved.e0=number }
                "blur" -> { resolved.c0=number }
                "corner_radius" -> { resolved.t=number }
                "scale" -> { resolved.E=number }
                "width" -> { resolved.e=number }
                "line_height" -> { resolved.K=number }
                "padding_vertical" -> { resolved.a=number; resolved.b=number }
                "min_width" -> { resolved.h=number }
                "width_fraction" -> { resolved.f=number }
                "tracking" -> { resolved.J=number }
                "padding_leading" -> { resolved.c=number }
                "padding_bottom" -> { resolved.b=number }
                "rotation_deg" -> { resolved.h0=number }
                "hit_inset" -> { resolved.O=number }
            }
        }
        return resolved
    }
    fun c(scale: Double): bd9 {
        if(scale==1.0 || V) return this
        val out=a(this,-1)
        fun shadows(layers: List<job>?): List<job>?=layers?.map { job(it.a,it.b*scale,it.c*scale,it.d*scale,it.e*scale) }
        if(U) { out.Y=shadows(Y); out.X=shadows(X) }
        out.a=a?.times(scale)
        out.b=b?.times(scale)
        out.c=c?.times(scale)
        out.d=d?.times(scale)
        out.e=e?.times(scale)
        out.h=h?.times(scale)
        out.i=i?.times(scale)
        out.l=l?.times(scale)
        out.o=o?.times(scale)
        out.t=t?.times(scale)
        out.G=G?.times(scale)
        out.K=K?.times(scale)
        out.O=O?.times(scale)
        out.f0=f0?.times(scale)
        out.g0=g0?.times(scale)
        out.g=g*scale
        out.u=u?.let { ad9(it.a*scale,it.b*scale,it.c*scale,it.d*scale) }
        return out
    }
    fun d(scale: Double): bd9 {
        if(scale==1.0) return this
        return a(this,-1).also { it.G=G?.times(scale); it.K=K?.times(scale) }
    }
    private fun fields(): List<Any?> = listOf(a,b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v,w,x,y,z,A,B,C,D,E,F,G,H,I,J,K,L,M,N,O,P,Q,R,S,T,U,V,W,X,Y,Z,a0,b0,c0,d0,e0,f0,g0,h0,i0,j0,k0)
    override fun equals(other: Any?)=this===other || (other is bd9 && fields()==other.fields())
    override fun hashCode(): Int=fields().fold(0) { h,v -> h*31+when(v) { is Boolean -> java.lang.Boolean.hashCode(v); else -> v?.hashCode() ?: 0 } }
    override fun toString()="ResolvedStyle(paddingTop=$a, paddingBottom=$b, paddingLeading=$c, paddingTrailing=$d, width=$e, widthFraction=$f, widthFractionMin=$g, minWidth=$h, height=$i, maxWidthFill=$j, maxHeightFill=$k, maxWidth=$l, maxWidthFraction=$m, materialTint=$n, maxHeight=$o, frameAlign=$p, background=$q, backgroundExpression=$r, backgroundGradient=$s, cornerRadius=$t, cornerRadii=$u, cornerRadiiExpressions=$v, shapeKind=$w, hitShapeKind=$x, fixedSize=$y, glassVariant=$z, glassTint=$A, glassTintExpression=$B, hitDisabledExpression=$C, opacity=$D, scale=$E, color=$F, fontSize=$G, fontWeight=$H, fontVariableWeight=$I, tracking=$J, lineHeight=$K, textAlign=$L, monospacedDigits=$M, material=$N, hitInset=$O, edgeToEdge=$P, frameAnchor=$Q, clip=$R, hitDisabled=$S, shadowComposite=$T, shadowScaled=$U, scaleExempt=$V, textScale=$W, innerShadowLayers=$X, shadowLayers=$Y, strokeColor=$Z, strokeWidth=$a0, strokeAlignCenter=$b0, blur=$c0, backdropBlur=$d0, aspectRatio=$e0, translateY=$f0, translateX=$g0, rotationDeg=$h0, numberExpressions=$i0, scaleReference=$j0, pressMotion=$k0)"
    companion object {
        @JvmStatic fun a(old: bd9,mask: Int): bd9=bd9(old.a,old.b,old.c,old.d,old.e,old.f,old.g,old.h,old.i,old.j,old.k,old.l,old.m,old.n,old.o,old.p,old.q,old.r,old.s,old.t,old.u,old.v,old.w,old.x,old.y,old.z,old.A,old.B,old.C,if(mask and 536870912!=0) old.D else null,old.E,old.F,old.G,old.H,old.I,old.J,old.K,old.L,old.M,old.N,old.O,old.P,old.Q,old.R,old.S,old.T,old.U,old.V,old.W,old.X,old.Y,old.Z,old.a0,old.b0,old.c0,old.d0,old.e0,old.f0,old.g0,old.h0,old.i0,old.j0,old.k0)
    }
}
