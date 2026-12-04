package defpackage

import kotlin.math.sqrt

// Original framing and snapshot configuration types.
data class t46(@JvmField val a: Float,@JvmField val b: uy4,@JvmField val c: Float,
               @JvmField val d: Boolean,@JvmField val e: Boolean,@JvmField val f: uy4) {
    constructor(fill:Float,offset:uy4,shadow:Float,halo:Boolean,turn:uy4?,mask:Int):this(fill,offset,shadow,halo,(mask and 16)==0,if(mask and 32!=0)uy4.c else turn!!)
    fun a(shape:b56,side:Float,activity:r36):Pair<Float,uy4> {
        val unit=(1.08f/a)/side
        val bounds=shape.b
        val offset=b.d(side*unit)
        val center=uy4((bounds.a+bounds.c)/2f-offset.a,(bounds.b+bounds.d)/2f-offset.b)
        return if(!e)Pair(unit,center) else Pair(unit/activity.e,center.c(activity.f))
    }
    fun c(padding:Float,side:Float):t46 {
        val factor=Math.max(side-2f*padding,1f)/Math.max(side,1f)
        return b(this,a*factor,b.d(factor),60)
    }
    override fun hashCode():Int=listOf(a,b,c,d,e,f).fold(0){acc,v->acc*31+v.hashCode()}
    override fun toString()="JaumFraming(fill=$a, offset=$b, shadow=$c, haloCircle=$d, activityFraming=$e, turn=$f)"
    companion object {
        @JvmField val g=uy4(3f,5f)
        @JvmField val h=uy4(.1269f,-.1427f)
        @JvmField val i=t46(.56f,uy4(0f,-.1f),1f,false,null,48)
        @JvmStatic fun b(v:t46,fill:Float,offset:uy4?,mask:Int)=t46(if(mask and 1!=0)v.a else fill,if(mask and 2!=0)v.b else offset!!,v.c,if(mask and 8!=0)v.d else false,v.e,v.f)
    }
}
enum class y46 { Idle, Interactive;
    companion object { @JvmField val a=Idle; @JvmField val b=Interactive; @JvmField val c=values() }
}
enum class p56(@JvmField val a:String) { Idle("idle"), Interactive("interactive"), Still("still");
    companion object { @JvmField val d=values().asList() }
}
data class w56(@JvmField val a:String,@JvmField val b:r46,@JvmField val c:Float,@JvmField val d:Float,
               @JvmField val e:Float,@JvmField val f:Float,@JvmField val g:Boolean,@JvmField val h:Int,@JvmField val i:String) {
    override fun hashCode():Int=listOf(a,b,c,d,e,f,g,h,i).fold(0){acc,v->acc*31+v.hashCode()}
    override fun toString()="SnapshotKey(appearance=$a, expression=$b, fill=$c, offsetX=$d, offsetY=$e, shadow=$f, haloCircle=$g, side=$h, activity=$i)"
}
