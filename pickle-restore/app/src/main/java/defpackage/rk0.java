package defpackage;

import com.google.crypto.tink.shaded.protobuf.n;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class rk0 extends il7 {
    public qk0 b;
    public yy2 c;

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // defpackage.il7
    public final fl7 f() {
        return new qk0(this);
    }

    @Override // defpackage.il7
    public final void h(fl7 fl7Var) {
    }

    public final int hashCode() {
        return 234;
    }

    public final Object i(mc3 mc3Var) {
        yy2 yy2VarB = this.c;
        if (yy2VarB == null) {
            yy2VarB = n.b();
            this.c = yy2VarB;
            qk0 qk0Var = this.b;
            if (qk0Var != null && qk0Var.B1) {
                qk0Var.C1 = s0f.e(qk0Var, new o1(8, qk0Var, qk0Var.D1));
            }
        }
        Object objW = yy2VarB.w(mc3Var);
        return objW == af3.a ? objW : kxb.a;
    }
}
