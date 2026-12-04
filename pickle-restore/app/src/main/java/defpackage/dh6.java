package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dh6 implements f6b, dd7 {
    public final /* synthetic */ gh6 a;
    public final /* synthetic */ mh6 b;

    public dh6(mh6 mh6Var) {
        this.b = mh6Var;
        this.a = mh6Var.X;
    }

    @Override // defpackage.jz3
    public final float A(long j) {
        return this.a.A(j);
    }

    @Override // defpackage.jz3
    public final long E0(long j) {
        return this.a.E0(j);
    }

    @Override // defpackage.jz3
    public final float H0(long j) {
        return this.a.H0(j);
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

    @Override // defpackage.jz3
    public final float c() {
        return this.a.b;
    }

    @Override // defpackage.jz3
    public final float d0() {
        return this.a.c;
    }

    @Override // defpackage.o16
    public final boolean f0() {
        return this.a.f0();
    }

    @Override // defpackage.o16
    public final ig6 getLayoutDirection() {
        return this.a.a;
    }

    @Override // defpackage.jz3
    public final float k0(float f) {
        return this.a.c() * f;
    }

    @Override // defpackage.f6b
    public final List p(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        mh6 mh6Var = this.b;
        yg6 yg6Var = mh6Var.a;
        dr7 dr7Var = mh6Var.g;
        yg6 yg6Var2 = (yg6) dr7Var.g(obj);
        if (yg6Var2 != null && ((qr7) ((rq7) yg6Var.p()).b).j(yg6Var2) < mh6Var.d) {
            return yg6Var2.n();
        }
        dr7 dr7Var2 = mh6Var.z1;
        dr7 dr7Var3 = mh6Var.Z;
        qr7 qr7Var = mh6Var.A1;
        if (qr7Var.c < mh6Var.e) {
            gu5.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        yg6 yg6Var3 = (yg6) dr7Var.g(obj);
        int i = qr7Var.c;
        int i2 = mh6Var.e;
        if (i == i2) {
            qr7Var.b(obj);
        } else {
            Object[] objArr = qr7Var.a;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        mh6Var.e++;
        boolean zB = dr7Var3.b(obj);
        if (zB || yg6Var3 != null) {
            if (!zB && yg6Var3 != null) {
                mh6Var.k(((qr7) ((rq7) yg6Var.p()).b).j(yg6Var3), ((qr7) ((rq7) yg6Var.p()).b).c);
                mh6Var.C1++;
                dr7Var.k(obj);
                dr7Var3.m(obj, yg6Var3);
                dr7Var2.m(obj, mh6Var.e(obj));
                if (yg6Var.I()) {
                    mh6Var.h();
                }
            }
            yg6 yg6Var4 = (yg6) dr7Var3.g(obj);
            eh6 eh6Var = yg6Var4 != null ? (eh6) mh6Var.f.g(yg6Var4) : null;
            if (eh6Var != null && eh6Var.d) {
                mh6Var.n(yg6Var4, obj, false, q75Var);
            }
            if ((eh6Var != null ? eh6Var.f : null) != null) {
                mh6Var.c(eh6Var, true);
            }
        } else {
            mh6Var.l(obj, q75Var, false);
            dr7Var2.m(obj, mh6Var.e(obj));
        }
        yg6 yg6Var5 = (yg6) dr7Var3.g(obj);
        if (yg6Var5 == null) {
            return vj4.a;
        }
        List listN0 = yg6Var5.U1.p.n0();
        rq7 rq7Var = (rq7) listN0;
        int i3 = ((qr7) rq7Var.b).c;
        for (int i4 = 0; i4 < i3; i4++) {
            ((ad7) rq7Var.get(i4)).f.b = true;
        }
        return listN0;
    }

    @Override // defpackage.jz3
    public final long s(float f) {
        return this.a.s(f);
    }

    @Override // defpackage.jz3
    public final long t(long j) {
        return this.a.t(j);
    }

    @Override // defpackage.dd7
    public final cd7 u0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        return this.a.u0(i, i2, map, function1, function2);
    }

    @Override // defpackage.dd7
    public final cd7 w(int i, int i2, Map map, Function1 function1) {
        return this.a.u0(i, i2, map, null, function1);
    }

    @Override // defpackage.jz3
    public final int z0(float f) {
        return this.a.z0(f);
    }
}
