package defpackage;

import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import java.security.MessageDigest;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cee {
    public static final ye4 a = new ye4(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final ze4 b = new ze4(new qp2(21, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    public static void a(ze4 ze4Var, ze4 ze4Var2, ye4 ye4Var) {
        long[] jArr = new long[10];
        qp2 qp2Var = ze4Var.a;
        long[] jArr2 = (long[]) qp2Var.b;
        qp2 qp2Var2 = ze4Var2.a;
        ofe.n(jArr2, (long[]) qp2Var2.c, (long[]) qp2Var2.b);
        long[] jArr3 = (long[]) qp2Var.c;
        ofe.m(jArr3, (long[]) qp2Var2.c, (long[]) qp2Var2.b);
        ofe.i(jArr3, jArr3, ye4Var.b);
        long[] jArr4 = (long[]) qp2Var.d;
        long[] jArr5 = (long[]) qp2Var.b;
        ofe.i(jArr4, jArr5, ye4Var.a);
        long[] jArr6 = ze4Var.b;
        ofe.i(jArr6, ze4Var2.b, ye4Var.c);
        System.arraycopy((long[]) qp2Var2.d, 0, jArr5, 0, 10);
        ofe.n(jArr, jArr5, jArr5);
        ofe.m(jArr5, jArr4, jArr3);
        ofe.n(jArr3, jArr4, jArr3);
        ofe.n(jArr4, jArr, jArr6);
        ofe.m(jArr6, jArr, jArr6);
    }

    public static void b(qp2 qp2Var, ze4 ze4Var) {
        long[] jArr = new long[10];
        qp2 qp2Var2 = ze4Var.a;
        long[] jArr2 = (long[]) qp2Var2.b;
        long[] jArr3 = (long[]) qp2Var.b;
        ofe.l(jArr2, jArr3);
        long[] jArr4 = (long[]) qp2Var2.d;
        long[] jArr5 = (long[]) qp2Var.c;
        ofe.l(jArr4, jArr5);
        long[] jArr6 = ze4Var.b;
        ofe.l(jArr6, (long[]) qp2Var.d);
        ofe.n(jArr6, jArr6, jArr6);
        long[] jArr7 = (long[]) qp2Var2.c;
        ofe.n(jArr7, jArr3, jArr5);
        ofe.l(jArr, jArr7);
        long[] jArr8 = (long[]) qp2Var2.b;
        ofe.n(jArr7, jArr4, jArr8);
        ofe.m(jArr4, jArr4, jArr8);
        ofe.m(jArr8, jArr, jArr7);
        ofe.m(jArr6, jArr6, jArr4);
    }

    public static int c(int i, int i2) {
        int i3 = (~(i ^ i2)) & 255;
        int i4 = i3 & (i3 << 4);
        int i5 = i4 & (i4 << 2);
        return ((i5 & (i5 << 1)) >> 7) & 1;
    }

    public static byte[] d(byte[] bArr) {
        MessageDigest messageDigest = (MessageDigest) xl4.e.a.C("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b2 = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b2;
        bArrDigest[31] = (byte) (b2 | 64);
        return bArrDigest;
    }

    public static ZoneId e() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        return zoneIdSystemDefault;
    }

    public static final float f(long j, float f, jz3 jz3Var) {
        float fC;
        long jB = olb.b(j);
        if (plb.a(jB, 4294967296L)) {
            if (jz3Var.d0() <= 1.05d) {
                return jz3Var.H0(j);
            }
            fC = olb.c(j) / olb.c(jz3Var.O(f));
        } else {
            if (!plb.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = olb.c(j);
        }
        return fC * f;
    }

    public static byte[] g(byte[] bArr) {
        byte[] bArr2 = new byte[64];
        for (int i = 0; i < 32; i++) {
            int i2 = i * 2;
            bArr2[i2] = (byte) (bArr[i] & 15);
            bArr2[i2 + 1] = (byte) (((bArr[i] & 255) >> 4) & 15);
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < 63) {
            byte b2 = (byte) (bArr2[i3] + i4);
            bArr2[i3] = b2;
            int i5 = (b2 + 8) >> 4;
            bArr2[i3] = (byte) (b2 - (i5 << 4));
            i3++;
            i4 = i5;
        }
        bArr2[63] = (byte) (bArr2[63] + i4);
        ze4 ze4Var = new ze4(0);
        ze4 ze4Var2 = new ze4(1);
        for (int i6 = 1; i6 < 64; i6 += 2) {
            ye4 ye4Var = new ye4();
            h(ye4Var, i6 / 2, bArr2[i6]);
            ze4.a(ze4Var2, ze4Var);
            a(ze4Var, ze4Var2, ye4Var);
        }
        qp2 qp2Var = new qp2(21);
        qp2.y(qp2Var, ze4Var);
        b(qp2Var, ze4Var);
        qp2.y(qp2Var, ze4Var);
        b(qp2Var, ze4Var);
        qp2.y(qp2Var, ze4Var);
        b(qp2Var, ze4Var);
        qp2.y(qp2Var, ze4Var);
        b(qp2Var, ze4Var);
        for (int i7 = 0; i7 < 64; i7 += 2) {
            ye4 ye4Var2 = new ye4();
            h(ye4Var2, i7 / 2, bArr2[i7]);
            ze4.a(ze4Var2, ze4Var);
            a(ze4Var, ze4Var2, ye4Var2);
        }
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        qp2 qp2Var2 = ze4Var.a;
        long[] jArr4 = (long[]) qp2Var2.b;
        long[] jArr5 = ze4Var.b;
        ofe.i(jArr, jArr4, jArr5);
        long[] jArr6 = (long[]) qp2Var2.c;
        long[] jArr7 = (long[]) qp2Var2.d;
        ofe.i(jArr2, jArr6, jArr7);
        ofe.i(jArr3, jArr7, jArr5);
        long[] jArr8 = new long[10];
        ofe.l(jArr8, jArr);
        long[] jArr9 = new long[10];
        ofe.l(jArr9, jArr2);
        long[] jArr10 = new long[10];
        ofe.l(jArr10, jArr3);
        long[] jArr11 = new long[10];
        ofe.l(jArr11, jArr10);
        long[] jArr12 = new long[10];
        ofe.m(jArr12, jArr9, jArr8);
        ofe.i(jArr12, jArr12, jArr10);
        long[] jArr13 = new long[10];
        ofe.i(jArr13, jArr8, jArr9);
        ofe.i(jArr13, jArr13, ef4.a);
        ofe.n(jArr13, jArr13, jArr11);
        ofe.j(jArr13, jArr13);
        if (!MessageDigest.isEqual(ofe.c(jArr12), ofe.c(jArr13))) {
            in3.j("arithmetic error in scalar multiplication");
            return null;
        }
        long[] jArr14 = new long[10];
        long[] jArr15 = new long[10];
        long[] jArr16 = new long[10];
        long[] jArr17 = new long[10];
        long[] jArr18 = new long[10];
        long[] jArr19 = new long[10];
        long[] jArr20 = new long[10];
        long[] jArr21 = new long[10];
        long[] jArr22 = new long[10];
        long[] jArr23 = new long[10];
        long[] jArr24 = new long[10];
        long[] jArr25 = new long[10];
        long[] jArr26 = new long[10];
        ofe.l(jArr17, jArr3);
        ofe.l(jArr26, jArr17);
        ofe.l(jArr25, jArr26);
        ofe.i(jArr18, jArr25, jArr3);
        ofe.i(jArr19, jArr18, jArr17);
        ofe.l(jArr25, jArr19);
        ofe.i(jArr20, jArr25, jArr18);
        ofe.l(jArr25, jArr20);
        ofe.l(jArr26, jArr25);
        ofe.l(jArr25, jArr26);
        ofe.l(jArr26, jArr25);
        ofe.l(jArr25, jArr26);
        ofe.i(jArr21, jArr25, jArr20);
        ofe.l(jArr25, jArr21);
        ofe.l(jArr26, jArr25);
        for (int i8 = 2; i8 < 10; i8 += 2) {
            ofe.l(jArr25, jArr26);
            ofe.l(jArr26, jArr25);
        }
        ofe.i(jArr22, jArr26, jArr21);
        ofe.l(jArr25, jArr22);
        ofe.l(jArr26, jArr25);
        for (int i9 = 2; i9 < 20; i9 += 2) {
            ofe.l(jArr25, jArr26);
            ofe.l(jArr26, jArr25);
        }
        ofe.i(jArr25, jArr26, jArr22);
        ofe.l(jArr26, jArr25);
        ofe.l(jArr25, jArr26);
        for (int i10 = 2; i10 < 10; i10 += 2) {
            ofe.l(jArr26, jArr25);
            ofe.l(jArr25, jArr26);
        }
        ofe.i(jArr23, jArr25, jArr21);
        ofe.l(jArr25, jArr23);
        ofe.l(jArr26, jArr25);
        for (int i11 = 2; i11 < 50; i11 += 2) {
            ofe.l(jArr25, jArr26);
            ofe.l(jArr26, jArr25);
        }
        ofe.i(jArr24, jArr26, jArr23);
        ofe.l(jArr26, jArr24);
        ofe.l(jArr25, jArr26);
        for (int i12 = 2; i12 < 100; i12 += 2) {
            ofe.l(jArr26, jArr25);
            ofe.l(jArr25, jArr26);
        }
        ofe.i(jArr26, jArr25, jArr24);
        ofe.l(jArr25, jArr26);
        ofe.l(jArr26, jArr25);
        for (int i13 = 2; i13 < 50; i13 += 2) {
            ofe.l(jArr25, jArr26);
            ofe.l(jArr26, jArr25);
        }
        ofe.i(jArr25, jArr26, jArr23);
        ofe.l(jArr26, jArr25);
        ofe.l(jArr25, jArr26);
        ofe.l(jArr26, jArr25);
        ofe.l(jArr25, jArr26);
        ofe.l(jArr26, jArr25);
        ofe.i(jArr14, jArr26, jArr19);
        ofe.i(jArr15, jArr, jArr14);
        ofe.i(jArr16, jArr2, jArr14);
        byte[] bArrC = ofe.c(jArr16);
        bArrC[31] = (byte) (bArrC[31] ^ ((ofe.c(jArr15)[0] & 1) << 7));
        return bArrC;
    }

    public static void h(ye4 ye4Var, int i, byte b2) {
        int i2 = (b2 & 255) >> 7;
        int i3 = b2 - (((-i2) & b2) << 1);
        ye4[][] ye4VarArr = ef4.b;
        ye4Var.a(ye4VarArr[i][0], c(i3, 1));
        ye4Var.a(ye4VarArr[i][1], c(i3, 2));
        ye4Var.a(ye4VarArr[i][2], c(i3, 3));
        ye4Var.a(ye4VarArr[i][3], c(i3, 4));
        ye4Var.a(ye4VarArr[i][4], c(i3, 5));
        ye4Var.a(ye4VarArr[i][5], c(i3, 6));
        ye4Var.a(ye4VarArr[i][6], c(i3, 7));
        ye4Var.a(ye4VarArr[i][7], c(i3, 8));
        long[] jArr = ye4Var.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        long[] jArr2 = ye4Var.a;
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
        long[] jArr3 = ye4Var.c;
        long[] jArrCopyOf3 = Arrays.copyOf(jArr3, 10);
        for (int i4 = 0; i4 < jArrCopyOf3.length; i4++) {
            jArrCopyOf3[i4] = -jArrCopyOf3[i4];
        }
        oze.b(i2, jArr2, jArrCopyOf);
        oze.b(i2, jArr, jArrCopyOf2);
        oze.b(i2, jArr3, jArrCopyOf3);
    }

    public static final void i(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(xqe.l(j)), i, i2, 33);
        }
    }

    public static final void j(Spannable spannable, long j, jz3 jz3Var, int i, int i2) {
        long jB = olb.b(j);
        if (plb.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(ic7.i(jz3Var.H0(j)), false), i, i2, 33);
        } else if (plb.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(olb.c(j)), i, i2, 33);
        }
    }

    public static final void k(Spannable spannable, l17 l17Var, int i, int i2) {
        if (l17Var != null) {
            ArrayList arrayList = new ArrayList(at2.e(l17Var, 10));
            Iterator it = l17Var.a.iterator();
            while (it.hasNext()) {
                arrayList.add(((k17) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    public static LocalDate l(long j) {
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(ZoneOffset.UTC).toLocalDate();
        localDate.getClass();
        return localDate;
    }
}
