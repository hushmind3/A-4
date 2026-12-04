package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class iw3 {
    public final bs7 A;
    public final boolean B;
    public final boolean C;
    public kw3 D;
    public boolean E;
    public boolean F;
    public final kw3 G;
    public boolean H;
    public kotlinx.coroutines.Job I;
    public f2 J;
    public boolean K;
    public boolean L;
    public String M;
    public int N;
    public boolean O;
    public tx3 P;
    public tx3 Q;
    public boolean R;
    public final ArrayList S;
    public String T;
    public boolean U;
    public lv3 V;
    public kotlinx.coroutines.Job W;
    public boolean X;
    public final HashMap Y;
    public final ywb a;
    public final kotlin.jvm.functions.Function0<Object> b;
    public final kotlinx.coroutines.CoroutineScope c;
    public final pv3 d;
    public final kotlin.jvm.functions.Function0<Object> e;
    public final pe3 f;
    public final long g;
    public final long h;
    public final kotlin.jvm.functions.Function0<Object> i;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> j;
    public o1 k;
    public xb2 l;
    public uy m;
    public zn n;
    public int o;
    public String p;
    public h1f q;
    public fv3 r;
    public fv3 s;
    public kotlinx.coroutines.Job t;
    public Long u;
    public kotlinx.coroutines.Job v;
    public boolean w;
    public int x;
    public final HashMap y;
    public lw3 z;

    public iw3(ywb ywbVar, kotlin.jvm.functions.Function0<Object> t6Var, kotlinx.coroutines.CoroutineScope ec3Var, jv3 jv3Var, pv3 pv3Var, uy uyVar) {
        wz wzVar = wz.a;
        as3 as3Var = j54.a;
        ywbVar.getClass();
        ec3Var.getClass();
        jv3Var.getClass();
        as3Var.getClass();
        this.a = ywbVar;
        this.b = t6Var;
        this.c = ec3Var;
        this.d = pv3Var;
        this.e = uyVar;
        this.f = as3Var;
        this.g = 800L;
        this.h = 5000L;
        this.i = wzVar;
        sv2 sv2Var = jv3Var.a;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(sv2Var);
        this.j = v0bVarA;
        this.p = jv3Var.d;
        this.q = jv3Var.b;
        kw kwVar = jv3Var.m;
        this.y = new HashMap(((lw3) kwVar.f).b);
        this.z = (lw3) kwVar.f;
        this.A = new bs7();
        this.B = kwVar.e;
        boolean z = kwVar.d;
        this.C = !z;
        this.D = (kw3) kwVar.b;
        this.E = kwVar.c;
        this.F = z;
        this.G = (kw3) kwVar.a;
        this.K = true;
        this.M = jv3Var.g;
        this.O = jv3Var.h;
        this.P = jv3Var.i;
        this.Q = jv3Var.j;
        this.R = jv3Var.c == kv3.DocumentCache;
        this.S = new ArrayList(jv3Var.k);
        String str = jv3Var.l;
        this.T = str;
        this.U = str != null;
        this.V = new lv3(jv3Var.c, sv2Var.a, jv3Var.f, 1000.0d * jv3Var.e);
        this.Y = new HashMap();
        t0f.b = sv2Var;
        m81 m81Var = ((sv2) v0bVarA.getValue()).f;
        zn znVar = new zn(this, 22);
        synchronized (m81Var.d) {
            m81Var.g = znVar;
        }
        if (pv3Var != null) {
            o();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(String str, mc3 mc3Var) throws Throwable {
        ew3 ew3Var;
        if (mc3Var instanceof ew3) {
            ew3Var = (ew3) mc3Var;
            int i = ew3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ew3Var.c = i - Integer.MIN_VALUE;
            } else {
                ew3Var = new ew3(this, mc3Var);
            }
        } else {
            ew3Var = new ew3(this, mc3Var);
        }
        Object obj = ew3Var.a;
        int i2 = ew3Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 daVar = new da(this, str, (kotlin.coroutines.Continuation) null);
            ew3Var.c = 1;
            Object objZ = z(daVar, ew3Var);
            Object obj2 = af3.a;
            if (objZ == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(mc3 mc3Var) {
        fw3 fw3Var;
        if (mc3Var instanceof fw3) {
            fw3Var = (fw3) mc3Var;
            int i = fw3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fw3Var.d = i - Integer.MIN_VALUE;
            } else {
                fw3Var = new fw3(this, mc3Var);
            }
        } else {
            fw3Var = new fw3(this, mc3Var);
        }
        Object obj = fw3Var.b;
        int i2 = fw3Var.d;
        f2 f2Var = null;
        if (i2 == 0) {
            ac5.d(obj);
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f2 f2Var2 = fw3Var.a;
            ac5.d(obj);
            f2Var = f2Var2;
        }
        while (true) {
            f2 f2Var3 = this.J;
            if (f2Var3 == null || f2Var3 == f2Var) {
                break;
            }
            fw3Var.a = f2Var3;
            fw3Var.d = 1;
            Object objJoin = f2Var3.join(fw3Var);
            af3 af3Var = af3.a;
            if (objJoin == af3Var) {
                return af3Var;
            }
            f2Var = f2Var3;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object C(byte[] bArr, ey3 ey3Var, int i, mx3 mx3Var) {
        boolean z = ey3Var == ey3.Account && i == this.N;
        if (z) {
            this.x++;
            kotlinx.coroutines.Job wzaVar = this.t;
            if (wzaVar != null) {
                wzaVar.cancel(null);
            }
            this.t = null;
        }
        return z(new gw3(this, ey3Var, i, bArr, z, null), mx3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(mc3 mc3Var) throws Throwable {
        hw3 hw3Var;
        pv3 pv3Var;
        zr7 zr7Var;
        zr7 zr7Var2;
        lw3 lw3Var;
        if (mc3Var instanceof hw3) {
            hw3Var = (hw3) mc3Var;
            int i = hw3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                hw3Var.e = i - Integer.MIN_VALUE;
            } else {
                hw3Var = new hw3(this, mc3Var);
            }
        } else {
            hw3Var = new hw3(this, mc3Var);
        }
        Object objG = hw3Var.c;
        int i2 = hw3Var.e;
        kotlin.coroutines.Continuation lc3Var = null;
        af3 af3Var = af3.a;
        try {
            try {
                if (i2 == 0) {
                    ac5.d(objG);
                    pv3 pv3VarW = w();
                    hw3Var.a = pv3VarW;
                    bs7 bs7Var = this.A;
                    hw3Var.b = bs7Var;
                    hw3Var.e = 1;
                    if (bs7Var.f(hw3Var) != af3Var) {
                        pv3Var = pv3VarW;
                        zr7Var = bs7Var;
                    }
                    return af3Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zr7Var2 = hw3Var.b;
                    try {
                        ac5.d(objG);
                        zr7Var2 = zr7Var2;
                        Object obj = ((ee9) objG).a;
                        ((bs7) zr7Var2).h(null);
                        return kotlin.Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        ((bs7) zr7Var2).h(null);
                        throw th;
                    }
                }
                zr7 zr7Var3 = hw3Var.b;
                pv3Var = hw3Var.a;
                ac5.d(objG);
                zr7Var = zr7Var3;
                as3 as3Var = j54.a;
                pq3 pq3Var = pq3.c;
                s8 s8Var = new s8(pv3Var, lw3Var, lc3Var, 18);
                hw3Var.a = null;
                hw3Var.b = zr7Var;
                hw3Var.e = 2;
                objG = qce.g(pq3Var, s8Var, hw3Var);
                if (objG != af3Var) {
                    zr7Var2 = zr7Var;
                    Object obj2 = ((ee9) objG).a;
                    ((bs7) zr7Var2).h(null);
                    return kotlin.Unit.INSTANCE;
                }
                return af3Var;
            } catch (Throwable th2) {
                th = th2;
                zr7Var2 = zr7Var;
                ((bs7) zr7Var2).h(null);
                throw th;
            }
            lw3Var = this.z;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sx3 sx3Var, mc3 mc3Var) {
        sv3 sv3Var;
        if (mc3Var instanceof sv3) {
            sv3Var = (sv3) mc3Var;
            int i = sv3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sv3Var.d = i - Integer.MIN_VALUE;
            } else {
                sv3Var = new sv3(this, mc3Var);
            }
        } else {
            sv3Var = new sv3(this, mc3Var);
        }
        Object obj = sv3Var.b;
        int i2 = sv3Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            sv3Var.a = sx3Var;
            sv3Var.d = 1;
            Object objB = B(sv3Var);
            Object obj2 = af3.a;
            if (objB == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sx3Var = sv3Var.a;
            ac5.d(obj);
        }
        if (!k()) {
            return Boolean.FALSE;
        }
        sx3 sx3VarS = s(ey3.Account);
        if (sx3VarS == null) {
            tx3 tx3Var = this.Q;
            sx3 sx3VarA = tx3Var != null ? tx3Var.a() : null;
            if (sx3VarA == null) {
                return Boolean.TRUE;
            }
            sx3VarS = sx3VarA;
        }
        return Boolean.valueOf((sx3Var == null || sx3Var.equals(sx3VarS)) ? false : true);
    }

    public final void b(sv2 sv2Var, h1f h1fVar, String str, ev3 ev3Var) {
        sv2 sv2Var2;
        sv2 sv2Var3;
        ey3 ey3Var = sv2Var.a;
        ey3 ey3Var2 = ey3.Public;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.j;
        ey3 ey3Var3 = ey3.Account;
        if (ey3Var == ey3Var3 || ((sv2) v0bVar.getValue()).a == ey3Var2) {
            sv2 sv2Var4 = (sv2) v0bVar.getValue();
            ey3 ey3Var4 = null;
            if (ey3Var == sv2Var4.a && str != null && str.equals(this.p) && x16.d(sv2Var.q, sv2Var4.q)) {
                fv3 fv3Var = this.r;
                if (((fv3Var == null || (sv2Var3 = fv3Var.a) == null) ? null : sv2Var3.a) == ey3Var) {
                    this.r = null;
                    return;
                }
                return;
            }
            fv3 fv3Var2 = new fv3(sv2Var, h1fVar, str, ev3Var, ((Number) this.i.invoke()).longValue());
            if (ey3Var == ey3Var3) {
                j();
            }
            boolean zL = l(fv3Var2);
            if (zL && this.L && ey3Var == ey3Var3 && sv2Var4.a == ey3Var2) {
                this.r = null;
                c(fv3Var2, ev3Var.a, null);
                return;
            }
            if (zL && this.K) {
                this.r = null;
                c(fv3Var2, dv3.ColdStart, null);
                return;
            }
            if (ey3Var != ey3Var3) {
                fv3 fv3Var3 = this.r;
                if (fv3Var3 != null && (sv2Var2 = fv3Var3.a) != null) {
                    ey3Var4 = sv2Var2.a;
                }
                if (ey3Var4 == ey3Var3) {
                    return;
                }
            }
            this.r = fv3Var2;
            uy uyVar = this.m;
            if (uyVar != null) {
                uyVar.invoke();
            }
        }
    }

    public final void c(fv3 fv3Var, dv3 dv3Var, Long l) {
        sv2 sv2Var;
        if (fv3Var.a.a == ey3.Account) {
            fv3 fv3Var2 = this.r;
            if (((fv3Var2 == null || (sv2Var = fv3Var2.a) == null) ? null : sv2Var.a) == ey3.Public) {
                this.r = null;
            }
        }
        double dLongValue = l != null ? ((Number) this.i.invoke()).longValue() - l.longValue() : 0.0d;
        sv2 sv2Var2 = fv3Var.a;
        h1f h1fVar = fv3Var.b;
        String str = fv3Var.c;
        n(sv2Var2, h1fVar, str, new cv3(dv3Var, sv2Var2.a, str, dLongValue));
    }

    public final boolean d() {
        fv3 fv3Var;
        if (!this.L || ((sv2) this.j.getValue()).a != ey3.Public || (fv3Var = this.r) == null || fv3Var.a.a != ey3.Account || !l(fv3Var)) {
            return false;
        }
        this.r = null;
        c(fv3Var, fv3Var.d.a, Long.valueOf(fv3Var.e));
        return true;
    }

    public final void e(dv3 dv3Var) {
        fv3 fv3Var = this.r;
        if (fv3Var != null && l(fv3Var)) {
            this.r = null;
            if (fv3Var.a.a == ey3.Account || ((sv2) this.j.getValue()).a == ey3.Public) {
                c(fv3Var, dv3Var, Long.valueOf(fv3Var.e));
            }
        }
    }

    public final boolean f() {
        if (!this.L || ((sv2) this.j.getValue()).a != ey3.Public) {
            return false;
        }
        fv3 fv3Var = this.s;
        if (fv3Var == null) {
            if (this.v == null) {
                return false;
            }
            this.w = true;
            return true;
        }
        if (!l(fv3Var)) {
            return false;
        }
        j();
        c(fv3Var, dv3.AccountWaitSeed, Long.valueOf(fv3Var.e));
        return true;
    }

    public final void g() {
        fv3 fv3Var = this.s;
        Long l = this.u;
        if (!this.L || this.x != 0 || fv3Var == null || l == null) {
            return;
        }
        long jMax = Math.max(fv3Var.e, l.longValue()) + this.g;
        kotlinx.coroutines.Job wzaVar = this.t;
        kotlin.coroutines.Continuation lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.t = qce.f(this.c, null, null, new er(jMax, this, lc3Var, 4), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(mc3 mc3Var) {
        tv3 tv3Var;
        if (mc3Var instanceof tv3) {
            tv3Var = (tv3) mc3Var;
            int i = tv3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tv3Var.c = i - Integer.MIN_VALUE;
            } else {
                tv3Var = new tv3(this, mc3Var);
            }
        } else {
            tv3Var = new tv3(this, mc3Var);
        }
        Object obj = tv3Var.a;
        int i2 = tv3Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            tv3Var.c = 1;
            Object objB = B(tv3Var);
            Object obj2 = af3.a;
            if (objB == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return Boolean.valueOf(k() && ((sv2) this.j.getValue()).a == ey3.Public);
    }

    public final Object i(sv2 sv2Var, h9b h9bVar) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.Y.keySet());
        pv3 pv3Var = this.d;
        if (pv3Var != null) {
            q1 q1Var = pv3Var.g;
            linkedHashSet.addAll((Collection) q1Var.invoke(sv2Var));
            sv2 sv2Var2 = (sv2) this.j.getValue();
            if (sv2Var.a == ey3.Account && sv2Var2.a == ey3.Public) {
                linkedHashSet.addAll((Collection) q1Var.invoke(sv2Var2));
            }
        }
        Object objG = qce.g(this.f, new m6(linkedHashSet, sv2Var, null, 29), h9bVar);
        return objG == af3.a ? objG : kotlin.Unit.INSTANCE;
    }

    public final void j() {
        this.s = null;
        this.w = false;
        kotlinx.coroutines.Job wzaVar = this.v;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.v = null;
        kotlinx.coroutines.Job wzaVar2 = this.t;
        if (wzaVar2 != null) {
            wzaVar2.cancel(null);
        }
        this.t = null;
    }

    public final boolean k() {
        return this.e.invoke() != null && this.O;
    }

    public final boolean l(fv3 fv3Var) {
        return x16.d(fv3Var.a.q, this.b.invoke());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(fv3 fv3Var, String str, mc3 mc3Var) {
        vv3 vv3Var;
        fv3 fv3Var2;
        if (mc3Var instanceof vv3) {
            vv3Var = (vv3) mc3Var;
            int i = vv3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vv3Var.d = i - Integer.MIN_VALUE;
            } else {
                vv3Var = new vv3(this, mc3Var);
            }
        } else {
            vv3Var = new vv3(this, mc3Var);
        }
        Object objG = vv3Var.b;
        int i2 = vv3Var.d;
        kotlin.coroutines.Continuation lc3Var = null;
        try {
            if (i2 == 0) {
                ac5.d(objG);
                if (x16.d(fv3Var.a.q, str)) {
                    return fv3Var;
                }
                pe3 pe3Var = this.f;
                s8 s8Var = new s8(fv3Var, str, this, lc3Var, 16);
                vv3Var.a = fv3Var;
                vv3Var.d = 1;
                objG = qce.g(pe3Var, s8Var, vv3Var);
                af3 af3Var = af3.a;
                if (objG == af3Var) {
                    return af3Var;
                }
                fv3Var2 = fv3Var;
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fv3Var2 = vv3Var.a;
                ac5.d(objG);
            }
            return new fv3((sv2) objG, fv3Var2.b, fv3Var2.c, fv3Var2.d, fv3Var2.e);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void n(sv2 sv2Var, h1f h1fVar, String str, cv3 cv3Var) {
        xb2 xb2Var;
        this.q = h1fVar;
        this.p = str;
        this.j.setValue(sv2Var);
        this.o++;
        sv2Var.getClass();
        t0f.b = sv2Var;
        m81 m81Var = ((sv2) this.j.getValue()).f;
        zn znVar = new zn(this, 22);
        synchronized (m81Var.d) {
            m81Var.g = znVar;
        }
        if (cv3Var != null && (xb2Var = this.l) != null) {
            xb2Var.invoke(cv3Var);
        }
        o1 o1Var = this.k;
        if (o1Var != null) {
            o1Var.invoke(sv2Var);
        }
        x();
    }

    public final void o() {
        sv2 sv2Var;
        pv3 pv3VarW = w();
        String str = (String) this.e.invoke();
        if (x16.d(str, this.M)) {
            return;
        }
        int i = 0;
        boolean z = this.M != null;
        this.M = str;
        this.N++;
        this.O = false;
        HashMap map = this.y;
        ey3 ey3Var = ey3.Account;
        map.remove(ey3Var);
        j();
        if (z) {
            kotlin.coroutines.Continuation lc3Var = null;
            this.Q = null;
            this.R = false;
            fv3 fv3Var = this.r;
            if (((fv3Var == null || (sv2Var = fv3Var.a) == null) ? null : sv2Var.a) == ey3Var) {
                this.r = null;
            }
            kotlinx.coroutines.Job wzaVarF = qce.f(this.c, null, cf3.b, new uv3(this.J, new fa(pv3VarW, lc3Var, 6), lc3Var, i), 1);
            this.J = wzaVarF;
            wzaVarF.start();
        }
    }

    public final void p() {
        kotlin.coroutines.Continuation lc3Var = null;
        if (this.H) {
            kotlinx.coroutines.Job wzaVar = this.I;
            if (wzaVar != null) {
                wzaVar.cancel(null);
            }
            this.I = null;
            q();
            return;
        }
        int i = 0;
        this.F = false;
        this.E = false;
        kw3 kw3Var = this.z.a;
        kw3 kw3Var2 = this.G;
        if (x16.d(kw3Var, kw3Var2)) {
            return;
        }
        this.z = lw3.a(this.z, kw3Var2, null, 2);
        qce.f(this.c, null, null, new xv3(this, lc3Var, i), 3);
    }

    public final void q() {
        lw3 lw3Var = this.z;
        kw3 kw3Var = lw3Var.a;
        kotlin.coroutines.Continuation lc3Var = null;
        if (kw3Var == null || !this.E || kw3Var.c == 0) {
            kw3Var = null;
        }
        if (kw3Var == null) {
            return;
        }
        ey3 ey3Var = kw3Var.a;
        String str = kw3Var.b;
        ey3Var.getClass();
        str.getClass();
        this.z = lw3.a(lw3Var, new kw3(ey3Var, str, 0), null, 2);
        qce.f(this.c, null, null, new xv3(this, lc3Var, 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, mc3 mc3Var) {
        yv3 yv3Var;
        h1f h1fVar;
        iw3 iw3Var;
        String str2;
        if (mc3Var instanceof yv3) {
            yv3Var = (yv3) mc3Var;
            int i = yv3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yv3Var.e = i - Integer.MIN_VALUE;
            } else {
                yv3Var = new yv3(this, mc3Var);
            }
        } else {
            yv3Var = new yv3(this, mc3Var);
        }
        Object objG = yv3Var.c;
        int i2 = yv3Var.e;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        try {
            if (i2 == 0) {
                ac5.d(objG);
                h1fVar = this.q;
                if (h1fVar != null && !x16.d(((sv2) this.j.getValue()).q, str)) {
                    Set setKeySet = this.Y.keySet();
                    setKeySet.getClass();
                    List listO0 = zs2.o0(setKeySet);
                    pe3 pe3Var = this.f;
                    iw3Var = this;
                    i90 i90Var = new i90(h1fVar, iw3Var, str, listO0, null, 9);
                    yv3Var.a = str;
                    yv3Var.b = h1fVar;
                    yv3Var.e = 1;
                    objG = qce.g(pe3Var, i90Var, yv3Var);
                    af3 af3Var = af3.a;
                    if (objG == af3Var) {
                        return af3Var;
                    }
                    str2 = str;
                }
                return kxbVar;
            }
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h1f h1fVar2 = yv3Var.b;
            String str3 = yv3Var.a;
            ac5.d(objG);
            iw3Var = this;
            h1fVar = h1fVar2;
            str2 = str3;
            sv2 sv2Var = (sv2) objG;
            if (iw3Var.b.invoke().equals(str2) && iw3Var.q == h1fVar) {
                iw3Var.n(sv2Var, h1fVar, iw3Var.p, null);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return kxbVar;
    }

    public final sx3 s(ey3 ey3Var) {
        sx3 sx3Var = (sx3) this.y.get(ey3Var);
        return sx3Var == null ? (sx3) this.z.b.get(ey3Var) : sx3Var;
    }

    public final boolean t(ey3 ey3Var, String str) {
        sx3 sx3Var = (sx3) this.y.get(ey3Var);
        if (x16.d(sx3Var != null ? sx3Var.a : null, str)) {
            return true;
        }
        sx3 sx3Var2 = (sx3) this.z.b.get(ey3Var);
        return x16.d(sx3Var2 != null ? sx3Var2.a : null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object u(tx3 tx3Var, ey3 ey3Var, gw3 gw3Var) {
        Object obj;
        Map mapSingletonMap;
        String str = tx3Var.a;
        HashMap map = this.y;
        int i = 0;
        ArrayList arrayList = (ArrayList) kotlin.collections.ArraysKt.filterNotNull(new sx3[]{map.get(ey3Var), this.z.b.get(ey3Var)});
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            sx3 sx3Var = (sx3) obj;
            if (x16.d(sx3Var.a, str) && sx3Var.b != null) {
                break;
            }
        }
        sx3 sx3Var2 = (sx3) obj;
        sx3 sx3VarA = tx3Var.a();
        if (sx3VarA.b != null || sx3Var2 == null) {
            sx3Var2 = sx3VarA;
        }
        map.put(ey3Var, sx3Var2);
        sx3 sx3Var3 = (sx3) this.z.b.get(ey3Var);
        if (!x16.d(sx3Var3 != null ? sx3Var3.a : null, str)) {
            return kotlin.Unit.INSTANCE;
        }
        lw3 lw3Var = this.z;
        Map map2 = lw3Var.b;
        map2.getClass();
        if (map2.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(ey3Var, sx3Var2);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(ey3Var, sx3Var2);
            mapSingletonMap = linkedHashMap;
        }
        this.z = lw3.a(lw3Var, null, mapSingletonMap, 1);
        return D(gw3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [vj4] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [iw3] */
    public final Object v(ey3 ey3Var, mc3 mc3Var) {
        zv3 zv3Var;
        ArrayList arrayList;
        if (mc3Var instanceof zv3) {
            zv3Var = (zv3) mc3Var;
            int i = zv3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv3Var.d = i - Integer.MIN_VALUE;
            } else {
                zv3Var = new zv3(this, mc3Var);
            }
        } else {
            zv3Var = new zv3(this, mc3Var);
        }
        Object obj = zv3Var.b;
        int i2 = zv3Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            zv3Var.a = ey3Var;
            zv3Var.d = 1;
            Object objB = B(zv3Var);
            af3 af3Var = af3.a;
            if (objB == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ey3Var = zv3Var.a;
            ac5.d(obj);
        }
        tx3 tx3Var = this.P;
        if (tx3Var == null) {
            tx3Var = ((jw3) w().a.d).a;
        }
        ArrayList arrayList2 = tx3Var.d;
        ArrayList arrayList3 = new ArrayList(at2.e(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            arrayList3.add(((rx3) obj2).b);
        }
        sx3 sx3VarS = s(ey3Var);
        int iOrdinal = ey3Var.ordinal();
        if (iOrdinal == 0) {
            if (sx3VarS == null) {
                sx3VarS = tx3Var.a();
            }
            return new nv3(arrayList3, this.N, sx3VarS.a, sx3VarS.b);
        }
        if (iOrdinal != 1) {
            d21.g();
            return null;
        }
        if (!k()) {
            return null;
        }
        tx3 tx3Var2 = this.Q;
        if (tx3Var2 != null) {
            ArrayList arrayList4 = tx3Var2.d;
            arrayList = new ArrayList(at2.e(arrayList4, 10));
            int size2 = arrayList4.size();
            while (i3 < size2) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                arrayList.add(((rx3) obj3).b);
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayListX = zs2.X(arrayList3, arrayList);
        TreeSet treeSet = new TreeSet();
        zs2.k0(arrayListX, treeSet);
        List listO0 = zs2.o0(treeSet);
        if (sx3VarS == null) {
            tx3 tx3Var3 = this.Q;
            sx3VarS = tx3Var3 != null ? tx3Var3.a() : null;
        }
        return new nv3(listO0, this.N, sx3VarS != null ? sx3VarS.a : null, sx3VarS != null ? sx3VarS.b : null);
    }

    public final pv3 w() {
        pv3 pv3Var = this.d;
        if (pv3Var != null) {
            return pv3Var;
        }
        in3.j("조각 저장소 없이 선 정의 번들 저장소는 수신과 로그인 상태를 받지 않는다");
        return null;
    }

    public final void x() {
        kotlinx.coroutines.Job wzaVar = this.W;
        kotlin.coroutines.Continuation lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        if (this.X) {
            this.W = qce.f(this.c, this.f, null, new aw3(((sv2) this.j.getValue()).f, lc3Var, 0), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(mc3 mc3Var) {
        cw3 cw3Var;
        pv3 pv3VarW;
        int i;
        qp2 qp2Var;
        if (mc3Var instanceof cw3) {
            cw3Var = (cw3) mc3Var;
            int i2 = cw3Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cw3Var.f = i2 - Integer.MIN_VALUE;
            } else {
                cw3Var = new cw3(this, mc3Var);
            }
        } else {
            cw3Var = new cw3(this, mc3Var);
        }
        Object objG = cw3Var.d;
        int i3 = cw3Var.f;
        kotlin.coroutines.Continuation lc3Var = null;
        Object obj = af3.a;
        if (i3 == 0) {
            ac5.d(objG);
            pv3VarW = w();
            cw3Var.a = pv3VarW;
            cw3Var.f = 1;
            if (B(cw3Var) != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            pv3VarW = cw3Var.a;
            ac5.d(objG);
        } else {
            if (i3 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = cw3Var.c;
            qp2Var = cw3Var.b;
            ac5.d(objG);
        }
        if (objG == null) {
            zu3 zu3Var = (zu3) qp2Var.b;
            return new ov3(i, zu3Var.a, (String) qp2Var.d, zu3Var.b);
        }
        return null;
        if (k()) {
            zu3 zu3Var2 = pv3VarW.c;
            wnc wncVar = pv3VarW.d;
            String str = (String) this.e.invoke();
            qp2 qp2Var2 = (zu3Var2 == null || str == null) ? null : new qp2(zu3Var2, wncVar, str);
            if (qp2Var2 != null) {
                i = this.N;
                as3 as3Var = j54.a;
                pq3 pq3Var = pq3.c;
                g6 g6Var = new g6(qp2Var2, lc3Var, 14);
                cw3Var.a = null;
                cw3Var.b = qp2Var2;
                cw3Var.c = i;
                cw3Var.f = 2;
                objG = qce.g(pq3Var, g6Var, cw3Var);
                if (objG != obj) {
                    qp2Var = qp2Var2;
                    if (objG == null) {
                        zu3 zu3Var3 = (zu3) qp2Var.b;
                        return new ov3(i, zu3Var3.a, (String) qp2Var.d, zu3Var3.b);
                    }
                }
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(Function1 function1, mc3 mc3Var) throws Throwable {
        dw3 dw3Var;
        if (mc3Var instanceof dw3) {
            dw3Var = (dw3) mc3Var;
            int i = dw3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dw3Var.c = i - Integer.MIN_VALUE;
            } else {
                dw3Var = new dw3(this, mc3Var);
            }
        } else {
            dw3Var = new dw3(this, mc3Var);
        }
        Object objW = dw3Var.a;
        int i2 = dw3Var.c;
        int i3 = 1;
        kotlin.coroutines.Continuation lc3Var = null;
        if (i2 == 0) {
            ac5.d(objW);
            kotlinx.coroutines.Deferred<Object> ru3VarA = qce.a(this.c, null, cf3.b, new uv3(this.J, function1, lc3Var, i3), 1);
            this.J = ru3VarA;
            dw3Var.c = 1;
            objW = ru3VarA.await(dw3Var);
            af3 af3Var = af3.a;
            if (objW == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objW);
        }
        Object obj = ((ee9) objW).a;
        ac5.d(obj);
        return obj;
    }
}
