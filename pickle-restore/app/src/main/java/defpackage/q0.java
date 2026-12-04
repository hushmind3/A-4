package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q0 extends i0 {
    public static q0 s(byte[] bArr) throws IOException {
        e0 e0Var = new e0(new ByteArrayInputStream(bArr), Math.max(0, zw8.a(64, "org.bouncycastle.asn1.max_cons_depth")), bArr.length, false, new byte[16]);
        try {
            q0 q0VarF = e0Var.f();
            if (e0Var.available() == 0) {
                return q0VarF;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException e) {
            throw v4f.d("cannot recognise object in stream", e);
        }
    }

    @Override // defpackage.i0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && l(((a0) obj).c());
    }

    @Override // defpackage.i0
    public abstract int hashCode();

    public abstract boolean l(q0 q0Var);

    public abstract void n(zl3 zl3Var, boolean z);

    public abstract boolean o();

    public final void p(OutputStream outputStream) {
        new pj3(outputStream, 4).V(this);
    }

    public abstract int q(boolean z);

    public final boolean r(q0 q0Var) {
        return this == q0Var || l(q0Var);
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return this;
    }

    public q0 t() {
        return this;
    }

    public q0 u() {
        return this;
    }
}
