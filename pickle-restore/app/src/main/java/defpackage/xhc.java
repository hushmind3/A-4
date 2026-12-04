package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xhc extends i0 {
    public m0 a = zhc.U0;
    public q0 b;

    public xhc(int i, int i2, int i3, int i4) {
        a0 a0VarE;
        b0 b0Var = new b0(3);
        b0Var.d(g0.E(i));
        if (i3 == 0) {
            if (i4 != 0) {
                in3.n("inconsistent k values");
                throw null;
            }
            b0Var.d(zhc.V0);
            a0VarE = g0.E(i2);
        } else {
            if (i3 <= i2 || i4 <= i3) {
                in3.n("inconsistent k values");
                throw null;
            }
            b0Var.d(zhc.W0);
            b0 b0Var2 = new b0(3);
            b0Var2.d(g0.E(i2));
            b0Var2.d(g0.E(i3));
            b0Var2.d(g0.E(i4));
            sj3 sj3Var = new sj3(b0Var2, 0);
            sj3Var.d = -1;
            a0VarE = sj3Var;
        }
        b0Var.d(a0VarE);
        sj3 sj3Var2 = new sj3(b0Var, 0);
        sj3Var2.d = -1;
        this.b = sj3Var2;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return new sj3(this.a, this.b);
    }
}
