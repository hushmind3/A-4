package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class f11 implements w11, v11, Cloneable, ByteChannel {
    public x8a a;
    public long b;

    public final void A0(long j) {
        boolean z;
        if (j == 0) {
            z0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                G0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = e.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > e.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        x8a x8aVarR0 = r0(i);
        byte[] bArr2 = x8aVarR0.a;
        int i2 = x8aVarR0.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = e.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        x8aVarR0.c += i;
        this.b += (long) i;
    }

    public final long B(long j, j41 j41Var) {
        j41Var.getClass();
        long j2 = 0;
        if (j < 0) {
            in3.m(qz3.h(j, "fromIndex < 0: "));
            return 0L;
        }
        x8a x8aVar = this.a;
        if (x8aVar == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                x8aVar = x8aVar.g;
                x8aVar.getClass();
                j3 -= (long) (x8aVar.c - x8aVar.b);
            }
            if (j41Var.d() == 2) {
                byte bI = j41Var.i(0);
                byte bI2 = j41Var.i(1);
                while (j3 < this.b) {
                    byte[] bArr = x8aVar.a;
                    int i = x8aVar.c;
                    for (int i2 = (int) ((((long) x8aVar.b) + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bI || b == bI2) {
                            return ((long) (i2 - x8aVar.b)) + j3;
                        }
                    }
                    j3 += (long) (x8aVar.c - x8aVar.b);
                    x8aVar = x8aVar.f;
                    x8aVar.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrH = j41Var.h();
                while (j3 < this.b) {
                    byte[] bArr2 = x8aVar.a;
                    int i3 = x8aVar.c;
                    for (int i4 = (int) ((((long) x8aVar.b) + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrH) {
                            if (b2 == b3) {
                                return ((long) (i4 - x8aVar.b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (x8aVar.c - x8aVar.b);
                    x8aVar = x8aVar.f;
                    x8aVar.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (x8aVar.c - x8aVar.b)) + j2;
            if (j4 > j) {
                break;
            }
            x8aVar = x8aVar.f;
            x8aVar.getClass();
            j2 = j4;
        }
        if (j41Var.d() == 2) {
            byte bI3 = j41Var.i(0);
            byte bI4 = j41Var.i(1);
            while (j2 < this.b) {
                byte[] bArr3 = x8aVar.a;
                int i5 = x8aVar.c;
                for (int i6 = (int) ((((long) x8aVar.b) + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bI3 || b4 == bI4) {
                        return ((long) (i6 - x8aVar.b)) + j2;
                    }
                }
                j2 += (long) (x8aVar.c - x8aVar.b);
                x8aVar = x8aVar.f;
                x8aVar.getClass();
                j = j2;
            }
        } else {
            byte[] bArrH2 = j41Var.h();
            while (j2 < this.b) {
                byte[] bArr4 = x8aVar.a;
                int i7 = x8aVar.c;
                for (int i8 = (int) ((((long) x8aVar.b) + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrH2) {
                        if (b5 == b6) {
                            return ((long) (i8 - x8aVar.b)) + j2;
                        }
                    }
                }
                j2 += (long) (x8aVar.c - x8aVar.b);
                x8aVar = x8aVar.f;
                x8aVar.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    public final void B0(long j) {
        if (j == 0) {
            z0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        x8a x8aVarR0 = r0(i);
        byte[] bArr = x8aVarR0.a;
        int i2 = x8aVarR0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = e.a[(int) (15 & j)];
            j >>>= 4;
        }
        x8aVarR0.c += i;
        this.b += (long) i;
    }

    public final boolean C(int i, long j, j41 j41Var) {
        j41Var.getClass();
        if (i >= 0 && j >= 0 && ((long) i) + j <= this.b && i <= j41Var.d()) {
            return i == 0 || e.a(this, j41Var, j, j + 1, i) != -1;
        }
        return false;
    }

    public final void C0(int i) {
        x8a x8aVarR0 = r0(4);
        byte[] bArr = x8aVarR0.a;
        int i2 = x8aVarR0.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        x8aVarR0.c = i2 + 4;
        this.b += 4;
    }

    public final void D(d11 d11Var) {
        d11Var.getClass();
        byte[] bArr = e.a;
        if (d11Var.a != null) {
            in3.j("already attached to a buffer");
        } else {
            d11Var.a = this;
            d11Var.b = true;
        }
    }

    public final void D0(int i) {
        x8a x8aVarR0 = r0(2);
        byte[] bArr = x8aVarR0.a;
        int i2 = x8aVarR0.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        x8aVarR0.c = i2 + 2;
        this.b += 2;
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 E(byte[] bArr, int i) {
        write(bArr, 0, i);
        return this;
    }

    public final void E0(OutputStream outputStream, long j) throws IOException {
        outputStream.getClass();
        v5f.c(this.b, 0L, j);
        x8a x8aVar = this.a;
        long j2 = j;
        while (j2 > 0) {
            x8aVar.getClass();
            int iMin = (int) Math.min(j2, x8aVar.c - x8aVar.b);
            outputStream.write(x8aVar.a, x8aVar.b, iMin);
            int i = x8aVar.b + iMin;
            x8aVar.b = i;
            long j3 = iMin;
            this.b -= j3;
            j2 -= j3;
            if (i == x8aVar.c) {
                x8a x8aVarA = x8aVar.a();
                this.a = x8aVarA;
                c9a.a(x8aVar);
                x8aVar = x8aVarA;
            }
        }
    }

    @Override // defpackage.w11
    public final long F(v11 v11Var) {
        long j = this.b;
        if (j > 0) {
            v11Var.i0(this, j);
        }
        return j;
    }

    public final void F0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            in3.m(by8.j(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            in3.m(xf6.h("endIndex < beginIndex: ", i2, i, " < "));
            return;
        }
        if (i2 > str.length()) {
            in3.g(str.length(), qz3.m(i2, "endIndex > string.length: ", " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                x8a x8aVarR0 = r0(1);
                byte[] bArr = x8aVarR0.a;
                int i3 = x8aVarR0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = x8aVarR0.c;
                int i6 = (i3 + i) - i5;
                x8aVarR0.c = i5 + i6;
                this.b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    x8a x8aVarR1 = r0(2);
                    byte[] bArr2 = x8aVarR1.a;
                    int i7 = x8aVarR1.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    x8aVarR1.c = i7 + 2;
                    this.b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    x8a x8aVarR2 = r0(3);
                    byte[] bArr3 = x8aVarR2.a;
                    int i8 = x8aVarR2.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    x8aVarR2.c = i8 + 3;
                    this.b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        z0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        x8a x8aVarR3 = r0(4);
                        byte[] bArr4 = x8aVarR3.a;
                        int i11 = x8aVarR3.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        x8aVarR3.c = i11 + 4;
                        this.b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void G0(String str) {
        str.getClass();
        F0(0, str.length(), str);
    }

    @Override // defpackage.owa
    public final long H(f11 f11Var, long j) {
        f11Var.getClass();
        if (j < 0) {
            in3.m(qz3.h(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        f11Var.i0(this, j);
        return j;
    }

    public final void H0(int i) {
        if (i < 128) {
            z0(i);
            return;
        }
        if (i < 2048) {
            x8a x8aVarR0 = r0(2);
            byte[] bArr = x8aVarR0.a;
            int i2 = x8aVarR0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            x8aVarR0.c = i2 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            z0(63);
            return;
        }
        if (i < 65536) {
            x8a x8aVarR1 = r0(3);
            byte[] bArr2 = x8aVarR1.a;
            int i3 = x8aVarR1.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            x8aVarR1.c = i3 + 3;
            this.b += 3;
            return;
        }
        if (i > 1114111) {
            in3.n("Unexpected code point: 0x".concat(v5f.i(i)));
            return;
        }
        x8a x8aVarR2 = r0(4);
        byte[] bArr3 = x8aVarR2.a;
        int i4 = x8aVarR2.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        x8aVarR2.c = i4 + 4;
        this.b += 4;
    }

    @Override // defpackage.w11
    public final long I(long j, j41 j41Var) {
        j41Var.getClass();
        byte[] bArr = e.a;
        return e.a(this, j41Var, 0L, j, j41Var.d());
    }

    public final byte[] J(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            in3.m(qz3.h(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            in3.l();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    public final short K() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 L(String str) {
        G0(str);
        return this;
    }

    public final String N(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            in3.m(qz3.h(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            in3.l();
            return null;
        }
        if (j == 0) {
            return "";
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        int i = x8aVar.b;
        if (((long) i) + j > x8aVar.c) {
            return new String(J(j), charset);
        }
        int i2 = (int) j;
        String str = new String(x8aVar.a, i, i2, charset);
        int i3 = x8aVar.b + i2;
        x8aVar.b = i3;
        this.b -= j;
        if (i3 == x8aVar.c) {
            this.a = x8aVar.a();
            c9a.a(x8aVar);
        }
        return str;
    }

    @Override // defpackage.w11
    public final String P(Charset charset) {
        charset.getClass();
        return N(this.b, charset);
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 R(long j) {
        B0(j);
        return this;
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 V(int i, int i2, String str) {
        F0(i, i2, str);
        return this;
    }

    @Override // defpackage.w11
    public final boolean W(long j) {
        return this.b >= j;
    }

    @Override // defpackage.w11
    public final String Z() {
        return x(Long.MAX_VALUE);
    }

    public final String c0() {
        return N(this.b, rp1.a);
    }

    public final Object clone() {
        return s();
    }

    @Override // defpackage.owa
    public final jnb d() {
        return jnb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f11)) {
            return false;
        }
        long j = this.b;
        f11 f11Var = (f11) obj;
        if (j != f11Var.b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        x8a x8aVar2 = f11Var.a;
        x8aVar2.getClass();
        int i = x8aVar.b;
        int i2 = x8aVar2.b;
        long j2 = 0;
        while (j2 < this.b) {
            long jMin = Math.min(x8aVar.c - i, x8aVar2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (x8aVar.a[i] != x8aVar2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == x8aVar.c) {
                x8aVar = x8aVar.f;
                x8aVar.getClass();
                i = x8aVar.b;
            }
            if (i2 == x8aVar2.c) {
                x8aVar2 = x8aVar2.f;
                x8aVar2.getClass();
                i2 = x8aVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final int f0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            in3.l();
            return 0;
        }
        byte bU = u(0L);
        if ((bU & 128) == 0) {
            i = bU & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bU & 224) == 192) {
            i = bU & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bU & 240) == 224) {
            i = bU & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bU & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bU & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.b < j) {
            StringBuilder sbM = qz3.m(i2, "size < ", ": ");
            sbM.append(this.b);
            sbM.append(" (to read code point prefixed 0x");
            sbM.append(v5f.h(bU));
            sbM.append(')');
            throw new EOFException(sbM.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bU2 = u(j2);
            if ((bU2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bU2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public final j41 g0() {
        long j = this.b;
        if (j <= 2147483647L) {
            return n0((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    public final void h() throws EOFException {
        skip(this.b);
    }

    public final int hashCode() {
        x8a x8aVar = this.a;
        if (x8aVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = x8aVar.c;
            for (int i3 = x8aVar.b; i3 < i2; i3++) {
                i = (i * 31) + x8aVar.a[i3];
            }
            x8aVar = x8aVar.f;
            x8aVar.getClass();
        } while (x8aVar != this.a);
        return i;
    }

    public final long i() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        x8a x8aVar2 = x8aVar.g;
        x8aVar2.getClass();
        int i = x8aVar2.c;
        return (i >= 8192 || !x8aVar2.e) ? j : j - ((long) (i - x8aVar2.b));
    }

    @Override // defpackage.pna
    public final void i0(f11 f11Var, long j) {
        x8a x8aVarB;
        f11Var.getClass();
        if (f11Var == this) {
            in3.n("source == this");
            return;
        }
        v5f.c(f11Var.b, 0L, j);
        while (j > 0) {
            x8a x8aVar = f11Var.a;
            x8aVar.getClass();
            int i = x8aVar.c;
            x8a x8aVar2 = f11Var.a;
            x8aVar2.getClass();
            long j2 = i - x8aVar2.b;
            int i2 = 0;
            if (j < j2) {
                x8a x8aVar3 = this.a;
                x8a x8aVar4 = x8aVar3 != null ? x8aVar3.g : null;
                if (x8aVar4 != null && x8aVar4.e) {
                    if ((((long) x8aVar4.c) + j) - ((long) (x8aVar4.d ? 0 : x8aVar4.b)) <= 8192) {
                        x8a x8aVar5 = f11Var.a;
                        x8aVar5.getClass();
                        x8aVar5.d(x8aVar4, (int) j);
                        f11Var.b -= j;
                        this.b += j;
                        return;
                    }
                }
                x8a x8aVar6 = f11Var.a;
                x8aVar6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > x8aVar6.c - x8aVar6.b) {
                    in3.n("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    x8aVarB = x8aVar6.c();
                } else {
                    x8aVarB = c9a.b();
                    byte[] bArr = x8aVar6.a;
                    byte[] bArr2 = x8aVarB.a;
                    int i4 = x8aVar6.b;
                    g40.p(0, i4, i4 + i3, bArr, bArr2);
                }
                x8aVarB.c = x8aVarB.b + i3;
                x8aVar6.b += i3;
                x8a x8aVar7 = x8aVar6.g;
                x8aVar7.getClass();
                x8aVar7.b(x8aVarB);
                f11Var.a = x8aVarB;
            }
            x8a x8aVar8 = f11Var.a;
            x8aVar8.getClass();
            long j3 = x8aVar8.c - x8aVar8.b;
            f11Var.a = x8aVar8.a();
            x8a x8aVar9 = this.a;
            if (x8aVar9 == null) {
                this.a = x8aVar8;
                x8aVar8.g = x8aVar8;
                x8aVar8.f = x8aVar8;
            } else {
                x8a x8aVar10 = x8aVar9.g;
                x8aVar10.getClass();
                x8aVar10.b(x8aVar8);
                x8a x8aVar11 = x8aVar8.g;
                if (x8aVar11 == x8aVar8) {
                    in3.j("cannot compact");
                    return;
                }
                x8aVar11.getClass();
                if (x8aVar11.e) {
                    int i5 = x8aVar8.c - x8aVar8.b;
                    x8a x8aVar12 = x8aVar8.g;
                    x8aVar12.getClass();
                    int i6 = 8192 - x8aVar12.c;
                    x8a x8aVar13 = x8aVar8.g;
                    x8aVar13.getClass();
                    if (!x8aVar13.d) {
                        x8a x8aVar14 = x8aVar8.g;
                        x8aVar14.getClass();
                        i2 = x8aVar14.b;
                    }
                    if (i5 <= i6 + i2) {
                        x8a x8aVar15 = x8aVar8.g;
                        x8aVar15.getClass();
                        x8aVar8.d(x8aVar15, i5);
                        x8aVar8.a();
                        c9a.a(x8aVar8);
                    }
                }
            }
            f11Var.b -= j3;
            this.b += j3;
            j -= j3;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.w11
    public final j41 j(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            in3.m(qz3.h(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            in3.l();
            return null;
        }
        if (j < 4096) {
            return new j41(J(j));
        }
        j41 j41VarN0 = n0((int) j);
        skip(j);
        return j41VarN0;
    }

    @Override // defpackage.w11
    public final int k(h78 h78Var) throws EOFException {
        h78Var.getClass();
        int iD = e.d(this, h78Var, false);
        if (iD == -1) {
            return -1;
        }
        skip(h78Var.a[iD].d());
        return iD;
    }

    @Override // defpackage.w11
    public final long l0(j41 j41Var) {
        j41Var.getClass();
        return I(Long.MAX_VALUE, j41Var);
    }

    @Override // defpackage.w11
    public final boolean n(long j, j41 j41Var) {
        j41Var.getClass();
        return C(j41Var.d(), j, j41Var);
    }

    public final j41 n0(int i) {
        if (i == 0) {
            return j41.d;
        }
        v5f.c(this.b, 0L, i);
        x8a x8aVar = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            x8aVar.getClass();
            int i5 = x8aVar.c;
            int i6 = x8aVar.b;
            if (i5 == i6) {
                in3.h("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            x8aVar = x8aVar.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        x8a x8aVar2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            x8aVar2.getClass();
            bArr[i7] = x8aVar2.a;
            i2 += x8aVar2.c - x8aVar2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = x8aVar2.b;
            x8aVar2.d = true;
            i7++;
            x8aVar2 = x8aVar2.f;
        }
        return new j9a(bArr, iArr);
    }

    @Override // defpackage.w11
    public final byte[] o() {
        return J(this.b);
    }

    @Override // defpackage.w11
    public final k59 peek() {
        return new k59(new eg8(this));
    }

    @Override // defpackage.w11
    public final boolean q() {
        return this.b == 0;
    }

    @Override // defpackage.w11
    public final void q0(long j) throws EOFException {
        if (this.b >= j) {
            return;
        }
        in3.l();
    }

    public final x8a r0(int i) {
        if (i < 1 || i > 8192) {
            in3.n("unexpected capacity");
            return null;
        }
        x8a x8aVar = this.a;
        if (x8aVar == null) {
            x8a x8aVarB = c9a.b();
            this.a = x8aVarB;
            x8aVarB.g = x8aVarB;
            x8aVarB.f = x8aVarB;
            return x8aVarB;
        }
        x8a x8aVar2 = x8aVar.g;
        x8aVar2.getClass();
        if (x8aVar2.c + i <= 8192 && x8aVar2.e) {
            return x8aVar2;
        }
        x8a x8aVarB2 = c9a.b();
        x8aVar2.b(x8aVarB2);
        return x8aVarB2;
    }

    @Override // defpackage.w11
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        v5f.c(bArr.length, i, i2);
        x8a x8aVar = this.a;
        if (x8aVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, x8aVar.c - x8aVar.b);
        byte[] bArr2 = x8aVar.a;
        int i3 = x8aVar.b;
        g40.p(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = x8aVar.b + iMin;
        x8aVar.b = i4;
        this.b -= (long) iMin;
        if (i4 == x8aVar.c) {
            this.a = x8aVar.a();
            c9a.a(x8aVar);
        }
        return iMin;
    }

    @Override // defpackage.w11
    public final byte readByte() throws EOFException {
        if (this.b == 0) {
            in3.l();
            return (byte) 0;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        int i = x8aVar.b;
        int i2 = x8aVar.c;
        int i3 = i + 1;
        byte b = x8aVar.a[i];
        this.b--;
        if (i3 != i2) {
            x8aVar.b = i3;
            return b;
        }
        this.a = x8aVar.a();
        c9a.a(x8aVar);
        return b;
    }

    @Override // defpackage.w11
    public final void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                in3.l();
                return;
            }
            i += i2;
        }
    }

    @Override // defpackage.w11
    public final int readInt() throws EOFException {
        if (this.b < 4) {
            in3.l();
            return 0;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        int i = x8aVar.b;
        int i2 = x8aVar.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = x8aVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 4;
        if (i5 != i2) {
            x8aVar.b = i5;
            return i6;
        }
        this.a = x8aVar.a();
        c9a.a(x8aVar);
        return i6;
    }

    @Override // defpackage.w11
    public final long readLong() throws EOFException {
        if (this.b < 8) {
            in3.l();
            return 0L;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        int i = x8aVar.b;
        int i2 = x8aVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = x8aVar.a;
        int i3 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        this.b -= 8;
        if (i4 != i2) {
            x8aVar.b = i4;
            return j2;
        }
        this.a = x8aVar.a();
        c9a.a(x8aVar);
        return j2;
    }

    @Override // defpackage.w11
    public final short readShort() throws EOFException {
        if (this.b < 2) {
            in3.l();
            return (short) 0;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        int i = x8aVar.b;
        int i2 = x8aVar.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = x8aVar.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 2;
        if (i5 == i2) {
            this.a = x8aVar.a();
            c9a.a(x8aVar);
        } else {
            x8aVar.b = i5;
        }
        return (short) i6;
    }

    public final f11 s() {
        f11 f11Var = new f11();
        if (this.b == 0) {
            return f11Var;
        }
        x8a x8aVar = this.a;
        x8aVar.getClass();
        x8a x8aVarC = x8aVar.c();
        f11Var.a = x8aVarC;
        x8aVarC.g = x8aVarC;
        x8aVarC.f = x8aVarC;
        for (x8a x8aVar2 = x8aVar.f; x8aVar2 != x8aVar; x8aVar2 = x8aVar2.f) {
            x8a x8aVar3 = x8aVarC.g;
            x8aVar3.getClass();
            x8aVar2.getClass();
            x8aVar3.b(x8aVar2.c());
        }
        f11Var.b = this.b;
        return f11Var;
    }

    @Override // defpackage.w11
    public final long s0() throws EOFException {
        int i;
        if (this.b == 0) {
            in3.l();
            return 0L;
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            x8a x8aVar = this.a;
            x8aVar.getClass();
            byte[] bArr = x8aVar.a;
            int i3 = x8aVar.b;
            int i4 = x8aVar.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(v5f.h(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    f11 f11Var = new f11();
                    f11Var.B0(j);
                    f11Var.z0(b);
                    throw new NumberFormatException("Number too large: ".concat(f11Var.c0()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.a = x8aVar.a();
                c9a.a(x8aVar);
            } else {
                x8aVar.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i2;
        return j;
    }

    @Override // defpackage.w11
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            x8a x8aVar = this.a;
            if (x8aVar == null) {
                in3.l();
                return;
            }
            int iMin = (int) Math.min(j, x8aVar.c - x8aVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i = x8aVar.b + iMin;
            x8aVar.b = i;
            if (i == x8aVar.c) {
                this.a = x8aVar.a();
                c9a.a(x8aVar);
            }
        }
    }

    public final void t(f11 f11Var, long j, long j2) {
        f11Var.getClass();
        long j3 = j;
        v5f.c(this.b, j3, j2);
        if (j2 == 0) {
            return;
        }
        f11Var.b += j2;
        x8a x8aVar = this.a;
        while (true) {
            x8aVar.getClass();
            long j4 = x8aVar.c - x8aVar.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            x8aVar = x8aVar.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            x8aVar.getClass();
            x8a x8aVarC = x8aVar.c();
            int i = x8aVarC.b + ((int) j3);
            x8aVarC.b = i;
            x8aVarC.c = Math.min(i + ((int) j5), x8aVarC.c);
            x8a x8aVar2 = f11Var.a;
            if (x8aVar2 == null) {
                x8aVarC.g = x8aVarC;
                x8aVarC.f = x8aVarC;
                f11Var.a = x8aVarC;
            } else {
                x8a x8aVar3 = x8aVar2.g;
                x8aVar3.getClass();
                x8aVar3.b(x8aVarC);
            }
            j5 -= (long) (x8aVarC.c - x8aVarC.b);
            x8aVar = x8aVar.f;
            j3 = 0;
        }
    }

    public final String toString() {
        return g0().toString();
    }

    public final byte u(long j) {
        v5f.c(this.b, j, 1L);
        x8a x8aVar = this.a;
        x8aVar.getClass();
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                x8aVar = x8aVar.g;
                x8aVar.getClass();
                j2 -= (long) (x8aVar.c - x8aVar.b);
            }
            return x8aVar.a[(int) ((((long) x8aVar.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = x8aVar.c;
            int i2 = x8aVar.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return x8aVar.a[(int) ((((long) i2) + j) - j3)];
            }
            x8aVar = x8aVar.f;
            x8aVar.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 u0(j41 j41Var) {
        x0(j41Var);
        return this;
    }

    @Override // defpackage.w11
    public final InputStream v0() {
        return new e11(this, 0);
    }

    @Override // defpackage.w11
    public final long w(j41 j41Var) {
        j41Var.getClass();
        return B(0L, j41Var);
    }

    @Override // defpackage.w11
    public final void w0(f11 f11Var, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            f11Var.i0(this, j);
        } else {
            f11Var.i0(this, j2);
            in3.l();
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        v5f.c(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            x8a x8aVarR0 = r0(1);
            int iMin = Math.min(i3 - i, 8192 - x8aVarR0.c);
            int i4 = i + iMin;
            g40.p(x8aVarR0.c, i, i4, bArr, x8aVarR0.a);
            x8aVarR0.c += iMin;
            i = i4;
        }
        this.b += j;
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 writeByte(int i) {
        z0(i);
        return this;
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 writeInt(int i) {
        C0(i);
        return this;
    }

    @Override // defpackage.v11
    public final /* bridge */ /* synthetic */ v11 writeShort(int i) {
        D0(i);
        return this;
    }

    @Override // defpackage.w11
    public final String x(long j) throws EOFException {
        if (j < 0) {
            in3.m(qz3.h(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jZ = z((byte) 10, 0L, j2);
        if (jZ != -1) {
            return e.c(this, jZ);
        }
        if (j2 < this.b && u(j2 - 1) == 13 && u(j2) == 10) {
            return e.c(this, j2);
        }
        f11 f11Var = new f11();
        t(f11Var, 0L, Math.min(32L, this.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b, j) + " content=" + f11Var.j(f11Var.b).e() + (char) 8230);
    }

    public final void x0(j41 j41Var) {
        j41Var.getClass();
        j41Var.t(this, j41Var.d());
    }

    public final long y0(owa owaVar) {
        owaVar.getClass();
        long j = 0;
        while (true) {
            long jH = owaVar.H(this, 8192L);
            if (jH == -1) {
                return j;
            }
            j += jH;
        }
    }

    public final long z(byte b, long j, long j2) {
        x8a x8aVar;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (0 > j3 || j3 > j4) {
            throw new IllegalArgumentException(("size=" + this.b + " fromIndex=" + j3 + " toIndex=" + j4).toString());
        }
        long j6 = this.b;
        if (j4 > j6) {
            j4 = j6;
        }
        long j7 = -1;
        if (j3 == j4 || (x8aVar = this.a) == null) {
            return -1L;
        }
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                x8aVar = x8aVar.g;
                x8aVar.getClass();
                j6 -= (long) (x8aVar.c - x8aVar.b);
            }
            while (j6 < j4) {
                byte[] bArr = x8aVar.a;
                long j8 = j7;
                int iMin = (int) Math.min(x8aVar.c, (((long) x8aVar.b) + j4) - j6);
                for (int i = (int) ((((long) x8aVar.b) + j3) - j6); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - x8aVar.b)) + j6;
                    }
                }
                j6 += (long) (x8aVar.c - x8aVar.b);
                x8aVar = x8aVar.f;
                x8aVar.getClass();
                j7 = j8;
                j3 = j6;
            }
            return j7;
        }
        while (true) {
            long j9 = ((long) (x8aVar.c - x8aVar.b)) + j5;
            if (j9 > j3) {
                break;
            }
            x8aVar = x8aVar.f;
            x8aVar.getClass();
            j5 = j9;
        }
        while (j5 < j4) {
            byte[] bArr2 = x8aVar.a;
            int iMin2 = (int) Math.min(x8aVar.c, (((long) x8aVar.b) + j4) - j5);
            for (int i2 = (int) ((((long) x8aVar.b) + j3) - j5); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - x8aVar.b)) + j5;
                }
            }
            j5 += (long) (x8aVar.c - x8aVar.b);
            x8aVar = x8aVar.f;
            x8aVar.getClass();
            j3 = j5;
        }
        return -1L;
    }

    public final void z0(int i) {
        x8a x8aVarR0 = r0(1);
        byte[] bArr = x8aVarR0.a;
        int i2 = x8aVarR0.c;
        x8aVarR0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
    }

    @Override // defpackage.w11, defpackage.v11
    public final f11 b() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.pna
    public final void close() {
    }

    @Override // defpackage.v11, defpackage.pna, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            x8a x8aVarR0 = r0(1);
            int iMin = Math.min(i, 8192 - x8aVarR0.c);
            byteBuffer.get(x8aVarR0.a, x8aVarR0.c, iMin);
            i -= iMin;
            x8aVarR0.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @Override // defpackage.v11
    public final v11 write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        x8a x8aVar = this.a;
        if (x8aVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), x8aVar.c - x8aVar.b);
        byteBuffer.put(x8aVar.a, x8aVar.b, iMin);
        int i = x8aVar.b + iMin;
        x8aVar.b = i;
        this.b -= (long) iMin;
        if (i == x8aVar.c) {
            this.a = x8aVar.a();
            c9a.a(x8aVar);
        }
        return iMin;
    }
}
