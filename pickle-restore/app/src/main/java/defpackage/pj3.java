package defpackage;

import java.io.IOException;
import org.bouncycastle.asn1.DEREncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class pj3 extends jk3 {
    @Override // defpackage.jk3, defpackage.zl3
    public final void O(a0[] a0VarArr) throws IOException {
        for (a0 a0Var : a0VarArr) {
            try {
                a0Var.c().t().n(this, true);
            } catch (DEREncodingException e) {
                throw v4f.d(e.getMessage(), e);
            }
        }
    }

    @Override // defpackage.jk3, defpackage.zl3
    public final void V(q0 q0Var) throws IOException {
        try {
            q0Var.t().n(this, true);
        } catch (DEREncodingException e) {
            throw v4f.d(e.getMessage(), e);
        }
    }

    @Override // defpackage.jk3, defpackage.zl3
    public final void W(q0[] q0VarArr) throws IOException {
        for (q0 q0Var : q0VarArr) {
            try {
                q0Var.t().n(this, true);
            } catch (DEREncodingException e) {
                throw v4f.d(e.getMessage(), e);
            }
        }
    }

    @Override // defpackage.zl3
    public final pj3 v() {
        return this;
    }
}
