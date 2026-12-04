package defpackage;

import android.content.ClipDescription;
import androidx.compose.runtime.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class rib {
    public final jna A;
    public boolean B;
    public final exb a;
    public km6 d;
    public kotlin.jvm.functions.Function0<Object> g;
    public wq2 h;
    public kotlinx.coroutines.CoroutineScope i;
    public tl8 j;
    public vh5 k;
    public s15 l;
    public final androidx.compose.runtime.MutableState<Object> m;
    public final androidx.compose.runtime.MutableState<Object> n;
    public long o;
    public ukb p;
    public long q;
    public final androidx.compose.runtime.MutableState<Object> r;
    public final androidx.compose.runtime.MutableState<Object> s;
    public int t;
    public zib u;
    public fna v;
    public ukb w;
    public final androidx.compose.runtime.MutableState<Object> x;
    public final kr9 y;
    public final pib z;
    public e28 b = k2c.a;
    public Function1 c = new cib(6);
    public final androidx.compose.runtime.MutableState<Object> e = j.f(new zib((String) null, 0, 7));
    public z9c f = uk7.B1;

    public rib(exb exbVar) {
        this.a = exbVar;
        Boolean bool = Boolean.TRUE;
        this.m = j.f(bool);
        this.n = j.f(bool);
        this.o = 0L;
        this.q = 0L;
        this.r = j.f(null);
        this.s = j.f(null);
        this.t = -1;
        this.u = new zib((String) null, 0L, 7);
        this.x = j.f(Boolean.FALSE);
        this.y = new kr9(27);
        this.z = new pib(this);
        this.A = new jna(this);
    }

    public static zib b(ou ouVar, long j) {
        return new zib(ouVar, j, (ukb) null);
    }

    public final kotlinx.coroutines.Job a(boolean z) {
        kotlinx.coroutines.CoroutineScope ye3Var = this.i;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (ye3Var == null) {
            return null;
        }
        return qce.f(ye3Var, null, cf3.d, new s71(3, lc3Var, this, z), 1);
    }

    public final void c() {
        kotlinx.coroutines.CoroutineScope ye3Var = this.i;
        if (ye3Var != null) {
            qce.f(ye3Var, null, cf3.d, new mib(this, null, 1), 1);
        }
    }

    public final void d(b28 b28Var) {
        if (!ukb.c(l().b)) {
            km6 km6Var = this.d;
            kkb kkbVarD = km6Var != null ? km6Var.d() : null;
            int iE = (b28Var == null || kkbVarD == null) ? ukb.e(l().b) : this.b.transformedToOriginal(kkbVarD.b(b28Var.a, true));
            zib zibVarA = zib.a(l(), null, wme.a(iE, iE), 5);
            this.c.invoke(zibVarA);
            this.w = new ukb(zibVarA.b);
        }
        r((b28Var == null || l().a.b.length() <= 0) ? kh5.a : kh5.c);
        u(false);
    }

    public final void e(boolean z) {
        s15 s15Var;
        km6 km6Var = this.d;
        if (km6Var != null && !km6Var.b() && (s15Var = this.l) != null) {
            s15 s15Var2 = s15.b;
            s15Var.a();
        }
        this.u = l();
        u(z);
        r(kh5.b);
    }

    public final vb8 f() {
        String str;
        ukb ukbVar;
        ou ouVarK = k();
        if (ouVarK == null || (str = ouVarK.b) == null || (ukbVar = this.w) == null) {
            return null;
        }
        long j = ukbVar.a;
        return new vb8(str, new ukb(wme.a(this.b.originalToTransformed((int) (j >> 32)), this.b.originalToTransformed((int) (j & 4294967295L)))));
    }

    public final b28 g() {
        return (b28) ((jra) this.s).getValue();
    }

    public final boolean h() {
        return ((Boolean) ((jra) this.m).getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) ((jra) this.n).getValue()).booleanValue();
    }

    public final long j(boolean z) {
        kkb kkbVarD;
        long j;
        km6 km6Var = this.d;
        if (km6Var == null || (kkbVarD = km6Var.d()) == null) {
            return 9205357640488583168L;
        }
        jkb jkbVar = kkbVarD.a;
        ou ouVarK = k();
        if (ouVarK == null) {
            return 9205357640488583168L;
        }
        if (!x16.d(ouVarK.b, jkbVar.a.a.b)) {
            return 9205357640488583168L;
        }
        zib zibVarL = l();
        if (z) {
            long j2 = zibVarL.b;
            int i = ukb.c;
            j = j2 >> 32;
        } else {
            long j3 = zibVarL.b;
            int i2 = ukb.c;
            j = j3 & 4294967295L;
        }
        return zme.d(jkbVar, this.b.originalToTransformed((int) j), z, ukb.g(l().b));
    }

    public final ou k() {
        km6 km6Var = this.d;
        if (km6Var != null) {
            return (ou) km6Var.a.c;
        }
        return null;
    }

    public final zib l() {
        return (zib) ((jra) this.e).getValue();
    }

    public final void m() {
        kotlinx.coroutines.Job wzaVar;
        lhb lhbVar = (lhb) this.y.b;
        if (lhbVar == null || (wzaVar = lhbVar.I1) == null) {
            return;
        }
        wzaVar.cancel(null);
        lhbVar.I1 = null;
    }

    public final void n(ukb ukbVar) {
        ou ouVarK;
        String str;
        kotlinx.coroutines.CoroutineScope ye3Var;
        if (ukbVar == null) {
            return;
        }
        long j = ukbVar.a;
        tl8 tl8Var = this.j;
        if (tl8Var == null || (ouVarK = k()) == null || (str = ouVarK.b) == null) {
            return;
        }
        e28 e28Var = this.b;
        long jA = wme.a(e28Var.originalToTransformed((int) (j >> 32)), e28Var.originalToTransformed((int) (j & 4294967295L)));
        if (str.length() <= 0 || ukb.c(jA) || (ye3Var = this.i) == null) {
            return;
        }
        qce.f(ye3Var, null, null, new hb3(tl8Var, str, jA, ukbVar, this, e28Var, null), 3);
    }

    public final void o() {
        kotlinx.coroutines.CoroutineScope ye3Var = this.i;
        if (ye3Var != null) {
            qce.f(ye3Var, null, cf3.d, new mib(this, null, 2), 1);
        }
    }

    public final void p(b28 b28Var) {
        ((jra) this.s).setValue(b28Var);
    }

    public final void q(ih5 ih5Var) {
        ((jra) this.r).setValue(ih5Var);
    }

    public final void r(kh5 kh5Var) {
        km6 km6Var = this.d;
        if (km6Var != null) {
            if (km6Var.a() == kh5Var) {
                km6Var = null;
            }
            if (km6Var != null) {
                ((jra) km6Var.k).setValue(kh5Var);
            }
        }
    }

    public final void s() {
        km6 km6Var;
        rqa rqaVarD = mce.d();
        Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
        rqa rqaVarF = mce.f(rqaVarD);
        try {
            if (!i() || ((km6Var = this.d) != null && !((Boolean) ((jra) km6Var.q).getValue()).booleanValue())) {
                mce.h(rqaVarD, rqaVarF, function1E);
            } else {
                mce.h(rqaVarD, rqaVarF, function1E);
                this.y.O();
            }
        } catch (Throwable th) {
            mce.h(rqaVarD, rqaVarF, function1E);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(mc3 mc3Var) {
        qib qibVar;
        if (mc3Var instanceof qib) {
            qibVar = (qib) mc3Var;
            int i = qibVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                qibVar.d = i - Integer.MIN_VALUE;
            } else {
                qibVar = new qib(this, mc3Var);
            }
        } else {
            qibVar = new qib(this, mc3Var);
        }
        Object objValueOf = qibVar.b;
        int i2 = qibVar.d;
        if (i2 == 0) {
            ac5.d(objValueOf);
            wq2 wq2Var = this.h;
            if (wq2Var != null) {
                qibVar.a = this;
                qibVar.d = 1;
                ClipDescription primaryClipDescription = ((dk) wq2Var).a.a().getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*"));
                Object obj = af3.a;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return kxb.a;
        }
        if (i2 != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = qibVar.a;
        ac5.d(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        ((jra) this.x).setValue(bool);
        return kxb.a;
    }

    public final void u(boolean z) {
        km6 km6Var = this.d;
        if (km6Var != null) {
            ((jra) km6Var.l).setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    public final long v(zib zibVar, long j, boolean z, boolean z2, baa baaVar, boolean z3, wh5 wh5Var) {
        kkb kkbVarD;
        long j2;
        aaa aaaVar;
        boolean z4;
        boolean z5;
        vh5 vh5Var;
        int i;
        km6 km6Var = this.d;
        if (km6Var == null || (kkbVarD = km6Var.d()) == null) {
            return ukb.b;
        }
        e28 e28Var = this.b;
        long j3 = zibVar.b;
        ou ouVar = zibVar.a;
        int i2 = ukb.c;
        long jA = wme.a(e28Var.originalToTransformed((int) (j3 >> 32)), this.b.originalToTransformed((int) (j3 & 4294967295L)));
        int iB = kkbVarD.b(j, false);
        int i3 = (z2 || z) ? iB : (int) (jA >> 32);
        int i4 = (!z2 || z) ? iB : (int) (jA & 4294967295L);
        fna fnaVar = this.v;
        int i5 = (z || fnaVar == null || (i = this.t) == -1) ? -1 : i;
        jkb jkbVar = kkbVarD.a;
        if (z) {
            j2 = 4294967295L;
            aaaVar = null;
        } else {
            j2 = 4294967295L;
            int i6 = (int) (jA >> 32);
            z9a z9aVar = new z9a(kfd.A(jkbVar, i6), i6, 1L);
            int i7 = (int) (jA & 4294967295L);
            aaaVar = new aaa(z9aVar, new z9a(kfd.A(jkbVar, i7), i7, 1L), ukb.g(jA));
        }
        fna fnaVar2 = new fna(z2, 1, 1, aaaVar, new t9a(1L, 1, i3, i4, i5, jkbVar));
        if (!fnaVar2.l(fnaVar)) {
            return j3;
        }
        this.v = fnaVar2;
        this.t = iB;
        aaa aaaVarA = baaVar.a(fnaVar2);
        long jA2 = wme.a(this.b.transformedToOriginal(aaaVarA.a.b), this.b.transformedToOriginal(aaaVarA.b.b));
        if (ukb.b(jA2, j3)) {
            return j3;
        }
        boolean z6 = ukb.g(jA2) != ukb.g(j3) && ukb.b(wme.a((int) (jA2 & j2), (int) (jA2 >> 32)), j3);
        boolean z7 = ukb.c(jA2) && ukb.c(j3);
        if (z3 && ouVar.b.length() > 0 && !z6 && !z7 && wh5Var != null && (vh5Var = this.k) != null) {
            ((ll8) vh5Var).a(wh5Var.a);
        }
        this.c.invoke(b(ouVar, jA2));
        this.w = new ukb(jA2);
        if (!z3) {
            u(!ukb.c(jA2));
        }
        km6 km6Var2 = this.d;
        if (km6Var2 != null) {
            ((jra) km6Var2.q).setValue(Boolean.valueOf(z3));
        }
        km6 km6Var3 = this.d;
        if (km6Var3 != null) {
            ((jra) km6Var3.m).setValue(Boolean.valueOf(!ukb.c(jA2) && ple.c(this, true)));
        }
        km6 km6Var4 = this.d;
        if (km6Var4 != null) {
            if (ukb.c(jA2)) {
                z4 = false;
            } else {
                z4 = false;
                if (ple.c(this, false)) {
                    z5 = true;
                }
                ((jra) km6Var4.n).setValue(Boolean.valueOf(z5));
            }
            z5 = z4;
            ((jra) km6Var4.n).setValue(Boolean.valueOf(z5));
        } else {
            z4 = false;
        }
        km6 km6Var5 = this.d;
        if (km6Var5 != null) {
            ((jra) km6Var5.o).setValue(Boolean.valueOf((ukb.c(jA2) && ple.c(this, true)) ? true : z4));
        }
        return jA2;
    }
}
