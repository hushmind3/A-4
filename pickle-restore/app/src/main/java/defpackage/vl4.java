package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class vl4 {
    public static final boolean h = Log.isLoggable("Engine", 2);
    public final wnc a;
    public final wo7 b;
    public final w67 c;
    public final n03 d;
    public final sw0 e;
    public final fn f;
    public final t10 g;

    public vl4(w67 w67Var, fo5 fo5Var, fc5 fc5Var, fc5 fc5Var2, fc5 fc5Var3, fc5 fc5Var4) {
        this.c = w67Var;
        ul4 ul4Var = new ul4(fo5Var);
        t10 t10Var = new t10(7);
        this.g = t10Var;
        synchronized (this) {
            synchronized (t10Var) {
                t10Var.c = this;
            }
        }
        this.b = new wo7();
        this.a = new wnc(26);
        n03 n03Var = new n03();
        n03Var.g = bfe.c(150, new p87(n03Var, 22));
        n03Var.a = fc5Var;
        n03Var.b = fc5Var2;
        n03Var.c = fc5Var3;
        n03Var.d = fc5Var4;
        n03Var.e = this;
        n03Var.f = this;
        this.d = n03Var;
        this.f = new fn(ul4Var);
        this.e = new sw0(5);
        w67Var.d = this;
    }

    public static void c(String str, long j, im4 im4Var) {
        StringBuilder sbL = mg1.l(str, " in ");
        sbL.append(z27.a(j));
        sbL.append("ms, key: ");
        sbL.append(im4Var);
        Log.v("Engine", sbL.toString());
    }

    public static void f(dd9 dd9Var) {
        if (dd9Var instanceof jm4) {
            ((jm4) dd9Var).d();
        } else {
            in3.n("Cannot release anything but an EngineResource");
        }
    }

    public final qp2 a(cc5 cc5Var, Object obj, cb6 cb6Var, int i, int i2, Class cls, Class cls2, vt8 vt8Var, u44 u44Var, m51 m51Var, boolean z, boolean z2, g78 g78Var, boolean z3, boolean z4, cna cnaVar, h44 h44Var) {
        long jElapsedRealtimeNanos;
        if (h) {
            int i3 = z27.b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        im4 im4Var = new im4(obj, cb6Var, i, i2, m51Var, cls, cls2, g78Var);
        synchronized (this) {
            try {
                jm4 jm4VarB = b(im4Var, z3, jElapsedRealtimeNanos);
                if (jm4VarB == null) {
                    return g(cc5Var, obj, cb6Var, i, i2, cls, cls2, vt8Var, u44Var, m51Var, z, z2, g78Var, z3, z4, cnaVar, h44Var, im4Var, jElapsedRealtimeNanos);
                }
                cnaVar.i(jm4VarB, 5);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jm4 b(im4 im4Var, boolean z, long j) {
        jm4 jm4Var;
        Object obj;
        vl4 vl4Var;
        im4 im4Var2;
        jm4 jm4Var2;
        if (z) {
            t10 t10Var = this.g;
            synchronized (t10Var) {
                hb hbVar = (hb) ((HashMap) t10Var.a).get(im4Var);
                if (hbVar == null) {
                    jm4Var = null;
                } else {
                    jm4Var = (jm4) hbVar.get();
                    if (jm4Var == null) {
                        t10Var.u(hbVar);
                    }
                }
            }
            if (jm4Var != null) {
                jm4Var.b();
            }
            if (jm4Var != null) {
                if (h) {
                    c("Loaded resource from active resources", j, im4Var);
                }
                return jm4Var;
            }
            w67 w67Var = this.c;
            synchronized (w67Var) {
                v67 v67Var = (v67) ((LinkedHashMap) w67Var.c).remove(im4Var);
                if (v67Var == null) {
                    obj = null;
                } else {
                    w67Var.b -= (long) v67Var.b;
                    obj = v67Var.a;
                }
            }
            dd9 dd9Var = (dd9) obj;
            if (dd9Var == null) {
                vl4Var = this;
                im4Var2 = im4Var;
                jm4Var2 = null;
            } else if (dd9Var instanceof jm4) {
                jm4Var2 = (jm4) dd9Var;
                vl4Var = this;
                im4Var2 = im4Var;
            } else {
                vl4Var = this;
                im4Var2 = im4Var;
                jm4Var2 = new jm4(dd9Var, true, true, im4Var2, vl4Var);
            }
            if (jm4Var2 != null) {
                jm4Var2.b();
                vl4Var.g.f(im4Var2, jm4Var2);
            }
            if (jm4Var2 != null) {
                if (h) {
                    c("Loaded resource from cache", j, im4Var2);
                }
                return jm4Var2;
            }
        }
        return null;
    }

    public final synchronized void d(hm4 hm4Var, im4 im4Var, jm4 jm4Var) {
        if (jm4Var != null) {
            try {
                if (jm4Var.a) {
                    this.g.f(im4Var, jm4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        wnc wncVar = this.a;
        wncVar.getClass();
        hm4Var.getClass();
        HashMap map = (HashMap) wncVar.b;
        if (hm4Var == map.get(im4Var)) {
            map.remove(im4Var);
        }
    }

    public final void e(cb6 cb6Var, jm4 jm4Var) {
        t10 t10Var = this.g;
        synchronized (t10Var) {
            hb hbVar = (hb) ((HashMap) t10Var.a).remove(cb6Var);
            if (hbVar != null) {
                hbVar.c = null;
                hbVar.clear();
            }
        }
        if (jm4Var.a) {
        } else {
            this.e.r(jm4Var, false);
        }
    }

    public final qp2 g(cc5 cc5Var, Object obj, cb6 cb6Var, int i, int i2, Class cls, Class cls2, vt8 vt8Var, u44 u44Var, m51 m51Var, boolean z, boolean z2, g78 g78Var, boolean z3, boolean z4, cna cnaVar, Executor executor, im4 im4Var, long j) {
        fc5 fc5Var;
        hm4 hm4Var = (hm4) ((HashMap) this.a.b).get(im4Var);
        if (hm4Var != null) {
            hm4Var.a(cnaVar, executor);
            if (h) {
                c("Added to existing load", j, im4Var);
            }
            return new qp2(this, cnaVar, hm4Var);
        }
        hm4 hm4Var2 = (hm4) ((qp2) this.d.g).g();
        synchronized (hm4Var2) {
            hm4Var2.Z = im4Var;
            hm4Var2.y1 = z3;
            hm4Var2.z1 = z4;
        }
        fn fnVar = this.f;
        a aVar = (a) ((qp2) fnVar.d).g();
        int i3 = fnVar.b;
        fnVar.b = i3 + 1;
        pn3 pn3Var = aVar.a;
        ul4 ul4Var = aVar.d;
        pn3Var.c = cc5Var;
        pn3Var.d = obj;
        pn3Var.n = cb6Var;
        pn3Var.e = i;
        pn3Var.f = i2;
        pn3Var.p = u44Var;
        pn3Var.g = cls;
        pn3Var.h = ul4Var;
        pn3Var.k = cls2;
        pn3Var.o = vt8Var;
        pn3Var.i = g78Var;
        pn3Var.j = m51Var;
        pn3Var.q = z;
        pn3Var.r = z2;
        aVar.X = cc5Var;
        aVar.Y = cb6Var;
        aVar.Z = vt8Var;
        aVar.y1 = im4Var;
        aVar.z1 = i;
        aVar.A1 = i2;
        aVar.B1 = u44Var;
        aVar.C1 = g78Var;
        aVar.D1 = hm4Var2;
        aVar.E1 = i3;
        aVar.R1 = 1;
        aVar.G1 = obj;
        wnc wncVar = this.a;
        wncVar.getClass();
        ((HashMap) wncVar.b).put(im4Var, hm4Var2);
        hm4Var2.a(cnaVar, executor);
        synchronized (hm4Var2) {
            hm4Var2.G1 = aVar;
            int iH = aVar.h(1);
            if (iH == 2 || iH == 3) {
                fc5Var = hm4Var2.f;
            } else {
                fc5Var = hm4Var2.z1 ? hm4Var2.X : hm4Var2.g;
            }
            fc5Var.execute(aVar);
        }
        if (h) {
            c("Started new load", j, im4Var);
        }
        return new qp2(this, cnaVar, hm4Var2);
    }
}
