package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 extends q0 implements o0 {
    public static final v b = new v(4, n0.class);
    public static final byte[] c = new byte[0];
    public final byte[] a;

    public n0(byte[] bArr) {
        if (bArr != null) {
            this.a = bArr;
        } else {
            mn5.u("'string' cannot be null");
            throw null;
        }
    }

    public static n0 v(Object obj) {
        if (obj == null || (obj instanceof n0)) {
            return (n0) obj;
        }
        if (obj instanceof a0) {
            q0 q0VarC = ((a0) obj).c();
            if (q0VarC instanceof n0) {
                return (n0) q0VarC;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (n0) b.b((byte[]) obj);
            } catch (IOException e) {
                throw v4f.b("failed to construct OCTET STRING from byte[]", e);
            }
        }
        in3.n("illegal object in getInstance: ".concat(obj.getClass().getName()));
        return null;
    }

    @Override // defpackage.o0
    public final InputStream a() {
        return new ByteArrayInputStream(this.a);
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return o2d.l(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (q0Var instanceof n0) {
            return Arrays.equals(this.a, ((n0) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public q0 t() {
        return new nj3(this.a);
    }

    public final String toString() {
        nj5 nj5Var = lj5.a;
        byte[] bArr = this.a;
        return "#".concat(a4b.a(lj5.b(bArr, bArr.length)));
    }

    @Override // defpackage.q0
    public q0 u() {
        return new nj3(this.a);
    }

    @Override // defpackage.hs5
    public final q0 i() {
        return this;
    }
}
