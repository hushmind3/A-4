package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends q0 {
    public final ij3 a;

    public j0(ij3 ij3Var) {
        this.a = ij3Var;
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return ~o2d.l(this.a.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (q0Var instanceof j0) {
            return this.a.l(((j0) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public final void n(zl3 zl3Var, boolean z) throws IOException {
        zl3Var.T(7, z);
        zl3Var.P(25, false, this.a.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        return this.a.q(z);
    }

    @Override // defpackage.q0
    public final q0 t() {
        return this;
    }

    @Override // defpackage.q0
    public final q0 u() {
        return this;
    }
}
