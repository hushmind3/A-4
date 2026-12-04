package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ah6 implements i94 {
    public final xh1 a = new xh1();
    public h94 b;

    @Override // defpackage.jz3
    public final float A(long j) {
        return this.a.A(j);
    }

    @Override // defpackage.i94
    public final long B0() {
        return this.a.B0();
    }

    @Override // defpackage.jz3
    public final long E0(long j) {
        return this.a.E0(j);
    }

    @Override // defpackage.jz3
    public final float H0(long j) {
        return this.a.H0(j);
    }

    @Override // defpackage.i94
    public final void K(long j, long j2, long j3, float f) {
        this.a.K(j, j2, j3, f);
    }

    @Override // defpackage.i94
    public final void K0(long j, long j2, long j3, float f, int i) {
        this.a.K0(j, j2, j3, f, i);
    }

    @Override // defpackage.jz3
    public final long O(float f) {
        return this.a.O(f);
    }

    @Override // defpackage.jz3
    public final float S(int i) {
        return this.a.S(i);
    }

    @Override // defpackage.jz3
    public final float V(float f) {
        return f / this.a.c();
    }

    @Override // defpackage.i94
    public final void X(long j, float f, long j2, float f2, j94 j94Var, int i) {
        this.a.X(j, f, j2, f2, j94Var, i);
    }

    @Override // defpackage.i94
    public final void Z(m01 m01Var, long j, long j2, float f, j94 j94Var, int i) {
        this.a.Z(m01Var, j, j2, f, j94Var, i);
    }

    public final void a() {
        xh1 xh1Var = this.a;
        t10 t10Var = xh1Var.b;
        vh1 vh1VarB = xh1Var.b.B();
        ly3 ly3Var = this.b;
        if (ly3Var == null) {
            throw je3.s("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        fl7 fl7Var = (fl7) ly3Var;
        fl7 fl7VarE = fl7Var.a.f;
        if (fl7VarE != null && (fl7VarE.d & 4) != 0) {
            while (true) {
                if (fl7VarE != null) {
                    int i = fl7VarE.c;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            fl7VarE = fl7VarE.f;
                        }
                    }
                }
                fl7VarE = null;
                break;
            }
        } else {
            fl7VarE = null;
            break;
        }
        if (fl7VarE == null) {
            kz7 kz7VarG = m1f.g(ly3Var, 4);
            if (kz7VarG.b1() == fl7Var.a) {
                kz7VarG = kz7VarG.D1;
                kz7VarG.getClass();
            }
            kz7VarG.q1(vh1VarB, (df5) t10Var.b);
            return;
        }
        qr7 qr7Var = null;
        while (fl7VarE != null) {
            if (fl7VarE instanceof h94) {
                h94 h94Var = (h94) fl7VarE;
                df5 df5Var = (df5) t10Var.b;
                kz7 kz7VarG2 = m1f.g(h94Var, 4);
                long jB = s8e.b(kz7VarG2.c);
                yg6 yg6Var = kz7VarG2.C1;
                yg6Var.getClass();
                ((vk) bh6.a(yg6Var)).getSharedDrawScope().b(vh1VarB, jB, kz7VarG2, h94Var, df5Var);
            } else if ((fl7VarE.c & 4) != 0 && (fl7VarE instanceof oy3)) {
                int i2 = 0;
                for (fl7 fl7Var2 = ((oy3) fl7VarE).D1; fl7Var2 != null; fl7Var2 = fl7Var2.f) {
                    if ((fl7Var2.c & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            fl7VarE = fl7Var2;
                        } else {
                            if (qr7Var == null) {
                                qr7Var = new qr7(new fl7[16]);
                            }
                            if (fl7VarE != null) {
                                qr7Var.b(fl7VarE);
                                fl7VarE = null;
                            }
                            qr7Var.b(fl7Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            fl7VarE = m1f.e(qr7Var);
        }
    }

    public final void b(vh1 vh1Var, long j, kz7 kz7Var, h94 h94Var, df5 df5Var) {
        h94 h94Var2 = this.b;
        this.b = h94Var;
        ig6 ig6Var = kz7Var.C1.N1;
        t10 t10Var = this.a.b;
        jz3 jz3VarF = t10Var.F();
        ig6 ig6VarH = t10Var.H();
        vh1 vh1VarB = t10Var.B();
        long jL = t10Var.L();
        df5 df5Var2 = (df5) t10Var.b;
        t10Var.X(kz7Var);
        t10Var.Z(ig6Var);
        t10Var.W(vh1Var);
        t10Var.a0(j);
        t10Var.b = df5Var;
        vh1Var.i();
        try {
            h94Var.w0(this);
            vh1Var.o();
            t10Var.X(jz3VarF);
            t10Var.Z(ig6VarH);
            t10Var.W(vh1VarB);
            t10Var.a0(jL);
            t10Var.b = df5Var2;
            this.b = h94Var2;
        } catch (Throwable th) {
            vh1Var.o();
            t10Var.X(jz3VarF);
            t10Var.Z(ig6VarH);
            t10Var.W(vh1VarB);
            t10Var.a0(jL);
            t10Var.b = df5Var2;
            throw th;
        }
    }

    @Override // defpackage.jz3
    public final float c() {
        return this.a.c();
    }

    @Override // defpackage.i94
    public final void c0(v9b v9bVar, float f, long j, j94 j94Var) {
        this.a.c0(v9bVar, f, j, j94Var);
    }

    @Override // defpackage.jz3
    public final float d0() {
        return this.a.d0();
    }

    @Override // defpackage.i94
    public final long f() {
        return this.a.f();
    }

    @Override // defpackage.i94
    public final ig6 getLayoutDirection() {
        return this.a.a.b;
    }

    @Override // defpackage.i94
    public final void h(go goVar, m01 m01Var, float f, j94 j94Var, int i) {
        this.a.h(goVar, m01Var, f, j94Var, i);
    }

    @Override // defpackage.i94
    public final void h0(m01 m01Var, long j, long j2, long j3, float f, j94 j94Var) {
        this.a.h0(m01Var, j, j2, j3, f, j94Var);
    }

    @Override // defpackage.i94
    public final void i(go goVar, long j, float f, j94 j94Var) {
        this.a.i(goVar, j, f, j94Var);
    }

    @Override // defpackage.i94
    public final void j0(long j, long j2, long j3, long j4, j94 j94Var) {
        this.a.j0(j, j2, j3, j4, j94Var);
    }

    @Override // defpackage.jz3
    public final float k0(float f) {
        return this.a.c() * f;
    }

    @Override // defpackage.i94
    public final t10 p0() {
        return this.a.b;
    }

    @Override // defpackage.i94
    public final void q(long j, df5 df5Var, Function1 function1) {
        df5Var.f(this, getLayoutDirection(), j, new cr(8, this, this.b, function1));
    }

    @Override // defpackage.jz3
    public final long s(float f) {
        return this.a.s(f);
    }

    @Override // defpackage.jz3
    public final long t(long j) {
        return this.a.t(j);
    }

    @Override // defpackage.i94
    public final void x0(bn bnVar, long j, long j2, long j3, float f, cu0 cu0Var, int i) {
        this.a.x0(bnVar, j, j2, j3, f, cu0Var, i);
    }

    @Override // defpackage.i94
    public final void y(long j, float f, float f2, long j2, long j3, float f3, j94 j94Var) {
        this.a.y(j, f, f2, j2, j3, f3, j94Var);
    }

    @Override // defpackage.jz3
    public final int z0(float f) {
        return this.a.z0(f);
    }
}
