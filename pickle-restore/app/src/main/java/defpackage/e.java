package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(rp1.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(f11 f11Var, j41 j41Var, long j, long j2, int i) {
        x8a x8aVar;
        long j3 = j;
        long j4 = j2;
        j41Var.getClass();
        long j5 = i;
        v5f.c(j41Var.d(), 0L, j5);
        if (i <= 0) {
            in3.n("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            in3.m(qz3.h(j3, "fromIndex < 0: "));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbP = by8.p(j3, "fromIndex > toIndex: ", " > ");
            sbP.append(j4);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        long j6 = f11Var.b;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (x8aVar = f11Var.a) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                x8aVar = x8aVar.g;
                x8aVar.getClass();
                j6 -= (long) (x8aVar.c - x8aVar.b);
            }
            byte[] bArrH = j41Var.h();
            byte b2 = bArrH[0];
            long jMin = Math.min(j4, (f11Var.b - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = x8aVar.a;
                int iMin = (int) Math.min(x8aVar.c, (((long) x8aVar.b) + jMin) - j6);
                for (int i2 = (int) ((((long) x8aVar.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && b(x8aVar, i2 + 1, bArrH, 1, i)) {
                        return ((long) (i2 - x8aVar.b)) + j6;
                    }
                }
                j6 += (long) (x8aVar.c - x8aVar.b);
                x8aVar = x8aVar.f;
                x8aVar.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (x8aVar.c - x8aVar.b));
            if (j8 > j3) {
                break;
            }
            x8aVar = x8aVar.f;
            x8aVar.getClass();
            j7 = j8;
        }
        byte[] bArrH2 = j41Var.h();
        byte b3 = bArrH2[0];
        long jMin2 = Math.min(j4, (f11Var.b - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = x8aVar.a;
            int iMin2 = (int) Math.min(x8aVar.c, (((long) x8aVar.b) + jMin2) - j7);
            for (int i3 = (int) ((((long) x8aVar.b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && b(x8aVar, i3 + 1, bArrH2, 1, i)) {
                    return ((long) (i3 - x8aVar.b)) + j7;
                }
            }
            j7 += (long) (x8aVar.c - x8aVar.b);
            x8aVar = x8aVar.f;
            x8aVar.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(x8a x8aVar, int i, byte[] bArr, int i2, int i3) {
        int i4 = x8aVar.c;
        byte[] bArr2 = x8aVar.a;
        while (i2 < i3) {
            if (i == i4) {
                x8aVar = x8aVar.f;
                x8aVar.getClass();
                byte[] bArr3 = x8aVar.a;
                bArr2 = bArr3;
                i = x8aVar.b;
                i4 = x8aVar.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(f11 f11Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (f11Var.u(j2) == 13) {
                String strN = f11Var.N(j2, rp1.a);
                f11Var.skip(2L);
                return strN;
            }
        }
        String strN2 = f11Var.N(j, rp1.a);
        f11Var.skip(1L);
        return strN2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    public static final int d(f11 f11Var, h78 h78Var, boolean z) {
        int i;
        int i2;
        int i3;
        x8a x8aVar;
        int i4;
        h78Var.getClass();
        x8a x8aVar2 = f11Var.a;
        if (x8aVar2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = x8aVar2.a;
        int i5 = x8aVar2.b;
        int i6 = x8aVar2.c;
        int[] iArr = h78Var.b;
        x8a x8aVar3 = x8aVar2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (x8aVar3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            x8aVar3 = x8aVar3.f;
                            x8aVar3.getClass();
                            int i16 = x8aVar3.b;
                            byte[] bArr2 = x8aVar3.a;
                            i2 = x8aVar3.c;
                            if (x8aVar3 == x8aVar2) {
                                i3 = i16;
                                bArr = bArr2;
                                x8aVar3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        x8aVar3.getClass();
                        x8a x8aVar4 = x8aVar3.f;
                        x8aVar4.getClass();
                        i3 = x8aVar4.b;
                        byte[] bArr3 = x8aVar4.a;
                        i4 = x8aVar4.c;
                        if (x8aVar4 != x8aVar2) {
                            x8aVar = x8aVar4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            x8aVar = null;
                        }
                    } else {
                        x8aVar = x8aVar3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        x8aVar3 = x8aVar;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    x8aVar3 = x8aVar;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
