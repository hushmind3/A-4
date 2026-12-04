package defpackage;

import android.text.SpannableStringBuilder;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zde {
    public static final int[] a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    public static final int[] b = {1886001095, 1339575613, 1980447930, 258412557, -95215574, -959694548, 2013120334, 2047061138};
    public static final int[] c = {-1886001114, -1339575614, -1980447931, -258412558, 95215573, 959694547, -2013120335, 100422509};
    public static final int[] d = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    public static final int[] e = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    public static final int[] f = {12052516, 1174424, 4087752, 38672185, 20040971, 21899680, 55468344, 20105554, 66708015, 9981791};
    public static final int[] g = {66430571, 45040722, 4842939, 15895846, 18981244, 46308410, 4697481, 8903007, 53646190, 12474675};
    public static final int[] h = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    public static final int[] i = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    public static final int[] j = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    public static final Object k = new Object();
    public static cf4[] l = null;
    public static cf4[] m = null;
    public static int[] n = null;

    public static void e(SpannableStringBuilder spannableStringBuilder, Object obj, int i2, int i3) {
        for (Object obj2 : spannableStringBuilder.getSpans(i2, i3, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i2 && spannableStringBuilder.getSpanEnd(obj2) == i3 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i2, i3, 33);
    }

    public static boolean f(byte[] bArr, boolean z, af4 af4Var) {
        int i2 = (bArr[31] & 128) >>> 7;
        int[] iArr = af4Var.b;
        l3f.k(0, 0, bArr, iArr);
        l3f.k(16, 5, bArr, iArr);
        iArr[9] = iArr[9] & 16777215;
        int[] iArr2 = new int[10];
        int[] iArr3 = new int[10];
        l3f.K(iArr, iArr2);
        l3f.A(h, iArr2, iArr3);
        iArr2[0] = iArr2[0] - 1;
        iArr3[0] = iArr3[0] + 1;
        int[] iArr4 = af4Var.a;
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        l3f.A(iArr2, iArr3, iArr5);
        l3f.K(iArr3, iArr6);
        l3f.A(iArr5, iArr6, iArr5);
        l3f.K(iArr6, iArr6);
        l3f.A(iArr6, iArr5, iArr6);
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        l3f.K(iArr6, iArr7);
        l3f.A(iArr6, iArr7, iArr7);
        int[] iArr9 = new int[10];
        l3f.K(iArr7, iArr9);
        l3f.A(iArr6, iArr9, iArr9);
        l3f.J(2, iArr9, iArr9);
        l3f.A(iArr7, iArr9, iArr9);
        int[] iArr10 = new int[10];
        l3f.J(5, iArr9, iArr10);
        l3f.A(iArr9, iArr10, iArr10);
        int[] iArr11 = new int[10];
        l3f.J(5, iArr10, iArr11);
        l3f.A(iArr9, iArr11, iArr11);
        l3f.J(10, iArr11, iArr9);
        l3f.A(iArr10, iArr9, iArr9);
        l3f.J(25, iArr9, iArr10);
        l3f.A(iArr9, iArr10, iArr10);
        l3f.J(25, iArr10, iArr11);
        l3f.A(iArr9, iArr11, iArr11);
        l3f.J(50, iArr11, iArr9);
        l3f.A(iArr10, iArr9, iArr9);
        l3f.J(125, iArr9, iArr10);
        l3f.A(iArr9, iArr10, iArr10);
        l3f.J(2, iArr10, iArr9);
        l3f.A(iArr9, iArr6, iArr8);
        l3f.A(iArr8, iArr5, iArr8);
        int[] iArr12 = new int[10];
        l3f.K(iArr8, iArr12);
        l3f.A(iArr12, iArr3, iArr12);
        l3f.P(iArr12, iArr2, iArr7);
        l3f.G(iArr7);
        if (l3f.x(iArr7) != 0) {
            l3f.i(0, 0, iArr8, iArr4);
        } else {
            l3f.b(iArr12, iArr2, iArr7);
            l3f.G(iArr7);
            if (l3f.x(iArr7) == 0) {
                return false;
            }
            l3f.A(iArr8, l3f.c, iArr4);
        }
        l3f.G(iArr4);
        if (i2 == 1 && l3f.x(iArr4) != 0) {
            return false;
        }
        if (z ^ (i2 != (iArr4[0] & 1))) {
            l3f.F(iArr4, iArr4);
            l3f.G(iArr4);
        }
        return true;
    }

    public static void g(zl3 zl3Var, byte[] bArr) {
        int[] iArr = (int[]) zl3Var.b;
        o2d.v(bArr, 0, 32);
        l3f.o(10, 0, bArr, iArr);
        l3f.o(15, 16, bArr, iArr);
        bArr[31] = (byte) (((iArr[0] & 1) << 7) | bArr[31]);
    }

    public static zl3 h(byte[] bArr) {
        o2d.v(bArr, 0, 32);
        byte[] bArr2 = new byte[64];
        bn9 bn9Var = new bn9();
        bn9Var.update(bArr, 0, 32);
        bn9Var.a(bArr2, 0);
        byte[] bArr3 = new byte[32];
        s(bArr2, bArr3);
        v7 v7Var = new v7(11);
        u(bArr3, v7Var);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        l3f.u((int[]) v7Var.d, iArr2);
        l3f.A(iArr2, (int[]) v7Var.b, iArr);
        l3f.A(iArr2, (int[]) v7Var.c, iArr2);
        l3f.G(iArr);
        l3f.G(iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        l3f.K(iArr, iArr4);
        l3f.K(iArr2, iArr5);
        l3f.A(iArr4, iArr5, iArr3);
        l3f.P(iArr4, iArr5, iArr4);
        l3f.A(iArr3, h, iArr3);
        iArr3[0] = iArr3[0] + 1;
        l3f.b(iArr3, iArr4, iArr3);
        l3f.G(iArr3);
        l3f.G(iArr5);
        if ((l3f.x(iArr3) & (~l3f.x(iArr5))) == 0) {
            zq9.o();
            return null;
        }
        int[] iArr6 = new int[20];
        l3f.i(0, 0, iArr, iArr6);
        l3f.i(0, 10, iArr2, iArr6);
        return new zl3(iArr6, 23);
    }

    public static void i(byte[] bArr, byte[] bArr2, byte b2, byte[] bArr3, int i2, byte[] bArr4) {
        if (b2 != 0) {
            in3.n("ctx");
            return;
        }
        bn9 bn9Var = new bn9();
        byte[] bArr5 = new byte[64];
        bn9Var.update(bArr, 0, 32);
        bn9Var.a(bArr5, 0);
        byte[] bArr6 = new byte[32];
        s(bArr5, bArr6);
        bn9Var.update(bArr5, 32, 32);
        bn9Var.update(bArr3, 0, i2);
        bn9Var.a(bArr5, 0);
        byte[] bArrP = yxe.p(bArr5);
        byte[] bArr7 = new byte[32];
        v7 v7Var = new v7(11);
        u(bArrP, v7Var);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        l3f.u((int[]) v7Var.d, iArr2);
        l3f.A(iArr2, (int[]) v7Var.b, iArr);
        l3f.A(iArr2, (int[]) v7Var.c, iArr2);
        l3f.G(iArr);
        l3f.G(iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        l3f.K(iArr, iArr4);
        l3f.K(iArr2, iArr5);
        l3f.A(iArr4, iArr5, iArr3);
        l3f.P(iArr4, iArr5, iArr4);
        l3f.A(iArr3, h, iArr3);
        iArr3[0] = iArr3[0] + 1;
        l3f.b(iArr3, iArr4, iArr3);
        l3f.G(iArr3);
        l3f.G(iArr5);
        int iX = l3f.x(iArr3) & (~l3f.x(iArr5));
        l3f.o(0, 0, bArr7, iArr2);
        l3f.o(5, 16, bArr7, iArr2);
        bArr7[31] = (byte) (((iArr[0] & 1) << 7) | bArr7[31]);
        if (iX == 0) {
            zq9.o();
            return;
        }
        bn9Var.update(bArr7, 0, 32);
        bn9Var.update(bArr2, 0, 32);
        bn9Var.update(bArr3, 0, i2);
        bn9Var.a(bArr5, 0);
        byte[] bArrP2 = yxe.p(bArr5);
        int[] iArr6 = new int[16];
        yxe.e(bArrP, iArr6);
        int[] iArr7 = new int[8];
        yxe.e(bArrP2, iArr7);
        int[] iArr8 = new int[8];
        yxe.e(bArr6, iArr8);
        gye.u(iArr7, iArr8, iArr6);
        byte[] bArr8 = new byte[64];
        for (int i3 = 0; i3 < 16; i3++) {
            lqe.e(bArr8, iArr6[i3], i3 * 4);
        }
        byte[] bArrP3 = yxe.p(bArr8);
        System.arraycopy(bArr7, 0, bArr4, 0, 32);
        System.arraycopy(bArrP3, 0, bArr4, 32, 32);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0471  */
    /* JADX WARN: Code duplicated, block: B:90:0x0477 A[LOOP:12: B:88:0x0474->B:90:0x0477, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:94:0x04b2 A[LOOP:13: B:92:0x04af->B:94:0x04b2, LOOP_END] */
    public static boolean j(byte[] bArr, zl3 zl3Var, byte b2, byte[] bArr2, int i2) {
        boolean z;
        int[] iArr;
        int i3;
        int i4;
        af4 af4Var;
        af4 af4Var2;
        int[] iArr2;
        int[] iArr3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j2;
        int i10;
        int i11;
        int i12;
        long j3;
        int[] iArr4;
        int[] iArr5 = (int[]) zl3Var.b;
        if (b2 != 0) {
            in3.n("ctx");
            return false;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(bArr, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr, 32, bArr4, 0, 32);
        int iC = lqe.c(bArr3, 28) & Integer.MAX_VALUE;
        int[] iArr6 = a;
        if (iC < iArr6[7]) {
            z = true;
        } else {
            int[] iArr7 = new int[8];
            lqe.d(8, bArr3, iArr7);
            iArr7[7] = Integer.MAX_VALUE & iArr7[7];
            z = !gye.o(iArr7, iArr6);
        }
        if (z) {
            int[] iArr8 = new int[8];
            yxe.e(bArr4, iArr8);
            int[] iArr9 = yxe.a;
            if (!gye.o(iArr8, iArr9)) {
                af4 af4Var3 = new af4(0);
                if (f(bArr3, true, af4Var3)) {
                    af4 af4Var4 = new af4(0);
                    l3f.F(iArr5, af4Var4.a);
                    l3f.i(10, 0, iArr5, af4Var4.b);
                    byte[] bArr5 = new byte[32];
                    g(zl3Var, bArr5);
                    bn9 bn9Var = new bn9();
                    byte[] bArr6 = new byte[64];
                    bn9Var.update(bArr3, 0, 32);
                    bn9Var.update(bArr5, 0, 32);
                    bn9Var.update(bArr2, 0, i2);
                    bn9Var.a(bArr6, 0);
                    int[] iArr10 = new int[8];
                    yxe.e(yxe.p(bArr6), iArr10);
                    int[] iArr11 = new int[4];
                    int[] iArr12 = new int[4];
                    int[] iArr13 = new int[16];
                    System.arraycopy(yxe.b, 0, iArr13, 0, 16);
                    int[] iArr14 = new int[16];
                    gye.z(iArr10, iArr14);
                    iArr14[0] = iArr14[0] + 1;
                    int[] iArr15 = new int[16];
                    gye.t(iArr9, iArr10, iArr15);
                    int[] iArr16 = new int[16];
                    int[] iArr17 = new int[4];
                    System.arraycopy(iArr9, 0, iArr17, 0, 4);
                    int[] iArr18 = new int[4];
                    int i13 = 32;
                    int[] iArr19 = new int[4];
                    System.arraycopy(iArr10, 0, iArr19, 0, 4);
                    int[] iArr20 = new int[4];
                    iArr20[0] = 1;
                    int i14 = 15;
                    while (i14 > 0 && iArr14[i14] == 0) {
                        i14--;
                    }
                    int i15 = 1016;
                    int[] iArr21 = iArr17;
                    int i16 = 15;
                    int iA = w8e.a(iArr14[i14]) + (i14 * 32);
                    while (true) {
                        int[] iArr22 = iArr18;
                        if (iA <= 254) {
                            af4 af4Var5 = af4Var3;
                            af4 af4Var6 = af4Var4;
                            System.arraycopy(iArr19, 0, iArr11, 0, 4);
                            System.arraycopy(iArr20, 0, iArr12, 0, 4);
                            int[] iArr23 = new int[12];
                            long j4 = ((long) iArr8[0]) & 4294967295L;
                            long j5 = ((long) iArr8[1]) & 4294967295L;
                            long j6 = ((long) iArr8[2]) & 4294967295L;
                            long j7 = ((long) iArr8[3]) & 4294967295L;
                            long j8 = ((long) iArr8[4]) & 4294967295L;
                            long j9 = ((long) iArr8[5]) & 4294967295L;
                            long j10 = ((long) iArr8[6]) & 4294967295L;
                            long j11 = ((long) iArr8[7]) & 4294967295L;
                            long j12 = ((long) iArr12[0]) & 4294967295L;
                            long j13 = j12 * j4;
                            iArr23[0] = (int) j13;
                            long j14 = (j12 * j5) + (j13 >>> 32);
                            iArr23[1] = (int) j14;
                            long j15 = (j12 * j6) + (j14 >>> 32);
                            iArr23[2] = (int) j15;
                            long j16 = (j12 * j7) + (j15 >>> 32);
                            iArr23[3] = (int) j16;
                            long j17 = (j12 * j8) + (j16 >>> 32);
                            iArr23[4] = (int) j17;
                            long j18 = (j12 * j9) + (j17 >>> 32);
                            iArr23[5] = (int) j18;
                            long j19 = (j12 * j10) + (j18 >>> 32);
                            iArr23[6] = (int) j19;
                            long j20 = (j12 * j11) + (j19 >>> 32);
                            iArr23[7] = (int) j20;
                            iArr23[8] = (int) (j20 >>> 32);
                            int i17 = 1;
                            while (i17 < 4) {
                                int i18 = i17;
                                long j21 = ((long) iArr12[i17]) & 4294967295L;
                                long j22 = (j21 * j4) + (((long) iArr23[i18]) & 4294967295L);
                                long j23 = j4;
                                iArr23[i18] = (int) j22;
                                int i19 = i18 + 1;
                                long j24 = (j21 * j5) + (((long) iArr23[i19]) & 4294967295L) + (j22 >>> 32);
                                iArr23[i19] = (int) j24;
                                int i20 = i18 + 2;
                                long j25 = (j21 * j6) + (((long) iArr23[i20]) & 4294967295L) + (j24 >>> 32);
                                iArr23[i20] = (int) j25;
                                int i21 = i18 + 3;
                                long j26 = (j21 * j7) + (((long) iArr23[i21]) & 4294967295L) + (j25 >>> 32);
                                iArr23[i21] = (int) j26;
                                int i22 = i18 + 4;
                                long j27 = (j21 * j8) + (((long) iArr23[i22]) & 4294967295L) + (j26 >>> 32);
                                iArr23[i22] = (int) j27;
                                int i23 = i18 + 5;
                                long j28 = (j21 * j9) + (((long) iArr23[i23]) & 4294967295L) + (j27 >>> 32);
                                iArr23[i23] = (int) j28;
                                int i24 = i18 + 6;
                                long j29 = (j21 * j10) + (((long) iArr23[i24]) & 4294967295L) + (j28 >>> 32);
                                iArr23[i24] = (int) j29;
                                int i25 = i18 + 7;
                                long j30 = (j21 * j11) + (((long) iArr23[i25]) & 4294967295L) + (j29 >>> 32);
                                iArr23[i25] = (int) j30;
                                iArr23[i18 + 8] = (int) (j30 >>> 32);
                                i17 = i19;
                                j4 = j23;
                            }
                            if (iArr12[3] < 0) {
                                iArr = iArr23;
                                gye.e(0, 4, 0, iArr9, iArr);
                                long j31 = (((long) iArr[4]) & 4294967295L) - (((long) iArr8[0]) & 4294967295L);
                                iArr[4] = (int) j31;
                                long j32 = ((((long) iArr[5]) & 4294967295L) - (((long) iArr8[1]) & 4294967295L)) + (j31 >> 32);
                                iArr[5] = (int) j32;
                                long j33 = ((((long) iArr[6]) & 4294967295L) - (((long) iArr8[2]) & 4294967295L)) + (j32 >> 32);
                                iArr[6] = (int) j33;
                                long j34 = ((((long) iArr[7]) & 4294967295L) - (((long) iArr8[3]) & 4294967295L)) + (j33 >> 32);
                                iArr[7] = (int) j34;
                                long j35 = ((((long) iArr[8]) & 4294967295L) - (((long) iArr8[4]) & 4294967295L)) + (j34 >> 32);
                                iArr[8] = (int) j35;
                                long j36 = ((((long) iArr[9]) & 4294967295L) - (((long) iArr8[5]) & 4294967295L)) + (j35 >> 32);
                                iArr[9] = (int) j36;
                                long j37 = ((((long) iArr[10]) & 4294967295L) - (((long) iArr8[6]) & 4294967295L)) + (j36 >> 32);
                                iArr[10] = (int) j37;
                                iArr[11] = (int) (((((long) iArr[11]) & 4294967295L) - (((long) iArr8[7]) & 4294967295L)) + (j37 >> 32));
                            } else {
                                iArr = iArr23;
                            }
                            byte[] bArr7 = new byte[48];
                            for (int i26 = 0; i26 < 12; i26++) {
                                lqe.e(bArr7, iArr[i26], i26 * 4);
                            }
                            long jC = ((long) lqe.c(bArr7, 0)) & 4294967295L;
                            long jB = ((long) (lqe.b(bArr7, 4) << 4)) & 4294967295L;
                            long jC2 = ((long) lqe.c(bArr7, 7)) & 4294967295L;
                            long jB2 = ((long) (lqe.b(bArr7, 11) << 4)) & 4294967295L;
                            long jC3 = ((long) lqe.c(bArr7, 14)) & 4294967295L;
                            long jB3 = ((long) (lqe.b(bArr7, 18) << 4)) & 4294967295L;
                            long jC4 = ((long) lqe.c(bArr7, 21)) & 4294967295L;
                            long jB4 = ((long) (lqe.b(bArr7, 25) << 4)) & 4294967295L;
                            long jC5 = ((long) lqe.c(bArr7, 28)) & 4294967295L;
                            long jB5 = lqe.b(bArr7, 32) << 4;
                            long j38 = jB5 & 4294967295L;
                            long jC6 = lqe.c(bArr7, 35);
                            long j39 = jC6 & 4294967295L;
                            long jB6 = lqe.b(bArr7, 39) << 4;
                            long j40 = jB6 & 4294967295L;
                            long jC7 = lqe.c(bArr7, 42);
                            long j41 = (((long) ((((bArr7[47] & 255) << 8) | (bArr7[46] & 255)) << 4)) & 4294967295L) + ((jC7 & 4294967295L) >> 28);
                            long j42 = (jC7 & 268435455) + (j40 >> 28);
                            long j43 = (jB4 - (j41 * (-6428113))) - (j42 * 5343);
                            long j44 = (jB6 & 268435455) + (j39 >> 28);
                            long j45 = jC2 - (j44 * (-50998291));
                            long j46 = (jB2 - (j42 * (-50998291))) - (j44 * 19280294);
                            long j47 = ((jC3 - (j41 * (-50998291))) - (j42 * 19280294)) - (j44 * 127719000);
                            long j48 = ((jB3 - (j41 * 19280294)) - (j42 * 127719000)) - (j44 * (-6428113));
                            long j49 = ((jC4 - (j41 * 127719000)) - (j42 * (-6428113))) - (j44 * 5343);
                            long j50 = (jC6 & 268435455) + (j38 >> 28);
                            long j51 = jB5 & 268435455;
                            long j52 = (jC5 - (j41 * 5343)) + (j43 >> 28);
                            long j53 = j51 + (j52 >> 28);
                            long j54 = j52 & 268435455;
                            long j55 = j54 >>> 27;
                            long j56 = j53 + j55;
                            long j57 = jC - (j56 * (-50998291));
                            long j58 = ((jB - (j50 * (-50998291))) - (j56 * 19280294)) + (j57 >> 28);
                            long j59 = ((j45 - (j50 * 19280294)) - (j56 * 127719000)) + (j58 >> 28);
                            long j60 = ((j46 - (j50 * 127719000)) - (j56 * (-6428113))) + (j59 >> 28);
                            long j61 = ((j47 - (j50 * (-6428113))) - (j56 * 5343)) + (j60 >> 28);
                            long j62 = (j48 - (j50 * 5343)) + (j61 >> 28);
                            long j63 = j49 + (j62 >> 28);
                            long j64 = (j43 & 268435455) + (j63 >> 28);
                            long j65 = j54 + (j64 >> 28);
                            long j66 = (j65 >> 28) - j55;
                            long j67 = (j57 & 268435455) + (j66 & (-50998291));
                            long j68 = (j58 & 268435455) + (j66 & 19280294) + (j67 >> 28);
                            long j69 = (j59 & 268435455) + (j66 & 127719000) + (j68 >> 28);
                            long j70 = (j60 & 268435455) + (j66 & (-6428113)) + (j69 >> 28);
                            long j71 = (j61 & 268435455) + (j66 & 5343) + (j70 >> 28);
                            long j72 = (j62 & 268435455) + (j71 >> 28);
                            long j73 = (j63 & 268435455) + (j72 >> 28);
                            long j74 = (j64 & 268435455) + (j73 >> 28);
                            byte[] bArr8 = new byte[64];
                            lqe.f((j67 & 268435455) | ((j68 & 268435455) << 28), 0, bArr8);
                            lqe.f(((j70 & 268435455) << 28) | (j69 & 268435455), 7, bArr8);
                            lqe.f(((j72 & 268435455) << 28) | (j71 & 268435455), 14, bArr8);
                            lqe.f((j73 & 268435455) | ((j74 & 268435455) << 28), 21, bArr8);
                            lqe.e(bArr8, (int) ((j65 & 268435455) + (j74 >> 28)), 28);
                            yxe.e(bArr8, iArr8);
                            v7 v7Var = new v7(11);
                            r();
                            byte[] bArr9 = new byte[256];
                            int i27 = 128;
                            byte[] bArr10 = new byte[128];
                            byte[] bArr11 = new byte[128];
                            kze.e(6, bArr9, iArr8);
                            kze.e(4, bArr10, iArr11);
                            kze.e(4, bArr11, iArr12);
                            bf4[] bf4VarArr = new bf4[4];
                            bf4[] bf4VarArr2 = new bf4[4];
                            af4 af4Var7 = new af4(1);
                            q(af4Var6, bf4VarArr, af4Var7);
                            q(af4Var5, bf4VarArr2, af4Var7);
                            int[] iArr24 = (int[]) v7Var.b;
                            int i28 = 0;
                            for (int i29 = 10; i28 < i29; i29 = 10) {
                                iArr24[i28] = 0;
                                i28++;
                            }
                            l3f.H((int[]) v7Var.c);
                            l3f.H((int[]) v7Var.d);
                            int[] iArr25 = (int[]) v7Var.e;
                            for (int i30 = 0; i30 < 10; i30++) {
                                iArr25[i30] = 0;
                            }
                            l3f.H((int[]) v7Var.f);
                            while (true) {
                                i3 = i27 - 1;
                                if (i3 < 0) {
                                    break;
                                }
                                if ((bArr9[i27 + 127] | bArr9[i3] | bArr10[i3] | bArr11[i3]) != 0) {
                                    break;
                                }
                                i27 = i3;
                            }
                            while (i3 >= 0) {
                                byte b3 = bArr9[i3];
                                if (b3 != 0) {
                                    n(b3 < 0, l[(b3 >> 1) ^ (b3 >> 31)], v7Var, af4Var7);
                                }
                                byte b4 = bArr9[i3 + 128];
                                if (b4 != 0) {
                                    n(b4 < 0, m[(b4 >> 1) ^ (b4 >> 31)], v7Var, af4Var7);
                                }
                                byte b5 = bArr10[i3];
                                if (b5 != 0) {
                                    m(b5 < 0, bf4VarArr[(b5 >> 1) ^ (b5 >> 31)], v7Var, af4Var7);
                                }
                                byte b6 = bArr11[i3];
                                if (b6 != 0) {
                                    m(b6 < 0, bf4VarArr2[(b6 >> 1) ^ (b6 >> 31)], v7Var, af4Var7);
                                }
                                p(v7Var);
                                i3--;
                            }
                            p(v7Var);
                            p(v7Var);
                            l3f.G((int[]) v7Var.b);
                            int[] iArr26 = (int[]) v7Var.c;
                            l3f.G(iArr26);
                            int[] iArr27 = (int[]) v7Var.d;
                            l3f.G(iArr27);
                            if (l3f.x((int[]) v7Var.b) == 0 || l3f.x(iArr26) != 0) {
                                return false;
                            }
                            int i31 = 0;
                            for (int i32 = 0; i32 < 10; i32++) {
                                i31 |= iArr26[i32] ^ iArr27[i32];
                            }
                            return (((~i31) & (i31 + (-1))) >> 31) != 0;
                        }
                        i15--;
                        if (i15 < 0) {
                            zq9.o();
                            return false;
                        }
                        int i33 = iArr15[i16] >> 31;
                        int i34 = i16;
                        while (i34 > 0 && iArr15[i34] == i33) {
                            i34--;
                        }
                        int iA2 = (w8e.a(iArr15[i34] ^ i33) + (i34 * 32)) - iA;
                        int i35 = iA2 & (~(iA2 >> 31));
                        long j75 = 0;
                        if (iArr15[i16] < 0) {
                            if (i35 == 0) {
                                long j76 = 0;
                                long j77 = 0;
                                int i36 = 0;
                                while (true) {
                                    i4 = iA;
                                    if (i36 > i16) {
                                        break;
                                    }
                                    int i37 = i36;
                                    int[] iArr28 = iArr14;
                                    int[] iArr29 = iArr13;
                                    long j78 = ((long) iArr15[i36]) & 4294967295L;
                                    long j79 = j76 + (((long) iArr13[i37]) & 4294967295L) + j78;
                                    long j80 = j77 + j78 + (((long) iArr28[i37]) & 4294967295L);
                                    int i38 = (int) j80;
                                    j77 = j80 >>> i13;
                                    iArr15[i37] = i38;
                                    long j81 = j79 + (((long) i38) & 4294967295L);
                                    iArr29[i37] = (int) j81;
                                    j76 = j81 >>> i13;
                                    i36 = i37 + 1;
                                    iA = i4;
                                    iArr14 = iArr28;
                                    iArr13 = iArr29;
                                }
                                iArr2 = iArr14;
                                iArr3 = iArr13;
                                af4Var = af4Var3;
                                af4Var2 = af4Var4;
                            } else {
                                i4 = iA;
                                iArr2 = iArr14;
                                iArr3 = iArr13;
                                if (i35 < i13) {
                                    long j82 = 0;
                                    long j83 = 0;
                                    int i39 = 0;
                                    int i40 = 0;
                                    int i41 = 0;
                                    int i42 = 0;
                                    while (i39 <= i16) {
                                        int i43 = i39;
                                        int i44 = iArr15[i43];
                                        int i45 = i40;
                                        int i46 = -i35;
                                        int i47 = (i44 << i35) | (i45 >>> i46);
                                        int i48 = i42;
                                        long j84 = j82 + (((long) iArr3[i43]) & 4294967295L) + (((long) i47) & 4294967295L);
                                        int i49 = iArr2[i43];
                                        af4 af4Var8 = af4Var3;
                                        long j85 = j83 + (((long) i44) & 4294967295L) + (((long) ((i49 << i35) | (i41 >>> i46))) & 4294967295L);
                                        int i50 = (int) j85;
                                        j83 = j85 >>> 32;
                                        iArr15[i43] = i50;
                                        long j86 = j84 + (((long) ((i50 << i35) | (i48 >>> i46))) & 4294967295L);
                                        iArr3[i43] = (int) j86;
                                        i39 = i43 + 1;
                                        i41 = i49;
                                        i40 = i44;
                                        j82 = j86 >>> 32;
                                        af4Var3 = af4Var8;
                                        i42 = i50;
                                        af4Var4 = af4Var4;
                                    }
                                    af4Var2 = af4Var4;
                                    af4Var = af4Var3;
                                } else {
                                    af4 af4Var9 = af4Var3;
                                    af4Var2 = af4Var4;
                                    System.arraycopy(iArr15, 0, iArr16, 0, i16);
                                    int i51 = i35 >>> 5;
                                    int i52 = i35 & 31;
                                    if (i52 == 0) {
                                        int i53 = i51;
                                        long j87 = 0;
                                        long j88 = 0;
                                        while (i53 <= i16) {
                                            int i54 = i53;
                                            long j89 = j87 + (((long) iArr3[i53]) & 4294967295L);
                                            int i55 = i54 - i51;
                                            long j90 = j89 + (((long) iArr16[i55]) & 4294967295L);
                                            long j91 = j88 + (((long) iArr15[i54]) & 4294967295L) + (((long) iArr2[i55]) & 4294967295L);
                                            iArr15[i54] = (int) j91;
                                            j88 = j91 >>> 32;
                                            long j92 = j90 + (((long) iArr15[i55]) & 4294967295L);
                                            iArr3[i54] = (int) j92;
                                            j87 = j92 >>> 32;
                                            i53 = i54 + 1;
                                        }
                                    } else {
                                        long j93 = 0;
                                        long j94 = 0;
                                        int i56 = 0;
                                        int i57 = 0;
                                        int i58 = 0;
                                        while (i51 <= i16) {
                                            int i59 = i51 - i51;
                                            int i60 = iArr16[i59];
                                            int i61 = i51;
                                            int i62 = -i52;
                                            long j95 = j93 + (((long) iArr3[i61]) & 4294967295L) + (((long) ((i60 << i52) | (i56 >>> i62))) & 4294967295L);
                                            int i63 = iArr2[i59];
                                            long j96 = j94 + (((long) iArr15[i61]) & 4294967295L) + (((long) ((i63 << i52) | (i57 >>> i62))) & 4294967295L);
                                            iArr15[i61] = (int) j96;
                                            j94 = j96 >>> 32;
                                            int i64 = iArr15[i59];
                                            long j97 = j95 + (((long) ((i64 << i52) | (i58 >>> i62))) & 4294967295L);
                                            iArr3[i61] = (int) j97;
                                            j93 = j97 >>> 32;
                                            i57 = i63;
                                            i51 = i61 + 1;
                                            i58 = i64;
                                            i56 = i60;
                                            af4Var9 = af4Var9;
                                        }
                                    }
                                    af4Var = af4Var9;
                                }
                            }
                            int i65 = i35 >>> 5;
                            int i66 = i35 & 31;
                            if (i66 == 0) {
                                long j98 = 0;
                                for (int i67 = i65; i67 <= 3; i67++) {
                                    long j99 = j75 + (((long) iArr21[i67]) & 4294967295L);
                                    long j100 = j98 + (((long) iArr22[i67]) & 4294967295L);
                                    int i68 = i67 - i65;
                                    long j101 = j99 + (((long) iArr19[i68]) & 4294967295L);
                                    long j102 = j100 + (((long) iArr20[i68]) & 4294967295L);
                                    iArr21[i67] = (int) j101;
                                    j75 = j101 >>> 32;
                                    iArr22[i67] = (int) j102;
                                    j98 = j102 >>> 32;
                                }
                            } else {
                                int i69 = i65;
                                long j103 = 0;
                                int i70 = 0;
                                int i71 = 0;
                                while (i69 <= 3) {
                                    int i72 = i69 - i69;
                                    int i73 = iArr19[i72];
                                    int i74 = iArr20[i72];
                                    int i75 = -i66;
                                    int i76 = i69;
                                    long j104 = j75 + (((long) iArr21[i69]) & 4294967295L) + (((long) ((i73 << i66) | (i70 >>> i75))) & 4294967295L);
                                    long j105 = j103 + (((long) iArr22[i76]) & 4294967295L) + (((long) ((i74 << i66) | (i71 >>> i75))) & 4294967295L);
                                    iArr21[i76] = (int) j104;
                                    j75 = j104 >>> 32;
                                    iArr22[i76] = (int) j105;
                                    j103 = j105 >>> 32;
                                    i69 = i76 + 1;
                                    i70 = i73;
                                    i71 = i74;
                                }
                            }
                            i6 = i16;
                        } else {
                            i4 = iA;
                            af4Var = af4Var3;
                            af4Var2 = af4Var4;
                            iArr2 = iArr14;
                            iArr3 = iArr13;
                            if (i35 == 0) {
                                long j106 = 0;
                                long j107 = 0;
                                int i77 = 0;
                                while (i77 <= i16) {
                                    int i78 = iArr15[i77];
                                    int i79 = i77;
                                    long j108 = j106 + (((long) iArr3[i79]) & 4294967295L);
                                    long j109 = ((long) i78) & 4294967295L;
                                    long j110 = (j107 + j109) - (((long) iArr2[i79]) & 4294967295L);
                                    int i80 = (int) j110;
                                    j107 = j110 >> 32;
                                    iArr15[i79] = i80;
                                    long j111 = (j108 - j109) - (((long) i80) & 4294967295L);
                                    iArr3[i79] = (int) j111;
                                    i77 = i79 + 1;
                                    j106 = j111 >> 32;
                                }
                            } else {
                                if (i35 < 32) {
                                    long j112 = 0;
                                    long j113 = 0;
                                    int i81 = 0;
                                    int i82 = 0;
                                    int i83 = 0;
                                    int i84 = 0;
                                    while (i81 <= i16) {
                                        int i85 = i81;
                                        int i86 = iArr15[i85];
                                        int i87 = i82;
                                        int i88 = -i35;
                                        int i89 = i35;
                                        long j114 = (j112 + (((long) iArr3[i85]) & 4294967295L)) - (((long) ((i86 << i35) | (i87 >>> i88))) & 4294967295L);
                                        int i90 = iArr2[i85];
                                        int i91 = i84;
                                        long j115 = (j113 + (((long) i86) & 4294967295L)) - (((long) ((i90 << i89) | (i83 >>> i88))) & 4294967295L);
                                        i84 = (int) j115;
                                        j113 = j115 >> 32;
                                        iArr15[i85] = i84;
                                        long j116 = j114 - (((long) ((i84 << i89) | (i91 >>> i88))) & 4294967295L);
                                        iArr3[i85] = (int) j116;
                                        j112 = j116 >> 32;
                                        i82 = i86;
                                        i81 = i85 + 1;
                                        i83 = i90;
                                        i35 = i89;
                                    }
                                } else {
                                    i5 = i35;
                                    System.arraycopy(iArr15, 0, iArr16, 0, i16);
                                    int i92 = i5 >>> 5;
                                    int i93 = i5 & 31;
                                    if (i93 == 0) {
                                        int i94 = i92;
                                        long j117 = 0;
                                        long j118 = 0;
                                        while (i94 <= i16) {
                                            int i95 = i94 - i92;
                                            long j119 = (j117 + (((long) iArr3[i94]) & 4294967295L)) - (((long) iArr16[i95]) & 4294967295L);
                                            long j120 = (j118 + (((long) iArr15[i94]) & 4294967295L)) - (((long) iArr2[i95]) & 4294967295L);
                                            iArr15[i94] = (int) j120;
                                            j118 = j120 >> 32;
                                            long j121 = j119 - (((long) iArr15[i95]) & 4294967295L);
                                            iArr3[i94] = (int) j121;
                                            j117 = j121 >> 32;
                                            i94++;
                                            i92 = i92;
                                        }
                                    } else {
                                        long j122 = 0;
                                        long j123 = 0;
                                        int i96 = i92;
                                        int i97 = 0;
                                        int i98 = 0;
                                        int i99 = 0;
                                        while (i96 <= i16) {
                                            int i100 = i96 - i92;
                                            int i101 = iArr16[i100];
                                            int i102 = i97;
                                            int i103 = -i93;
                                            int i104 = i16;
                                            long j124 = (j122 + (((long) iArr3[i96]) & 4294967295L)) - (((long) ((i101 << i93) | (i102 >>> i103))) & 4294967295L);
                                            int i105 = iArr2[i100];
                                            long j125 = (j123 + (((long) iArr15[i96]) & 4294967295L)) - (((long) ((i105 << i93) | (i98 >>> i103))) & 4294967295L);
                                            iArr15[i96] = (int) j125;
                                            j123 = j125 >> 32;
                                            int i106 = iArr15[i100];
                                            long j126 = j124 - (((long) ((i106 << i93) | (i99 >>> i103))) & 4294967295L);
                                            iArr3[i96] = (int) j126;
                                            j122 = j126 >> 32;
                                            i96++;
                                            i98 = i105;
                                            i99 = i106;
                                            i97 = i101;
                                            i16 = i104;
                                        }
                                    }
                                }
                                i6 = i16;
                                i7 = i5 >>> 5;
                                i8 = i5 & 31;
                                if (i8 == 0) {
                                    i12 = i7;
                                    j3 = 0;
                                    while (i12 <= 3) {
                                        long j127 = j75 + (((long) iArr21[i12]) & 4294967295L);
                                        long j128 = j3 + (((long) iArr22[i12]) & 4294967295L);
                                        int i107 = i12 - i7;
                                        long j129 = j127 - (((long) iArr19[i107]) & 4294967295L);
                                        int i108 = i12;
                                        long j130 = j128 - (((long) iArr20[i107]) & 4294967295L);
                                        iArr21[i108] = (int) j129;
                                        iArr22[i108] = (int) j130;
                                        j3 = j130 >> 32;
                                        int i109 = i108 + 1;
                                        j75 = j129 >> 32;
                                        i12 = i109;
                                        i7 = i7;
                                    }
                                } else {
                                    i9 = i7;
                                    j2 = 0;
                                    i10 = 0;
                                    i11 = 0;
                                    while (i9 <= 3) {
                                        int i110 = i9 - i7;
                                        int i111 = iArr19[i110];
                                        int i112 = iArr20[i110];
                                        int i113 = i10;
                                        int i114 = -i8;
                                        int i115 = (i112 << i8) | (i11 >>> i114);
                                        long j131 = (j75 + (((long) iArr21[i9]) & 4294967295L)) - (((long) ((i111 << i8) | (i113 >>> i114))) & 4294967295L);
                                        long j132 = (j2 + (((long) iArr22[i9]) & 4294967295L)) - (((long) i115) & 4294967295L);
                                        iArr21[i9] = (int) j131;
                                        j75 = j131 >> 32;
                                        iArr22[i9] = (int) j132;
                                        j2 = j132 >> 32;
                                        i9++;
                                        i11 = i112;
                                        i10 = i111;
                                        i8 = i8;
                                    }
                                }
                            }
                            i5 = i35;
                            i6 = i16;
                            i7 = i5 >>> 5;
                            i8 = i5 & 31;
                            if (i8 == 0) {
                                i12 = i7;
                                j3 = 0;
                                while (i12 <= 3) {
                                    long j1210 = j75 + (((long) iArr21[i12]) & 4294967295L);
                                    long j1211 = j3 + (((long) iArr22[i12]) & 4294967295L);
                                    int i1010 = i12 - i7;
                                    long j1212 = j1210 - (((long) iArr19[i1010]) & 4294967295L);
                                    int i1011 = i12;
                                    long j133 = j1211 - (((long) iArr20[i1010]) & 4294967295L);
                                    iArr21[i1011] = (int) j1212;
                                    iArr22[i1011] = (int) j133;
                                    j3 = j133 >> 32;
                                    int i1012 = i1011 + 1;
                                    j75 = j1212 >> 32;
                                    i12 = i1012;
                                    i7 = i7;
                                }
                            } else {
                                i9 = i7;
                                j2 = 0;
                                i10 = 0;
                                i11 = 0;
                                while (i9 <= 3) {
                                    int i116 = i9 - i7;
                                    int i117 = iArr19[i116];
                                    int i118 = iArr20[i116];
                                    int i119 = i10;
                                    int i1110 = -i8;
                                    int i1111 = (i118 << i8) | (i11 >>> i1110);
                                    long j134 = (j75 + (((long) iArr21[i9]) & 4294967295L)) - (((long) ((i117 << i8) | (i119 >>> i1110))) & 4294967295L);
                                    long j135 = (j2 + (((long) iArr22[i9]) & 4294967295L)) - (((long) i1111) & 4294967295L);
                                    iArr21[i9] = (int) j134;
                                    j75 = j134 >> 32;
                                    iArr22[i9] = (int) j135;
                                    j2 = j135 >> 32;
                                    i9++;
                                    i11 = i118;
                                    i10 = i117;
                                    i8 = i8;
                                }
                            }
                        }
                        int i120 = i6;
                        while (true) {
                            int i121 = iArr3[i120] - Integer.MIN_VALUE;
                            int i122 = iArr2[i120] - Integer.MIN_VALUE;
                            if (i121 < i122) {
                                int i123 = i4 >>> 5;
                                int i124 = i123;
                                while (i124 > 0 && iArr3[i124] == 0) {
                                    i124--;
                                }
                                iA = w8e.a(iArr3[i124]) + (i124 * 32);
                                iArr18 = iArr20;
                                iArr20 = iArr22;
                                iArr13 = iArr2;
                                iArr14 = iArr3;
                                i16 = i123;
                                iArr4 = iArr21;
                                break;
                            }
                            if (i121 > i122 || (i120 = i120 - 1) < 0) {
                                iArr4 = iArr19;
                                iArr18 = iArr22;
                                iA = i4;
                                iArr14 = iArr2;
                                iArr13 = iArr3;
                                i16 = i6;
                                iArr19 = iArr21;
                                break;
                            }
                        }
                        iArr21 = iArr19;
                        af4Var4 = af4Var2;
                        af4Var3 = af4Var;
                        i13 = 32;
                        iArr19 = iArr4;
                    }
                }
            }
        }
        return false;
    }

    public static void k(bf4[] bf4VarArr) {
        int length = bf4VarArr.length;
        int[] iArr = new int[length * 10];
        int[] iArr2 = new int[10];
        l3f.i(0, 0, bf4VarArr[0].c, iArr2);
        l3f.i(0, 0, iArr2, iArr);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= length) {
                break;
            }
            l3f.A(iArr2, bf4VarArr[i3].c, iArr2);
            l3f.i(0, i3 * 10, iArr2, iArr);
            i2 = i3;
        }
        l3f.b(iArr2, iArr2, iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        l3f.i(0, 0, iArr2, iArr3);
        l3f.G(iArr3);
        l3f.p(0, 0, iArr3, iArr4);
        l3f.p(5, 4, iArr3, iArr4);
        mre.l(l3f.b, iArr4, iArr4);
        l3f.l(0, 0, iArr4, iArr2);
        l3f.l(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & 16777215;
        int[] iArr5 = new int[10];
        while (i2 > 0) {
            int i4 = i2 - 1;
            l3f.i(i4 * 10, 0, iArr, iArr5);
            l3f.A(iArr5, iArr2, iArr5);
            l3f.A(iArr2, bf4VarArr[i2].c, iArr2);
            l3f.i(0, 0, iArr5, bf4VarArr[i2].c);
            i2 = i4;
        }
        l3f.i(0, 0, iArr2, bf4VarArr[0].c);
    }

    public static void l(bf4 bf4Var, bf4 bf4Var2, bf4 bf4Var3, af4 af4Var) {
        int[] iArr = bf4Var3.a;
        int[] iArr2 = bf4Var3.b;
        int[] iArr3 = af4Var.a;
        int[] iArr4 = af4Var.b;
        l3f.d(bf4Var.b, bf4Var.a, iArr2, iArr);
        l3f.d(bf4Var2.b, bf4Var2.a, iArr4, iArr3);
        l3f.A(iArr, iArr3, iArr);
        l3f.A(iArr2, iArr4, iArr2);
        l3f.A(bf4Var.d, bf4Var2.d, iArr3);
        l3f.A(iArr3, i, iArr3);
        int[] iArr5 = bf4Var.c;
        l3f.b(iArr5, iArr5, iArr4);
        l3f.A(iArr4, bf4Var2.c, iArr4);
        l3f.d(iArr2, iArr, iArr2, iArr);
        l3f.d(iArr4, iArr3, iArr4, iArr3);
        l3f.A(iArr, iArr2, bf4Var3.d);
        l3f.A(iArr3, iArr4, bf4Var3.c);
        l3f.A(iArr, iArr3, iArr);
        l3f.A(iArr2, iArr4, iArr2);
    }

    public static void m(boolean z, bf4 bf4Var, v7 v7Var, af4 af4Var) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = (int[]) v7Var.b;
        int[] iArr4 = (int[]) v7Var.c;
        int[] iArr5 = af4Var.a;
        int[] iArr6 = (int[]) v7Var.d;
        int[] iArr7 = (int[]) v7Var.e;
        int[] iArr8 = (int[]) v7Var.f;
        if (z) {
            iArr2 = iArr3;
            iArr = iArr4;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        l3f.d(iArr4, iArr3, iArr4, iArr3);
        l3f.A(iArr, bf4Var.a, iArr);
        l3f.A(iArr2, bf4Var.b, iArr2);
        l3f.A(iArr7, iArr8, iArr5);
        l3f.A(iArr5, bf4Var.c, iArr5);
        l3f.A(iArr6, bf4Var.d, iArr6);
        l3f.d(iArr4, iArr3, iArr8, iArr7);
        l3f.d(iArr6, iArr5, iArr2, iArr);
        l3f.A(iArr3, iArr4, iArr6);
        l3f.A(iArr3, iArr7, iArr3);
        l3f.A(iArr4, iArr8, iArr4);
    }

    public static void n(boolean z, cf4 cf4Var, v7 v7Var, af4 af4Var) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = (int[]) v7Var.b;
        int[] iArr4 = (int[]) v7Var.d;
        int[] iArr5 = (int[]) v7Var.c;
        int[] iArr6 = af4Var.a;
        int[] iArr7 = (int[]) v7Var.e;
        int[] iArr8 = (int[]) v7Var.f;
        if (z) {
            iArr2 = iArr3;
            iArr = iArr5;
        } else {
            iArr = iArr3;
            iArr2 = iArr5;
        }
        l3f.d(iArr5, iArr3, iArr5, iArr3);
        l3f.A(iArr, cf4Var.a, iArr);
        l3f.A(iArr2, cf4Var.b, iArr2);
        l3f.A(iArr7, iArr8, iArr6);
        l3f.A(iArr6, cf4Var.c, iArr6);
        l3f.d(iArr5, iArr3, iArr8, iArr7);
        l3f.d(iArr4, iArr6, iArr2, iArr);
        l3f.A(iArr3, iArr5, iArr4);
        l3f.A(iArr3, iArr7, iArr3);
        l3f.A(iArr5, iArr8, iArr5);
    }

    public static void o(v7 v7Var, bf4 bf4Var) {
        l3f.i(0, 0, (int[]) v7Var.b, bf4Var.a);
        l3f.i(0, 0, (int[]) v7Var.c, bf4Var.b);
        l3f.i(0, 0, (int[]) v7Var.d, bf4Var.c);
        l3f.A((int[]) v7Var.e, (int[]) v7Var.f, bf4Var.d);
    }

    public static void p(v7 v7Var) {
        int[] iArr = (int[]) v7Var.b;
        int[] iArr2 = (int[]) v7Var.c;
        int[] iArr3 = (int[]) v7Var.d;
        int[] iArr4 = (int[]) v7Var.e;
        int[] iArr5 = (int[]) v7Var.f;
        l3f.b(iArr, iArr2, iArr4);
        l3f.K(iArr, iArr);
        l3f.K(iArr2, iArr2);
        l3f.K(iArr3, iArr3);
        l3f.b(iArr3, iArr3, iArr3);
        l3f.d(iArr, iArr2, iArr5, iArr2);
        l3f.K(iArr4, iArr4);
        l3f.P(iArr5, iArr4, iArr4);
        l3f.b(iArr3, iArr2, iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        int i11 = i4 + (i3 >> 26);
        int i12 = i6 + (i5 >> 26);
        int i13 = i9 + (i8 >> 26);
        int i14 = iArr[9] + (i10 >> 26);
        int i15 = (i5 & 67108863) + (i11 >> 25);
        int i16 = i7 + (i12 >> 25);
        int i17 = (i10 & 67108863) + (i13 >> 25);
        int i18 = ((i14 >> 25) * 38) + i2;
        int i19 = (i3 & 67108863) + (i18 >> 26);
        int i20 = (i8 & 67108863) + (i16 >> 26);
        iArr[0] = i18 & 67108863;
        iArr[1] = i19 & 67108863;
        iArr[2] = (i11 & 33554431) + (i19 >> 26);
        iArr[3] = i15 & 67108863;
        iArr[4] = (i12 & 33554431) + (i15 >> 26);
        iArr[5] = i16 & 67108863;
        iArr[6] = i20 & 67108863;
        iArr[7] = (i13 & 33554431) + (i20 >> 26);
        iArr[8] = i17 & 67108863;
        iArr[9] = (i14 & 33554431) + (i17 >> 26);
        l3f.A(iArr, iArr2, iArr3);
        l3f.A(iArr, iArr4, iArr);
        l3f.A(iArr2, iArr5, iArr2);
    }

    public static void q(af4 af4Var, bf4[] bf4VarArr, af4 af4Var2) {
        bf4 bf4Var = new bf4();
        int[] iArr = af4Var.a;
        int i2 = 0;
        l3f.i(0, 0, iArr, bf4Var.a);
        int[] iArr2 = af4Var.b;
        l3f.i(0, 0, iArr2, bf4Var.b);
        l3f.H(bf4Var.c);
        l3f.A(iArr, iArr2, bf4Var.d);
        bf4 bf4Var2 = new bf4();
        l(bf4Var, bf4Var, bf4Var2, af4Var2);
        while (true) {
            bf4 bf4Var3 = new bf4();
            int[] iArr3 = new int[10];
            bf4Var3.a = iArr3;
            int[] iArr4 = new int[10];
            bf4Var3.b = iArr4;
            int[] iArr5 = new int[10];
            bf4Var3.c = iArr5;
            int[] iArr6 = new int[10];
            bf4Var3.d = iArr6;
            l3f.d(bf4Var.b, bf4Var.a, iArr4, iArr3);
            l3f.A(bf4Var.d, i, iArr5);
            int[] iArr7 = bf4Var.c;
            l3f.b(iArr7, iArr7, iArr6);
            bf4VarArr[i2] = bf4Var3;
            i2++;
            if (i2 == 4) {
                return;
            } else {
                l(bf4Var, bf4Var2, bf4Var, af4Var2);
            }
        }
    }

    public static void r() {
        synchronized (k) {
            try {
                if (n != null) {
                    return;
                }
                bf4[] bf4VarArr = new bf4[96];
                int i2 = 1;
                af4 af4Var = new af4(1);
                int i3 = 10;
                int[] iArr = new int[10];
                int[] iArr2 = new int[10];
                int[] iArr3 = d;
                l3f.i(0, 0, iArr3, iArr);
                int[] iArr4 = e;
                l3f.i(0, 0, iArr4, iArr2);
                bf4 bf4Var = new bf4();
                l3f.i(0, 0, iArr, bf4Var.a);
                l3f.i(0, 0, iArr2, bf4Var.b);
                l3f.H(bf4Var.c);
                l3f.A(iArr, iArr2, bf4Var.d);
                bf4VarArr[0] = bf4Var;
                bf4 bf4Var2 = new bf4();
                l(bf4Var, bf4Var, bf4Var2, af4Var);
                for (int i4 = 1; i4 < 16; i4++) {
                    bf4 bf4Var3 = new bf4();
                    int i5 = 0 + i4;
                    l(bf4VarArr[i5 - 1], bf4Var2, bf4Var3, af4Var);
                    bf4VarArr[i5] = bf4Var3;
                }
                int[] iArr5 = new int[10];
                int[] iArr6 = new int[10];
                l3f.i(0, 0, f, iArr5);
                l3f.i(0, 0, g, iArr6);
                bf4 bf4Var4 = new bf4();
                l3f.i(0, 0, iArr5, bf4Var4.a);
                l3f.i(0, 0, iArr6, bf4Var4.b);
                l3f.H(bf4Var4.c);
                l3f.A(iArr5, iArr6, bf4Var4.d);
                bf4VarArr[16] = bf4Var4;
                bf4 bf4Var5 = new bf4();
                l(bf4Var4, bf4Var4, bf4Var5, af4Var);
                for (int i6 = 1; i6 < 16; i6++) {
                    bf4 bf4Var6 = new bf4();
                    int i7 = 16 + i6;
                    l(bf4VarArr[i7 - 1], bf4Var5, bf4Var6, af4Var);
                    bf4VarArr[i7] = bf4Var6;
                }
                v7 v7Var = new v7(11);
                l3f.i(0, 0, iArr3, (int[]) v7Var.b);
                l3f.i(0, 0, iArr4, (int[]) v7Var.c);
                l3f.H((int[]) v7Var.d);
                l3f.i(0, 0, (int[]) v7Var.b, (int[]) v7Var.e);
                l3f.i(0, 0, (int[]) v7Var.c, (int[]) v7Var.f);
                int i8 = 4;
                bf4[] bf4VarArr2 = new bf4[4];
                for (int i9 = 0; i9 < 4; i9++) {
                    bf4VarArr2[i9] = new bf4();
                }
                bf4 bf4Var7 = new bf4();
                int i10 = 0;
                int i11 = 32;
                while (i10 < 8) {
                    int i12 = i2;
                    bf4 bf4Var8 = new bf4();
                    int i13 = 0;
                    while (i13 < i8) {
                        if (i13 == 0) {
                            o(v7Var, bf4Var8);
                        } else {
                            o(v7Var, bf4Var7);
                            l(bf4Var8, bf4Var7, bf4Var8, af4Var);
                        }
                        p(v7Var);
                        o(v7Var, bf4VarArr2[i13]);
                        if (i10 + i13 != i3) {
                            for (int i14 = i12; i14 < 8; i14++) {
                                p(v7Var);
                            }
                        }
                        i13++;
                        i8 = 4;
                    }
                    int[] iArr7 = bf4Var8.a;
                    l3f.F(iArr7, iArr7);
                    int[] iArr8 = bf4Var8.d;
                    l3f.F(iArr8, iArr8);
                    bf4VarArr[i11] = bf4Var8;
                    i11++;
                    for (int i15 = 0; i15 < 3; i15++) {
                        int i16 = i12 << i15;
                        int i17 = 0;
                        while (i17 < i16) {
                            bf4 bf4Var9 = new bf4();
                            bf4VarArr[i11] = bf4Var9;
                            l(bf4VarArr[i11 - i16], bf4VarArr2[i15], bf4Var9, af4Var);
                            i17++;
                            i11++;
                        }
                    }
                    i10++;
                    i2 = i12;
                    i3 = 10;
                    i8 = 4;
                }
                k(bf4VarArr);
                l = new cf4[16];
                for (int i18 = 0; i18 < 16; i18++) {
                    bf4 bf4Var10 = bf4VarArr[i18];
                    cf4 cf4Var = new cf4(0);
                    int[] iArr9 = bf4Var10.a;
                    l3f.A(iArr9, bf4Var10.c, iArr9);
                    int[] iArr10 = bf4Var10.b;
                    l3f.A(iArr10, bf4Var10.c, iArr10);
                    l3f.d(bf4Var10.b, bf4Var10.a, cf4Var.b, cf4Var.a);
                    l3f.A(bf4Var10.a, bf4Var10.b, cf4Var.c);
                    int[] iArr11 = cf4Var.c;
                    l3f.A(iArr11, j, iArr11);
                    l3f.G(cf4Var.a);
                    l3f.G(cf4Var.b);
                    l3f.G(cf4Var.c);
                    l[i18] = cf4Var;
                }
                m = new cf4[16];
                for (int i19 = 0; i19 < 16; i19++) {
                    bf4 bf4Var11 = bf4VarArr[16 + i19];
                    cf4 cf4Var2 = new cf4(0);
                    int[] iArr12 = bf4Var11.a;
                    l3f.A(iArr12, bf4Var11.c, iArr12);
                    int[] iArr13 = bf4Var11.b;
                    l3f.A(iArr13, bf4Var11.c, iArr13);
                    l3f.d(bf4Var11.b, bf4Var11.a, cf4Var2.b, cf4Var2.a);
                    l3f.A(bf4Var11.a, bf4Var11.b, cf4Var2.c);
                    int[] iArr14 = cf4Var2.c;
                    l3f.A(iArr14, j, iArr14);
                    l3f.G(cf4Var2.a);
                    l3f.G(cf4Var2.b);
                    l3f.G(cf4Var2.c);
                    m[i19] = cf4Var2;
                }
                n = new int[1920];
                int[] iArr15 = new int[10];
                int[] iArr16 = new int[10];
                int[] iArr17 = new int[10];
                int i20 = 0;
                for (int i21 = 32; i21 < 96; i21++) {
                    bf4 bf4Var12 = bf4VarArr[i21];
                    int[] iArr18 = bf4Var12.a;
                    l3f.A(iArr18, bf4Var12.c, iArr18);
                    int[] iArr19 = bf4Var12.b;
                    l3f.A(iArr19, bf4Var12.c, iArr19);
                    l3f.d(bf4Var12.b, bf4Var12.a, iArr16, iArr15);
                    l3f.A(bf4Var12.a, bf4Var12.b, iArr17);
                    l3f.A(iArr17, j, iArr17);
                    l3f.G(iArr15);
                    l3f.G(iArr16);
                    l3f.G(iArr17);
                    l3f.i(0, i20, iArr15, n);
                    l3f.i(0, i20 + 10, iArr16, n);
                    l3f.i(0, i20 + 20, iArr17, n);
                    i20 += 30;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void s(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b2 = (byte) (bArr2[31] & 127);
        bArr2[31] = b2;
        bArr2[31] = (byte) (b2 | 64);
    }

    public static iy7 t(k59 k59Var) throws EOFException {
        int i2 = Integer.parseInt(k59Var.x(Long.MAX_VALUE));
        long j2 = Long.parseLong(k59Var.x(Long.MAX_VALUE));
        long j3 = Long.parseLong(k59Var.x(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i3 = Integer.parseInt(k59Var.x(Long.MAX_VALUE));
        for (int i4 = 0; i4 < i3; i4++) {
            String strX = k59Var.x(Long.MAX_VALUE);
            int iM = d4b.M(strX, ':', 0, 6);
            if (iM == -1) {
                in3.m("Unexpected header: ".concat(strX));
                return null;
            }
            String string = d4b.p0(strX.substring(0, iM)).toString();
            String strSubstring = strX.substring(iM + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new iy7(i2, j2, j3, new cy7(bb7.s(linkedHashMap)), null, null);
    }

    public static void u(byte[] bArr, v7 v7Var) {
        char c2;
        int[] iArr = (int[]) v7Var.f;
        int[] iArr2 = (int[]) v7Var.e;
        int[] iArr3 = (int[]) v7Var.d;
        int[] iArr4 = (int[]) v7Var.c;
        int[] iArr5 = (int[]) v7Var.b;
        r();
        int i2 = 8;
        int[] iArr6 = new int[8];
        yxe.e(bArr, iArr6);
        int i3 = 0;
        int i4 = 1;
        long j2 = 4294967295L;
        long j3 = ((long) (-((~iArr6[0]) & 1))) & 4294967295L;
        long j4 = 0;
        int i5 = 0;
        while (i5 < 8) {
            int i6 = i4;
            long j5 = j3;
            long j6 = (((long) iArr6[i5]) & j2) + (((long) yxe.a[i5]) & j5) + j4;
            iArr6[i5] = (int) j6;
            j4 = j6 >>> 32;
            i5++;
            i3 = i3;
            i4 = i6;
            j3 = j5;
            j2 = 4294967295L;
        }
        int i7 = i3;
        int i8 = 8;
        int i9 = i4;
        while (true) {
            i8--;
            if (i8 < 0) {
                break;
            }
            int i10 = iArr6[i8];
            iArr6[i8] = (i9 << 31) | (i10 >>> 1);
            i9 = i10;
        }
        int i11 = i7;
        while (true) {
            c2 = 7;
            if (i11 >= 8) {
                break;
            }
            iArr6[i11] = wae.c(wae.c(wae.c(wae.c(iArr6[i11], 11141290, 7), 52428, 14), 15728880, 4), 65280, 8);
            i11++;
        }
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int[] iArr9 = new int[10];
        int[] iArr10 = new int[10];
        for (int i12 = i7; i12 < 10; i12++) {
            iArr5[i12] = i7;
        }
        l3f.H(iArr4);
        l3f.H(iArr3);
        for (int i13 = i7; i13 < 10; i13++) {
            iArr2[i13] = i7;
        }
        l3f.H(iArr);
        int i14 = 28;
        int i15 = i7;
        while (true) {
            int i16 = i7;
            while (i16 < i2) {
                int i17 = iArr6[i16] >>> i14;
                char c3 = c2;
                int i18 = (i17 >>> 3) & 1;
                int i19 = (i17 ^ (-i18)) & 7;
                int i20 = i16 * 240;
                int[] iArr11 = iArr6;
                for (int i21 = i7; i21 < 8; i21++) {
                    int i22 = ((i21 ^ i19) - 1) >> 31;
                    l3f.g(i22, i20, n, iArr7);
                    int i23 = i20;
                    l3f.g(i22, i20 + 10, n, iArr8);
                    l3f.g(i22, i23 + 20, n, iArr9);
                    i20 = i23 + 30;
                }
                int i24 = i15 ^ i18;
                l3f.h(iArr5, i24);
                l3f.h(iArr2, i24);
                l3f.d(iArr4, iArr5, iArr4, iArr5);
                l3f.A(iArr5, iArr7, iArr5);
                l3f.A(iArr4, iArr8, iArr4);
                l3f.A(iArr2, iArr, iArr10);
                l3f.A(iArr10, iArr9, iArr10);
                l3f.d(iArr4, iArr5, iArr, iArr2);
                l3f.d(iArr3, iArr10, iArr4, iArr5);
                l3f.A(iArr5, iArr4, iArr3);
                l3f.A(iArr5, iArr2, iArr5);
                l3f.A(iArr4, iArr, iArr4);
                i16++;
                i15 = i18;
                iArr6 = iArr11;
                c2 = c3;
                i2 = 8;
            }
            int[] iArr12 = iArr6;
            char c4 = c2;
            i14 -= 4;
            if (i14 < 0) {
                l3f.h(iArr5, i15);
                l3f.h(iArr2, i15);
                return;
            } else {
                p(v7Var);
                iArr6 = iArr12;
                c2 = c4;
                i2 = 8;
            }
        }
    }

    public static void v(iy7 iy7Var, j59 j59Var) {
        j59Var.c(iy7Var.a);
        j59Var.writeByte(10);
        j59Var.c(iy7Var.b);
        j59Var.writeByte(10);
        j59Var.c(iy7Var.c);
        j59Var.writeByte(10);
        Set<Map.Entry> setEntrySet = iy7Var.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        j59Var.c(size);
        j59Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                j59Var.L((String) entry.getKey());
                j59Var.L(":");
                j59Var.L(str);
                j59Var.writeByte(10);
            }
        }
    }

    public abstract byte[] a(byte[] bArr, tu5 tu5Var);

    public abstract tu5 b(byte[] bArr);

    public abstract cv c(byte[] bArr);

    public abstract byte[][] d(cv cvVar);
}
