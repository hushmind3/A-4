package defpackage;

import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class f77 extends l implements Destroyable {
    public final byte[] X;
    public final int Y;
    public volatile boolean Z;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;
    public final byte[] g;

    public f77(e77 e77Var, byte[] bArr, g77 g77Var) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        super((Object) e77Var, true);
        d77 d77VarC = d77.c(e77Var);
        if (bArr.length != 64 && bArr.length != d77VarC.h + d77VarC.g + 64) {
            in3.n("'encoding' has invalid length");
            throw null;
        }
        if (bArr.length == 64) {
            byte[][] bArrB = d77VarC.b(o2d.k(bArr, 0, 32), o2d.k(bArr, 32, bArr.length));
            this.c = bArrB[2];
            this.d = bArrB[3];
            this.e = bArrB[4];
            bArr2 = bArrB[0];
            this.f = bArr2;
            bArr4 = bArrB[1];
            this.g = bArr4;
            bArr3 = bArrB[5];
            this.X = bArr3;
        } else {
            int i = d77VarC.h;
            int i2 = d77VarC.g;
            this.c = o2d.k(bArr, 0, i);
            int i3 = d77VarC.h;
            byte[] bArrK = o2d.k(bArr, i3, (i3 + i2) - 32);
            this.f = bArrK;
            int i4 = (i2 - 32) + i3;
            int i5 = i4 + 32;
            byte[] bArrK2 = o2d.k(bArr, i4, i5);
            this.g = bArrK2;
            int i6 = i4 + 64;
            this.d = o2d.k(bArr, i5, i6);
            this.e = o2d.k(bArr, i6, i4 + 96);
            this.X = null;
            bArr2 = bArrK;
            bArr3 = null;
            bArr4 = bArrK2;
        }
        d();
        if (g77Var == null || (o2d.j(bArr2, g77Var.c) && o2d.j(bArr4, g77Var.d))) {
            this.Y = bArr3 != null ? 0 : 2;
        } else {
            in3.n("passed in public key does not match private values");
            throw null;
        }
    }

    public final byte[] c(byte[] bArr) {
        byte[] bArrD = o2d.d(bArr);
        if (!this.Z) {
            return bArrD;
        }
        in3.j("key destroyed");
        return null;
    }

    public final void d() {
        d77 d77VarC = d77.c((e77) this.b);
        byte[] encoded = getEncoded();
        int i = d77VarC.b;
        int i2 = i * 384;
        int i3 = i * 768;
        if (i3 + 96 != encoded.length) {
            in3.n("'encoding' has invalid length");
            return;
        }
        byte[] bArr = new byte[32];
        d77.e(i2, i2 + 32, 0, encoded, bArr);
        if (o2d.i(32, i3 + 32, bArr, encoded)) {
            return;
        }
        in3.n("'encoding' fails hash check");
    }

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        if (!this.Z) {
            this.Z = true;
            o2d.c(this.c);
            o2d.c(this.d);
            o2d.c(this.e);
            o2d.c(this.f);
            o2d.c(this.g);
            o2d.c(this.X);
        }
    }

    public final byte[] getEncoded() {
        return c(o2d.h(new byte[][]{this.c, this.f, this.g, this.d, this.e}));
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.Z;
    }

    public f77(e77 e77Var, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        super((Object) e77Var, true);
        this.c = o2d.d(bArr);
        this.d = o2d.d(bArr2);
        this.e = o2d.d(bArr3);
        this.f = o2d.d(bArr4);
        this.g = o2d.d(bArr5);
        this.X = o2d.d(bArr6);
        this.Y = 0;
        d();
    }
}
