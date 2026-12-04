package defpackage;

import androidx.compose.runtime.j;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ti2 {
    public final androidx.compose.runtime.MutableState<Object> A;
    public final androidx.compose.runtime.MutableState<Object> B;
    public final androidx.compose.runtime.MutableState<Object> C;
    public final androidx.compose.runtime.MutableState<Object> D;
    public final v7 E;
    public final zl3 F;
    public final zl3 G;
    public boolean H;
    public final my1 a;
    public final kotlinx.coroutines.CoroutineScope b;
    public final q1 c;
    public final androidx.compose.runtime.MutableState<Object> d;
    public final gi0 e;
    public final androidx.compose.runtime.MutableState<Object> f;
    public final androidx.compose.runtime.MutableState<Object> g;
    public final androidx.compose.runtime.MutableState<Object> h;
    public final hy5 i;
    public final ur j;
    public uw4 k;
    public final cra l;
    public final androidx.compose.runtime.MutableState<Object> m;
    public double n;
    public double o;
    public kotlin.jvm.functions.Function0<Object> p;
    public boolean q;
    public final androidx.compose.runtime.MutableState<Object> r;
    public final androidx.compose.runtime.MutableState<Object> s;
    public final androidx.compose.runtime.MutableState<Object> t;
    public final androidx.compose.runtime.MutableState<Object> u;
    public final androidx.compose.runtime.MutableState<Object> v;
    public kotlin.jvm.functions.Function0<Object> w;
    public final androidx.compose.runtime.MutableState<Object> x;
    public final ls1 y;
    public final androidx.compose.runtime.MutableState<Object> z;

    public ti2(my1 my1Var, kotlinx.coroutines.CoroutineScope ye3Var, q1 q1Var, qg2 qg2Var) {
        my1Var.getClass();
        ye3Var.getClass();
        this.a = my1Var;
        this.b = ye3Var;
        this.c = q1Var;
        this.d = j.f(vj4.a);
        ye3Var.getClass();
        gi0 gi0Var = new gi0();
        gi0Var.a = ye3Var;
        gi0Var.b = qg2Var;
        gi0Var.c = j.f(null);
        gi0Var.d = j.f(q69.e);
        gi0Var.e = j.f(ne2.a);
        gi0Var.g = qi3.b(0.0f);
        gi0Var.h = qi3.b(0.0f);
        this.e = gi0Var;
        this.f = j.f(null);
        this.g = j.f(null);
        this.h = j.f(zj4.a);
        this.i = new hy5();
        o22 o22Var = wf2.a;
        this.j = qi3.b(48.0f);
        this.l = j.b(48.0f);
        Boolean bool = Boolean.FALSE;
        this.m = j.f(bool);
        this.n = 48.0d;
        this.p = new bc2(9);
        this.r = j.f(null);
        this.s = j.f(null);
        this.t = j.f(bool);
        this.u = j.f("");
        this.v = j.f(null);
        this.w = new bc2(10);
        this.x = j.f(null);
        this.y = new ls1(1);
        this.z = j.f(null);
        this.A = j.f(null);
        this.B = j.f(null);
        this.C = j.f(null);
        this.D = j.f(null);
        this.E = new v7(4);
        this.F = new zl3(12);
        this.G = new zl3(12);
    }

    public final double a() {
        return this.a.b() + e();
    }

    public final ax1 b() {
        return (ax1) ((jra) this.C).getValue();
    }

    public final String c() {
        return (String) ((jra) this.u).getValue();
    }

    public final ag2 d() {
        qa2 qa2Var = (qa2) ((jra) this.A).getValue();
        if (qa2Var != null) {
            return new yf2(qa2Var.a);
        }
        ax1 ax1VarB = b();
        if (ax1VarB != null) {
            return new xf2(ax1VarB.a, ax1VarB.b, ax1VarB.c);
        }
        nd2 nd2Var = (nd2) ((jra) this.z).getValue();
        if (nd2Var != null) {
            return new zf2(nd2Var.d);
        }
        return null;
    }

    public final double e() {
        return ((Boolean) ((jra) this.m).getValue()).booleanValue() ? ((Number) this.j.e()).floatValue() : this.l.k();
    }

    public final l12 f() {
        return (l12) ((jra) this.v).getValue();
    }

    public final df2 g() {
        return (df2) ((jra) this.r).getValue();
    }

    public final List h(t10 t10Var) {
        List listH;
        bl2 bl2VarI = t10Var.I();
        if (bl2VarI == null || !((Boolean) ((jra) bl2VarI.r).getValue()).booleanValue()) {
            bl2VarI = null;
        }
        return (bl2VarI == null || (listH = bl2VarI.h()) == null) ? (List) ((jra) this.d).getValue() : listH;
    }

    public final void i() {
        k(false);
        c62 c62Var = (c62) this.F.b;
        if (c62Var != null) {
            c62Var.p.invoke();
        }
        c62 c62Var2 = (c62) this.G.b;
        if (c62Var2 != null) {
            c62Var2.p.invoke();
        }
    }

    public final void j(ax1 ax1Var) {
        ((jra) this.C).setValue(ax1Var);
    }

    public final void k(boolean z) {
        ((jra) this.t).setValue(Boolean.valueOf(z));
    }

    public final void l(String str) {
        str.getClass();
        ((jra) this.u).setValue(str);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    public final void m(double d, j64 j64Var) {
        uw4 uw4Var;
        uw4 uw4VarH;
        cra craVar;
        float f = (float) d;
        boolean z = j64Var instanceof i64;
        androidx.compose.runtime.MutableState<Object> lr7Var = this.m;
        if (z) {
            uw4VarH = ((i64) j64Var).a.a();
        } else {
            if (!(j64Var instanceof g64)) {
                if (!j64Var.equals(h64.a)) {
                    d21.g();
                    return;
                }
                if (((Boolean) ((jra) lr7Var).getValue()).booleanValue()) {
                    uw4VarH = this.k;
                } else {
                    uw4Var = null;
                }
                craVar = this.l;
                if (uw4Var == null) {
                    craVar.m(f);
                    return;
                }
                this.k = uw4Var;
                if (((Boolean) ((jra) lr7Var).getValue()).booleanValue() || ((Number) ((jra) this.j.e).getValue()).floatValue() != f) {
                    qce.f(this.b, null, cf3.d, new si2(((Boolean) ((jra) lr7Var).getValue()).booleanValue(), this, craVar.k(), f, uw4Var, null), 1);
                }
                return;
            }
            int iH = ic7.h(180.0d);
            if (iH < 1) {
                iH = 1;
            }
            uw4VarH = apc.h(iH, 0, ri2.b, 2);
        }
        uw4Var = uw4VarH;
        craVar = this.l;
        if (uw4Var == null) {
            craVar.m(f);
            return;
        }
        this.k = uw4Var;
        if (((Boolean) ((jra) lr7Var).getValue()).booleanValue()) {
        }
        qce.f(this.b, null, cf3.d, new si2(((Boolean) ((jra) lr7Var).getValue()).booleanValue(), this, craVar.k(), f, uw4Var, null), 1);
    }

    public final void n(bg2 bg2Var) {
        androidx.compose.runtime.MutableState<Object> lr7Var = this.x;
        boolean z = ((bg2) ((jra) lr7Var).getValue()) != null;
        ((jra) lr7Var).setValue(bg2Var);
        if (z != (bg2Var != null)) {
            boolean z2 = bg2Var != null;
            my1 my1Var = this.a;
            my1Var.e = z2 ? Double.valueOf(my1Var.a()) : null;
            if (z2) {
                m(((Number) this.p.invoke()).doubleValue() - my1Var.b(), new i64(ri2.a));
            } else {
                this.q = true;
            }
        }
    }

    public final void o(kotlin.jvm.functions.Function0<Object> b75Var) {
        b75Var.getClass();
        this.p = b75Var;
    }

    public final void p(l12 l12Var) {
        ((jra) this.v).setValue(l12Var);
    }

    public final void q(kotlin.jvm.functions.Function0<Object> b75Var) {
        b75Var.getClass();
        this.w = b75Var;
    }

    public final void r(qa2 qa2Var) {
        ((jra) this.A).setValue(qa2Var);
    }

    public final void s(df2 df2Var) {
        ((jra) this.r).setValue(df2Var);
    }

    public final void t(String str) {
        ((jra) this.s).setValue(str);
    }

    public final void u(nd2 nd2Var) {
        ((jra) this.z).setValue(nd2Var);
    }
}
