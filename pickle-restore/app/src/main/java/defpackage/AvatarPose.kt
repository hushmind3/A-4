package defpackage

data class d56(@JvmField val a: Float, @JvmField val b: Float, @JvmField val c: Float,
               @JvmField val d: Float, @JvmField val e: Float, @JvmField val f: Float,
               @JvmField val g: Float, @JvmField val h: Float, @JvmField val i: Float,
               @JvmField val j: Float, @JvmField val k: Float) {
    override fun hashCode(): Int {
        var result = 0
        for (v in floatArrayOf(3.2f,0.022f,1.8f,5.5f,0.22f,0.18f,1.6f,4.2f,0.7f,0.18f,a,b,c,d,e,f,g,h,0.38f,2.4f,i,j,7f,k,0.22f,0.045f,0.46f,0.022f,0.07f,1.08f,0.18f)) result = result * 31 + v.hashCode()
        return result
    }
    override fun toString() = "JaumMotionParameters(breathPeriod=3.2, breathAmplitude=0.022, blinkIntervalMin=1.8, blinkIntervalMax=5.5, doubleBlinkChance=0.22, blinkDuration=0.18, gazeIntervalMin=1.6, gazeIntervalMax=4.2, gazeRange=0.7, gazeEase=0.18, pressSquash=$a, springFrequency=$b, springDampingRatio=$c, hopVelocity=$d, gravity=$e, bounceRestitution=$f, landingSquash=$g, dragStretchLimit=$h, dragRadius=0.38, swayFrequency=2.4, swayDampingRatio=$i, jiggleAmplitude=$j, jiggleFrequency=7.0, jiggleDecay=$k, expressionTransition=0.22, speakBobHeight=0.045, speakBobPeriod=0.46, speakStretch=0.022, listenTilt=0.07, listenPupilScale=1.08, voiceBlend=0.18)"
    companion object {
        @JvmStatic fun a(v: d56, f: Float, f2: Float, f3: Float, f4: Float, f5: Float, f6: Float, f7: Float, f8: Float, f9: Float, f10: Float, mask: Int) = d56(
            if(mask and 1024 != 0) v.a else f, if(mask and 2048 != 0) v.b else f2, if(mask and 4096 != 0) v.c else f3,
            f4, if(mask and 16384 != 0) v.e else f5, f6, if(mask and 65536 != 0) v.g else 1.1f,
            if(mask and 131072 != 0) v.h else f7, if(mask and 1048576 != 0) v.i else f8,
            if(mask and 2097152 != 0) v.j else f9, if(mask and 8388608 != 0) v.k else f10)
    }
}
data class r46(@JvmField val a: Float, @JvmField val b: Float, @JvmField val c: Float, @JvmField val d: Float,
               @JvmField val e: Float, @JvmField val f: Float, @JvmField val g: uy4, @JvmField val h: Float,
               @JvmField val i: Float, @JvmField val j: Float, @JvmField val k: Float, @JvmField val l: Float,
               @JvmField val m: Float, @JvmField val n: Float, @JvmField val o: Float, @JvmField val p: Float) {
    constructor(f: Float, f2: Float, f3: Float, f4: Float, gaze: uy4?, f5: Float, f6: Float, f7: Float, f8: Float, f9: Float, f10: Float, mask: Int) : this(
        if(mask and 1 != 0) 0f else f, if(mask and 2 != 0) 0f else f2, if(mask and 4 != 0) 0f else f3, 0f, 0f,
        if(mask and 32 != 0) 1f else f4, if(mask and 64 != 0) uy4.c else gaze!!, if(mask and 128 != 0) 0f else 1f,
        if(mask and 256 != 0) 0f else f5, if(mask and 512 != 0) 0f else f6, if(mask and 1024 != 0) 0f else 1f,
        if(mask and 2048 != 0) 0f else f7, if(mask and 4096 != 0) 0f else f8, if(mask and 8192 != 0) 0.07f else f9,
        if(mask and 16384 != 0) 0f else f10, if(mask and 32768 != 0) 0f else 1f)
    override fun toString() = "JaumExpression(lidTop=$a, lidBottom=$b, lidTilt=$c, lidCloseLift=$d, lidClosedArc=$e, pupilScale=$f, gaze=$g, browAlpha=$h, browAngle=$i, browRaise=$j, mouthAlpha=$k, mouthOpen=$l, mouthCurve=$m, mouthWidth=$n, blush=$o, angerMark=$p)"
    companion object {
        @JvmField val q = r46(0f,0f,0f,0f,null,0f,0f,0f,0f,0f,0f,65535)
        @JvmField val r = r46(0f,0.5f,0f,1f,null,0f,0f,0.55f,1f,0.075f,0.8f,33757)
        @JvmField val s = r46(0.32f,0f,0.42f,0.92f,null,0.5f,-0.01f,0.12f,-0.9f,0.06f,0.35f,90)
        @JvmField val t = r46(0f,0f,0f,1.18f,null,-0.12f,0.05f,1f,0f,0.045f,0f,49247)
        @JvmField val u = r46(0.55f,0.45f,0.12f,0.95f,null,0f,0f,0.2f,0.6f,0.06f,0.5f,33752)
        @JvmStatic fun a(v: r46, f: Float, f2: Float, f3: Float, f4: Float, gaze: uy4?, mask: Int) = r46(
            if(mask and 1 != 0) v.a else f, v.b, v.c, if(mask and 8 != 0) v.d else f2,
            if(mask and 16 != 0) v.e else f3, if(mask and 32 != 0) v.f else f4, if(mask and 64 != 0) v.g else gaze!!,
            v.h,v.i,v.j,v.k,v.l,v.m,v.n,v.o,v.p)
        @JvmStatic fun b(f: Float, f2: Float, f3: Float) = (f3 - f2) * f + f2
    }
}
data class e56(@JvmField val a: Float, @JvmField val b: uy4, @JvmField val c: Float, @JvmField val d: uy4,
               @JvmField val e: uy4, @JvmField val f: uy4, @JvmField val g: Float, @JvmField val h: Float,
               @JvmField val i: Float, @JvmField val j: Float) {
    constructor() : this(0f,uy4.c,0f,uy4.c,uy4.c,uy4.c,0f,0f,0f,0f)
    override fun toString() = "JaumMotionSample(rotation=$a, logScale=$b, shear=$c, offset=$d, taper=$e, gaze=$f, lid=$g, closeLift=$h, closedArc=$i, light=$j)"
}
data class m56(@JvmField val a: wy4, @JvmField val b: Float, @JvmField val c: wy4, @JvmField val d: Float) {
    override fun toString() = "JaumPropLight(position=$a, radius=$b, color=$c, white=$d)"
}
data class r36(@JvmField val a: e56, @JvmField val b: Float, @JvmField val c: List<*>, @JvmField val d: m56?, @JvmField val e: Float, @JvmField val f: uy4) {
    constructor() : this(e56(),0f,emptyList<Any>(),null,1f,uy4.c)
    override fun toString() = "JaumActivityPose(motion=$a, weight=$b, props=$c, light=$d, cameraZoom=$e, cameraShift=$f)"
}
data class j56(@JvmField val a: uy4, @JvmField val b: uy4, @JvmField val c: Float, @JvmField val d: uy4,
               @JvmField val e: uy4, @JvmField val f: Float, @JvmField val g: Float, @JvmField val h: Float,
               @JvmField val i: Float, @JvmField val j: Float, @JvmField val k: r46, @JvmField val l: r36?) {
    constructor(v1: uy4?,v2: uy4?,f: Float,v3: uy4?,v4: uy4?,f2: Float,f3: Float,f4: Float,f5: Float,expr: r46?,mask: Int) : this(
        if(mask and 1 != 0) uy4.c else v1!!, if(mask and 2 != 0) uy4(1f,1f) else v2!!,
        if(mask and 4 != 0) 0f else f, if(mask and 8 != 0) uy4.c else v3!!, if(mask and 16 != 0) uy4.c else v4!!,0.38f,
        if(mask and 64 != 0) 0f else f2, if(mask and 128 != 0) 0f else f3, if(mask and 256 != 0) 0f else f4,
        if(mask and 512 != 0) 0f else f5, if(mask and 1024 != 0) r46.q else expr!!, r36())
    override fun hashCode(): Int {
        var result = a.hashCode()
        for(v in listOf(b,c,d,e,f,g,h,i,j,k,l!!)) result = result * 31 + v.hashCode()
        return result
    }
    override fun toString() = "JaumPose(translation=$a, scale=$b, shear=$c, grab=$d, pull=$e, pullRadius=$f, jiggleAmplitude=$g, jigglePhase=$h, lift=$i, excitement=$j, expression=$k, activity=$l)"
    companion object {
        @JvmField val m = 0
        @JvmStatic fun a(v: j56, expr: r46?, activity: r36?, mask: Int) = j56(v.a,v.b,v.c,v.d,v.e,v.f,v.g,v.h,v.i,v.j,if(mask and 1024 != 0) v.k else expr!!,activity)
    }
}
