package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yp3 implements xs4 {
    public final vl3 b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[4096];

    static {
        qe7.a("media3.extractor");
    }

    public yp3(vl3 vl3Var, long j, long j2) {
        this.b = vl3Var;
        this.d = j;
        this.c = j2;
    }

    @Override // defpackage.xs4
    public final void B(byte[] bArr, int i, int i2) {
        i(bArr, i, i2, false);
    }

    public final void a(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, m1c.g(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int b(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.b.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        in3.l();
        return 0;
    }

    public final void c(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // defpackage.xs4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.g;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, iMin);
            c(iMin);
        }
        int iB = iMin;
        while (iB < i2 && iB != -1) {
            iB = b(bArr, i, i2, iB, z);
        }
        if (iB != -1) {
            this.d += (long) iB;
        }
        return iB != -1;
    }

    @Override // defpackage.xs4
    public final long getLength() {
        return this.c;
    }

    @Override // defpackage.xs4
    public final long getPosition() {
        return this.d;
    }

    @Override // defpackage.xs4
    public final boolean h(int i, boolean z) {
        int iMin = Math.min(this.g, i);
        c(iMin);
        int iB = iMin;
        while (iB < i && iB != -1) {
            byte[] bArr = this.a;
            iB = b(bArr, -iB, Math.min(i, bArr.length + iB), iB, z);
        }
        if (iB != -1) {
            this.d += (long) iB;
        }
        return iB != -1;
    }

    @Override // defpackage.xs4
    public final boolean i(byte[] bArr, int i, int i2, boolean z) {
        if (!x(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.xs4
    public final long j() {
        return this.d + ((long) this.f);
    }

    @Override // defpackage.xs4
    public final void k(int i) {
        x(i, false);
    }

    @Override // defpackage.xs4
    public final int m(int i) throws EOFException, InterruptedIOException {
        yp3 yp3Var;
        int iMin = Math.min(this.g, i);
        c(iMin);
        if (iMin == 0) {
            byte[] bArr = this.a;
            yp3Var = this;
            iMin = yp3Var.b(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            yp3Var = this;
        }
        if (iMin != -1) {
            yp3Var.d += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.xs4
    public final int q(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        yp3 yp3Var;
        int iMin;
        a(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            yp3Var = this;
            iMin = yp3Var.b(this.e, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            yp3Var.g += iMin;
        } else {
            yp3Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(yp3Var.e, yp3Var.f, bArr, i, iMin);
        yp3Var.f += iMin;
        return iMin;
    }

    @Override // defpackage.vl3
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        yp3 yp3Var;
        int i3 = this.g;
        int iB = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, iMin);
            c(iMin);
            iB = iMin;
        }
        if (iB == 0) {
            yp3Var = this;
            iB = yp3Var.b(bArr, i, i2, 0, true);
        } else {
            yp3Var = this;
        }
        if (iB != -1) {
            yp3Var.d += (long) iB;
        }
        return iB;
    }

    @Override // defpackage.xs4
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        d(bArr, i, i2, false);
    }

    @Override // defpackage.xs4
    public final void t() {
        this.f = 0;
    }

    @Override // defpackage.xs4
    public final void u(int i) {
        h(i, false);
    }

    @Override // defpackage.xs4
    public final boolean x(int i, boolean z) {
        a(i);
        int iB = this.g - this.f;
        while (iB < i) {
            yp3 yp3Var = this;
            int i2 = i;
            boolean z2 = z;
            iB = yp3Var.b(this.e, this.f, i2, iB, z2);
            if (iB == -1) {
                return false;
            }
            yp3Var.g = yp3Var.f + iB;
            this = yp3Var;
            i = i2;
            z = z2;
        }
        this.f += i;
        return true;
    }
}
