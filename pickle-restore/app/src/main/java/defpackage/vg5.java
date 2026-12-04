package defpackage;

import org.bouncycastle.crypto.DataLengthException;

/* JADX INFO: loaded from: classes2.dex */
public final class vg5 {
    public static final byte[] c = a4b.b("HPKE-v1");
    public final dh1 a;
    public final int b;

    public vg5(short s) {
        sr4 ym9Var;
        if (s == 1) {
            ym9Var = new ym9();
        } else if (s == 2) {
            ym9Var = new zm9();
        } else {
            if (s != 3) {
                in3.n("invalid kdf id");
                throw null;
            }
            ym9Var = new bn9();
        }
        dh1 dh1Var = new dh1();
        int iE = ym9Var.e();
        wg5 wg5Var = new wg5();
        wg5Var.a = ym9Var;
        int iF = ym9Var.f();
        wg5Var.b = iF;
        wg5Var.c = iE;
        wg5Var.f = new byte[iE];
        wg5Var.g = new byte[iE + iF];
        dh1Var.c = wg5Var;
        dh1Var.a = ym9Var.f();
        this.a = dh1Var;
        this.b = ym9Var.f();
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, int i) {
        if (i > 65536) {
            in3.n("Expand length cannot be larger than 2^16");
            return null;
        }
        byte[] bArr4 = new byte[2];
        r1f.k((short) i, bArr4, 0);
        byte[] bArrE = o2d.e(o2d.g(bArr4, c, bArr2, a4b.b(str)), bArr3);
        byte[] bArrD = o2d.d(bArr);
        byte[] bArrD2 = bArrE == null ? new byte[0] : o2d.d(bArrE);
        dh1 dh1Var = this.a;
        wg5 wg5Var = (wg5) dh1Var.c;
        byte[] bArrD3 = o2d.d(bArrD);
        wg5Var.b(new vb6(bArrD3, bArrD3.length));
        dh1Var.d = o2d.d(bArrD2);
        dh1Var.b = 0;
        int i2 = dh1Var.a;
        dh1Var.e = new byte[i2];
        byte[] bArr5 = new byte[i];
        if (i > i2 * 255) {
            throw new DataLengthException("HKDF may only be used for 255 * HashLen bytes of output");
        }
        if (0 % i2 == 0) {
            dh1Var.b();
        }
        int i3 = dh1Var.b % i2;
        int iMin = Math.min(i2 - i3, i);
        System.arraycopy((byte[]) dh1Var.e, i3, bArr5, 0, iMin);
        dh1Var.b += iMin;
        int i4 = i - iMin;
        while (i4 > 0) {
            dh1Var.b();
            int iMin2 = Math.min(i2, i4);
            System.arraycopy((byte[]) dh1Var.e, 0, bArr5, iMin, iMin2);
            dh1Var.b += iMin2;
            i4 -= iMin2;
            iMin += iMin2;
        }
        return bArr5;
    }

    public final byte[] b(String str, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            bArr = new byte[this.b];
        }
        byte[] bArrG = o2d.g(c, bArr2, a4b.b(str), bArr3);
        dh1 dh1Var = this.a;
        int i = dh1Var.a;
        wg5 wg5Var = (wg5) dh1Var.c;
        wg5Var.b(new vb6(bArr, bArr.length));
        wg5Var.c(bArrG, 0, bArrG.length);
        byte[] bArr4 = new byte[i];
        wg5Var.a(bArr4);
        return bArr4;
    }
}
