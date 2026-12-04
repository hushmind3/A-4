package defpackage

// Original d66: the 42 vec4 values in shader block order.
data class d66(
    @JvmField val a: xy4,
    @JvmField val b: xy4,
    @JvmField val c: xy4,
    @JvmField val d: xy4,
    @JvmField val e: xy4,
    @JvmField val f: xy4,
    @JvmField val g: xy4,
    @JvmField val h: xy4,
    @JvmField val i: xy4,
    @JvmField val j: xy4,
    @JvmField val k: xy4,
    @JvmField val l: xy4,
    @JvmField val m: xy4,
    @JvmField val n: xy4,
    @JvmField val o: xy4,
    @JvmField val p: xy4,
    @JvmField val q: xy4,
    @JvmField val r: xy4,
    @JvmField val s: xy4,
    @JvmField val t: xy4,
    @JvmField val u: xy4,
    @JvmField val v: xy4,
    @JvmField val w: xy4,
    @JvmField val x: xy4,
    @JvmField val y: xy4,
    @JvmField val z: xy4,
    @JvmField val A: xy4,
    @JvmField val B: xy4,
    @JvmField val C: xy4,
    @JvmField val D: xy4,
    @JvmField val E: xy4,
    @JvmField val F: xy4,
    @JvmField val G: xy4,
    @JvmField val H: xy4,
    @JvmField val I: xy4,
    @JvmField val J: xy4,
    @JvmField val K: xy4,
    @JvmField val L: xy4,
    @JvmField val M: xy4,
    @JvmField val N: xy4,
    @JvmField val O: xy4,
    @JvmField val P: xy4
) {
    fun values(): List<xy4> = listOf(a,b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v,w,x,y,z,A,B,C,D,E,F,G,H,I,J,K,L,M,N,O,P)
    override fun toString() = "JaumUniforms(frame=$a, camera=$b, color=$c, field=$d, relief=$e, tone=$f, shade=$g, detail0=$h, detail1=$i, detail2=$j, eye=$k, cell=$l, cellCode=$m, cellOffset=$n, nativeColor=$o, deform0=$p, deform1=$q, pull=$r, jiggle=$s, eyeLeft=$t, eyeRight=$u, eyeShape=$v, highlightLeft=$w, highlightRight=$x, gaze=$y, lids=$z, brows=$A, mouth=$B, face=$C, bounds=$D, halo=$E, activity0=$F, activity1=$G, activity2=$H, light0=$I, light1=$J, prop0A=$K, prop0B=$L, prop0C=$M, prop1A=$N, prop1B=$O, prop1C=$P)"
    companion object {
        @JvmStatic fun a(v:d66,cell:xy4?,halo:xy4?,prop0:xy4?,prop1:xy4?,mask:Int,mask2:Int)=v.copy(
            l=if(mask and 2048!=0)v.l else cell!!, E=if(mask and 1073741824!=0)v.E else halo!!,
            K=if(mask2 and 16!=0)v.K else prop0!!, N=if(mask2 and 128!=0)v.N else prop1!!)
    }
}
