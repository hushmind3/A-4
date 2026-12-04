package defpackage

import kotlinx.serialization.json.*

import kotlin.math.*

// App-owned curve methods a,b,e,i,j; SDK UTF-8 branches excluded.
object cse {
    @JvmStatic fun a(x1: Double,x2: Double,t: Double): Double {
        val u=1-t
        return t*t*t+3*u*t*t*x2+3*u*u*t*x1
    }
    @JvmStatic fun b(x1: Double,y1: Double,x2: Double,y2: Double,progress: Double): Double {
        if(progress<=0) return 0.0
        if(progress>=1) return 1.0
        var t=progress
        repeat(8) {
            val delta=a(x1,x2,t)-progress
            val u=1-t
            val derivative=3*u*u*x1+6*u*t*(x2-x1)+3*t*t*(1-x2)
            if(abs(delta)<1e-6 || abs(derivative)<1e-6) return a(y1,y2,t.coerceIn(0.0,1.0))
            t-=delta/derivative
        }
        return a(y1,y2,t.coerceIn(0.0,1.0))
    }
    @JvmStatic fun e(value: JsonElement): jn7? {
        val obj=value as? JsonObject ?: return null
        fun num(key: String)=obj[key]?.let(r5f::e)
        fun str(key: String)=obj[key]?.let(r5f::g)
        val curve=when(str("type")) {
            "spring" -> hn7(num("response")?:return null,num("damping")?:return null,num("blend_duration")?:0.0)
            "timing_curve" -> in7(num("c1x")?:return null,num("c1y")?:return null,num("c2x")?:return null,num("c2y")?:return null,num("duration")?:return null)
            "ease" -> fn7(num("duration")?:return null,str("kind")?:return null)
            "interpolating_spring" -> gn7(num("mass")?:return null,num("stiffness")?:return null,num("damping")?:return null,num("initial_velocity")?:return null)
            else -> return null
        }
        val repeat=obj["repeat"] as? JsonObject
        return jn7(curve,num("delay"),repeat!=null,repeat?.get("autoreverse")?.let(r5f::d) ?: false)
    }
    @JvmStatic fun i(mass: Double,stiffness: Double,damping: Double): Double {
        val omega=sqrt(stiffness/mass)
        var zeta=damping/(sqrt(stiffness*mass)*2)
        if(zeta>=1) zeta-=sqrt(zeta*zeta-1)
        val decay=zeta*omega
        return if(decay<=0) Double.POSITIVE_INFINITY else ln(1000.0)/decay
    }
    @JvmStatic fun j(mass: Double,stiffness: Double,damping: Double,velocity: Double,time: Double): Double {
        if(time<=0) return 0.0
        val omega=sqrt(stiffness/mass)
        val zeta=damping/(sqrt(stiffness*mass)*2)
        val result=when {
            zeta<1 -> {
                val freq=sqrt(1-zeta*zeta)*omega
                val phase=freq*time
                (sin(phase)*((-zeta*omega+velocity)/freq)-cos(phase))*exp(-zeta*omega*time)
            }
            zeta==1.0 -> ((-omega+velocity)*time-1)*exp(-omega*time)
            else -> {
                val diff=sqrt(zeta*zeta-1)
                val r1=-(zeta-diff)*omega
                val r2=-(zeta+diff)*omega
                val c1=(velocity+r2)/(r1-r2)
                exp(r2*time)*(-1-c1)+exp(r1*time)*c1
            }
        }
        return 1+result
    }
}
