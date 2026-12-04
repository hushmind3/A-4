package defpackage;

import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import androidx.core.content.FileProvider;
import java.io.File;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yxe {
    public static final int[] a = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};
    public static final int[] b = {-1424848535, -487721339, 580428573, 1745064566, -770181698, 1036971123, 461123738, -1582065343, 1268693629, -889041821, -731974758, 43769659, 0, 0, 0, 16777216};

    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        return (int) (j5 >>> 32);
    }

    public static int b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        return (int) (j5 >>> 32);
    }

    public static final vb8 c(c53 c53Var, String str) {
        dl2 dl2Var;
        Object next;
        String strH = c53Var.a.r0.h();
        if (strH != null && (dl2Var = (dl2) ((HashMap) c53Var.a.N0.i).get(strH)) != null) {
            g02 g02Var = dl2Var.c;
            str.getClass();
            Iterator it = g02Var.e().d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!x16.d(((ns1) next).a(), str));
            ns1 ns1Var = (ns1) next;
            if (ns1Var != null) {
                return new vb8(dl2Var, ns1Var);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(c53 c53Var, String str, mc3 mc3Var) {
        h53 h53Var;
        if (mc3Var instanceof h53) {
            h53Var = (h53) mc3Var;
            int i = h53Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h53Var.c = i - Integer.MIN_VALUE;
            } else {
                h53Var = new h53(mc3Var);
            }
        } else {
            h53Var = new h53(mc3Var);
        }
        Object objE = h53Var.b;
        int i2 = h53Var.c;
        if (i2 == 0) {
            ac5.d(objE);
            vb8 vb8VarC = c(c53Var, str);
            if (vb8VarC == null) {
                e2f e2fVar = zx5.d;
                return e2f.n("not_found");
            }
            ns1 ns1Var = (ns1) vb8VarC.b;
            if (ns1Var.a != ms1.a) {
                e2f e2fVar2 = zx5.d;
                return e2f.n("not_found");
            }
            pa2 pa2Var = ns1Var.b;
            if (pa2Var == null) {
                e2f e2fVar3 = zx5.d;
                return e2f.n("not_found");
            }
            k90 k90Var = c53Var.a.v0;
            h53Var.a = c53Var;
            h53Var.c = 1;
            objE = k90Var.e(pa2Var, h53Var);
            af3 af3Var = af3.a;
            if (objE == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c53Var = h53Var.a;
            ac5.d(objE);
        }
        File file = (File) objE;
        if (file == null) {
            e2f e2fVar4 = zx5.d;
            return e2f.n("load_failed");
        }
        Application application = c53Var.a.a;
        ClipboardManager clipboardManager = (ClipboardManager) application.getSystemService(ClipboardManager.class);
        if (clipboardManager == null) {
            e2f e2fVar5 = zx5.d;
            return e2f.n("load_failed");
        }
        clipboardManager.setPrimaryClip(ClipData.newUri(application.getContentResolver(), "", FileProvider.c(application, application.getPackageName() + ".attachment-capture", file)));
        return zx5.e;
    }

    public static void e(byte[] bArr, int[] iArr) {
        lqe.d(8, bArr, iArr);
    }

    public static boolean f(int[] iArr, int[] iArr2) {
        for (int i = 4; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] g(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            zq9.b();
            return null;
        }
        int[] iArr = new int[5];
        int i = 0;
        while (bigInteger.signum() != 0) {
            iArr[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i++;
        }
        return iArr;
    }

    public static boolean h(int[] iArr, int[] iArr2) {
        for (int i = 4; i >= 0; i--) {
            int i2 = iArr[i] ^ Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE ^ iArr2[i];
            if (i2 < i3) {
                return false;
            }
            if (i2 > i3) {
                return true;
            }
        }
        return true;
    }

    public static boolean i(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 5; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean j(int[] iArr) {
        for (int i = 0; i < 5; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j4 = ((long) iArr2[3]) & 4294967295L;
        long j5 = ((long) iArr2[4]) & 4294967295L;
        long j6 = ((long) iArr[0]) & 4294967295L;
        int i = 1;
        long j7 = j6 * j;
        iArr3[0] = (int) j7;
        char c = ' ';
        long j8 = (j7 >>> 32) + (j6 * j2);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (j6 * j3);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (j6 * j4);
        iArr3[3] = (int) j10;
        long j11 = (j6 * j5) + (j10 >>> 32);
        iArr3[4] = (int) j11;
        int i2 = 5;
        iArr3[5] = (int) (j11 >>> 32);
        while (true) {
            int i3 = i;
            if (i3 >= i2) {
                return;
            }
            long j12 = ((long) iArr[i3]) & 4294967295L;
            long j13 = (j12 * j) + (((long) iArr3[i3]) & 4294967295L);
            iArr3[i3] = (int) j13;
            i = i3 + 1;
            char c2 = c;
            long j14 = (j12 * j2) + (((long) iArr3[i]) & 4294967295L) + (j13 >>> c);
            iArr3[i] = (int) j14;
            int i4 = i3 + 2;
            long j15 = j5;
            long j16 = (j12 * j3) + (((long) iArr3[i4]) & 4294967295L) + (j14 >>> c2);
            iArr3[i4] = (int) j16;
            long j17 = j16 >>> c2;
            int i5 = i3 + 3;
            long j18 = (j12 * j4) + (((long) iArr3[i5]) & 4294967295L) + j17;
            iArr3[i5] = (int) j18;
            long j19 = j18 >>> c2;
            int i6 = i3 + 4;
            long j20 = (j12 * j15) + (((long) iArr3[i6]) & 4294967295L) + j19;
            iArr3[i6] = (int) j20;
            iArr3[i3 + 5] = (int) (j20 >>> c2);
            c = c2;
            j5 = j15;
            i2 = 5;
        }
    }

    public static int l(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = 0;
        long j = 4294967295L;
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = 0;
        while (i < 5) {
            long j8 = j;
            long j9 = ((long) iArr[i]) & j8;
            int i2 = i;
            long j10 = (j9 * j2) + (((long) iArr3[i]) & j8);
            iArr3[i2] = (int) j10;
            int i3 = i2 + 1;
            long j11 = (j9 * j3) + (((long) iArr3[i3]) & j8) + (j10 >>> 32);
            iArr3[i3] = (int) j11;
            int i4 = i2 + 2;
            long j12 = (j9 * j4) + (((long) iArr3[i4]) & j8) + (j11 >>> 32);
            iArr3[i4] = (int) j12;
            int i5 = i2 + 3;
            long j13 = (j9 * j5) + (((long) iArr3[i5]) & j8) + (j12 >>> 32);
            iArr3[i5] = (int) j13;
            int i6 = i2 + 4;
            long j14 = (j9 * j6) + (((long) iArr3[i6]) & j8) + (j13 >>> 32);
            iArr3[i6] = (int) j14;
            int i7 = i2 + 5;
            long j15 = j7 + (((long) iArr3[i7]) & j8) + (j14 >>> 32);
            iArr3[i7] = (int) j15;
            j7 = j15 >>> 32;
            j = j8;
            j2 = j2;
            i = i3;
        }
        return (int) j7;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(c53 c53Var, String str, mc3 mc3Var) {
        i53 i53Var;
        ns1 ns1Var;
        dl2 dl2Var;
        pa2 pa2Var;
        if (mc3Var instanceof i53) {
            i53Var = (i53) mc3Var;
            int i = i53Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                i53Var.e = i - Integer.MIN_VALUE;
            } else {
                i53Var = new i53(mc3Var);
            }
        } else {
            i53Var = new i53(mc3Var);
        }
        Object objE = i53Var.d;
        int i2 = i53Var.e;
        if (i2 == 0) {
            ac5.d(objE);
            vb8 vb8VarC = c(c53Var, str);
            if (vb8VarC == null) {
                e2f e2fVar = zx5.d;
                return e2f.n("not_found");
            }
            dl2 dl2Var2 = (dl2) vb8VarC.a;
            ns1Var = (ns1) vb8VarC.b;
            if (ns1Var.a == ms1.a) {
                e2f e2fVar2 = zx5.d;
                return e2f.n("not_found");
            }
            pa2 pa2Var2 = ns1Var.b;
            if (pa2Var2 == null) {
                e2f e2fVar3 = zx5.d;
                return e2f.n("not_found");
            }
            k90 k90Var = c53Var.a.v0;
            i53Var.a = dl2Var2;
            i53Var.b = ns1Var;
            i53Var.c = pa2Var2;
            i53Var.e = 1;
            objE = k90Var.e(pa2Var2, i53Var);
            af3 af3Var = af3.a;
            if (objE == af3Var) {
                return af3Var;
            }
            dl2Var = dl2Var2;
            pa2Var = pa2Var2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pa2Var = i53Var.c;
            ns1Var = i53Var.b;
            dl2Var = i53Var.a;
            ac5.d(objE);
        }
        File file = (File) objE;
        if (file == null) {
            e2f e2fVar4 = zx5.d;
            return e2f.n("load_failed");
        }
        ls1 ls1Var = dl2Var.e;
        ((androidx.compose.runtime.MutableState<Object>) ls1Var.a).setValue(new ks1(pa2Var, file, ns1Var.e));
        return zx5.e;
    }

    public static final zx5 n(c53 c53Var, String str) {
        c53Var.getClass();
        str.getClass();
        vb8 vb8VarC = c(c53Var, str);
        if (vb8VarC == null) {
            e2f e2fVar = zx5.d;
            return e2f.n("not_found");
        }
        dl2 dl2Var = (dl2) vb8VarC.a;
        ns1 ns1Var = (ns1) vb8VarC.b;
        String strH = dl2Var.b.g().b;
        if (strH == null && (strH = c53Var.a.r0.h()) == null) {
            e2f e2fVar2 = zx5.d;
            return e2f.n("not_found");
        }
        c73.v(c53Var, strH, ns1Var.f, 22);
        return zx5.e;
    }

    public static e4c o(String str) {
        String strGroup;
        if (str == null || d4b.P(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
            return null;
        }
        int i = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        if (strGroup2 == null) {
            return null;
        }
        int i2 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        if (strGroup3 == null) {
            return null;
        }
        int i3 = Integer.parseInt(strGroup3);
        String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
        strGroup4.getClass();
        return new e4c(i, i2, i3, strGroup4);
    }

    public static byte[] p(byte[] bArr) {
        long jC = ((long) lqe.c(bArr, 0)) & 4294967295L;
        long jB = ((long) (lqe.b(bArr, 4) << 4)) & 4294967295L;
        long jC2 = ((long) lqe.c(bArr, 7)) & 4294967295L;
        long jB2 = ((long) (lqe.b(bArr, 11) << 4)) & 4294967295L;
        long jC3 = ((long) lqe.c(bArr, 14)) & 4294967295L;
        long jB3 = ((long) (lqe.b(bArr, 18) << 4)) & 4294967295L;
        long jC4 = ((long) lqe.c(bArr, 21)) & 4294967295L;
        long jB4 = ((long) (lqe.b(bArr, 25) << 4)) & 4294967295L;
        long jC5 = ((long) lqe.c(bArr, 28)) & 4294967295L;
        long jB5 = ((long) (lqe.b(bArr, 32) << 4)) & 4294967295L;
        long jC6 = ((long) lqe.c(bArr, 35)) & 4294967295L;
        long jB6 = ((long) (lqe.b(bArr, 39) << 4)) & 4294967295L;
        long jC7 = ((long) lqe.c(bArr, 42)) & 4294967295L;
        long jB7 = ((long) (lqe.b(bArr, 46) << 4)) & 4294967295L;
        long jC8 = lqe.c(bArr, 49);
        long j = jC8 & 4294967295L;
        long jB8 = ((long) (lqe.b(bArr, 53) << 4)) & 4294967295L;
        long jC9 = lqe.c(bArr, 56);
        long jB9 = ((long) (lqe.b(bArr, 60) << 4)) & 4294967295L;
        long j2 = ((long) bArr[63]) & 255;
        long j3 = jB9 + ((jC9 & 4294967295L) >> 28);
        long j4 = jC9 & 268435455;
        long j5 = (jC7 - (j2 * (-6428113))) - (j3 * 5343);
        long j6 = (jC5 - (j3 * (-50998291))) - (j4 * 19280294);
        long j7 = ((jB5 - (j2 * (-50998291))) - (j3 * 19280294)) - (j4 * 127719000);
        long j8 = ((jC6 - (j2 * 19280294)) - (j3 * 127719000)) - (j4 * (-6428113));
        long j9 = ((jB6 - (j2 * 127719000)) - (j3 * (-6428113))) - (j4 * 5343);
        long j10 = jB8 + (j >> 28);
        long j11 = jC8 & 268435455;
        long j12 = j8 - (j10 * 5343);
        long j13 = (j7 - (j10 * (-6428113))) - (j11 * 5343);
        long j14 = (jB7 - (j2 * 5343)) + (j5 >> 28);
        long j15 = ((jC4 - (j10 * (-50998291))) - (j11 * 19280294)) - (j14 * 127719000);
        long j16 = (((jB4 - (j4 * (-50998291))) - (j10 * 19280294)) - (j11 * 127719000)) - (j14 * (-6428113));
        long j17 = ((j6 - (j10 * 127719000)) - (j11 * (-6428113))) - (j14 * 5343);
        long j18 = (j5 & 268435455) + (j9 >> 28);
        long j19 = (jC3 - (j14 * (-50998291))) - (j18 * 19280294);
        long j20 = ((jB3 - (j11 * (-50998291))) - (j14 * 19280294)) - (j18 * 127719000);
        long j21 = j16 - (j18 * 5343);
        long j22 = (j9 & 268435455) + (j12 >> 28);
        long j23 = (jB2 - (j18 * (-50998291))) - (j22 * 19280294);
        long j24 = (j15 - (j18 * (-6428113))) - (j22 * 5343);
        long j25 = (j12 & 268435455) + (j13 >> 28);
        long j26 = jB - (j25 * (-50998291));
        long j27 = (jC2 - (j22 * (-50998291))) - (j25 * 19280294);
        long j28 = j23 - (j25 * 127719000);
        long j29 = (j19 - (j22 * 127719000)) - (j25 * (-6428113));
        long j30 = (j20 - (j22 * (-6428113))) - (j25 * 5343);
        long j31 = j17 + (j21 >> 28);
        long j32 = j21 & 268435455;
        long j33 = (j13 & 268435455) + (j31 >> 28);
        long j34 = j31 & 268435455;
        long j35 = j34 >>> 27;
        long j36 = j33 + j35;
        long j37 = jC - (j36 * (-50998291));
        long j38 = j27 - (j36 * 127719000);
        long j39 = j28 - (j36 * (-6428113));
        long j40 = j29 - (j36 * 5343);
        long j41 = (j26 - (j36 * 19280294)) + (j37 >> 28);
        long j42 = j37 & 268435455;
        long j43 = j38 + (j41 >> 28);
        long j44 = j39 + (j43 >> 28);
        long j45 = j40 + (j44 >> 28);
        long j46 = j30 + (j45 >> 28);
        long j47 = j24 + (j46 >> 28);
        long j48 = j32 + (j47 >> 28);
        long j49 = j34 + (j48 >> 28);
        long j50 = (j49 >> 28) - j35;
        long j51 = j42 + (j50 & (-50998291));
        long j52 = (j41 & 268435455) + (j50 & 19280294) + (j51 >> 28);
        long j53 = (j43 & 268435455) + (j50 & 127719000) + (j52 >> 28);
        long j54 = (j44 & 268435455) + (j50 & (-6428113)) + (j53 >> 28);
        long j55 = (j45 & 268435455) + (j50 & 5343) + (j54 >> 28);
        long j56 = (j46 & 268435455) + (j55 >> 28);
        long j57 = (j47 & 268435455) + (j56 >> 28);
        long j58 = (j48 & 268435455) + (j57 >> 28);
        long j59 = (j49 & 268435455) + (j58 >> 28);
        long j60 = j58 & 268435455;
        byte[] bArr2 = new byte[32];
        lqe.f((j51 & 268435455) | ((j52 & 268435455) << 28), 0, bArr2);
        lqe.f((j53 & 268435455) | ((j54 & 268435455) << 28), 7, bArr2);
        lqe.f(((j56 & 268435455) << 28) | (j55 & 268435455), 14, bArr2);
        lqe.f((j60 << 28) | (j57 & 268435455), 21, bArr2);
        lqe.e(bArr2, (int) j59, 28);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0111  */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x0179  */
    /* JADX WARN: Code duplicated, block: B:86:0x0189  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ce, code lost:
    
        if (r1 == r12) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object q(defpackage.c53 r18, java.lang.String r19, defpackage.mc3 r20) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yxe.q(c53, java.lang.String, mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object r(c53 c53Var, String str, mc3 mc3Var) {
        k53 k53Var;
        if (mc3Var instanceof k53) {
            k53Var = (k53) mc3Var;
            int i = k53Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k53Var.c = i - Integer.MIN_VALUE;
            } else {
                k53Var = new k53(mc3Var);
            }
        } else {
            k53Var = new k53(mc3Var);
        }
        Object objE = k53Var.b;
        int i2 = k53Var.c;
        if (i2 == 0) {
            ac5.d(objE);
            vb8 vb8VarC = c(c53Var, str);
            if (vb8VarC == null) {
                e2f e2fVar = zx5.d;
                return e2f.n("not_found");
            }
            pa2 pa2Var = ((ns1) vb8VarC.b).b;
            if (pa2Var == null) {
                e2f e2fVar2 = zx5.d;
                return e2f.n("not_found");
            }
            k90 k90Var = c53Var.a.v0;
            k53Var.a = c53Var;
            k53Var.c = 1;
            objE = k90Var.e(pa2Var, k53Var);
            af3 af3Var = af3.a;
            if (objE == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c53Var = k53Var.a;
            ac5.d(objE);
        }
        File file = (File) objE;
        if (file == null) {
            e2f e2fVar3 = zx5.d;
            return e2f.n("load_failed");
        }
        androidx.activity.ComponentActivity wz2Var = c53Var.a.J;
        if (wz2Var == null) {
            e2f e2fVar4 = zx5.d;
            return e2f.n("no_scene");
        }
        mle.f(wz2Var, at2.j(file));
        return zx5.e;
    }

    public static void s(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & 4294967295L;
        int i = 10;
        int i2 = 0;
        int i3 = 4;
        while (true) {
            int i4 = i3 - 1;
            long j2 = ((long) iArr[i3]) & 4294967295L;
            long j3 = j2 * j2;
            iArr2[i - 1] = (i2 << 31) | ((int) (j3 >>> 33));
            i -= 2;
            iArr2[i] = (int) (j3 >>> 1);
            i2 = (int) j3;
            if (i4 <= 0) {
                long j4 = j * j;
                long j5 = (j4 >>> 33) | (((long) (i2 << 31)) & 4294967295L);
                iArr2[0] = (int) j4;
                int i5 = ((int) (j4 >>> 32)) & 1;
                long j6 = ((long) iArr[1]) & 4294967295L;
                long j7 = ((long) iArr2[2]) & 4294967295L;
                long j8 = (j6 * j) + j5;
                int i6 = (int) j8;
                iArr2[1] = i5 | (i6 << 1);
                long j9 = ((long) iArr[2]) & 4294967295L;
                long j10 = ((long) iArr2[3]) & 4294967295L;
                long j11 = ((long) iArr2[4]) & 4294967295L;
                long j12 = (j9 * j) + j7 + (j8 >>> 32);
                int i7 = (int) j12;
                iArr2[2] = (i7 << 1) | (i6 >>> 31);
                long jI = by8.i(j9, j6, j12 >>> 32, j10);
                long j13 = j11 + (jI >>> 32);
                long j14 = ((long) iArr[3]) & 4294967295L;
                long j15 = (((long) iArr2[5]) & 4294967295L) + (j13 >>> 32);
                long j16 = j13 & 4294967295L;
                long j17 = (((long) iArr2[6]) & 4294967295L) + (j15 >>> 32);
                long j18 = j15 & 4294967295L;
                long j19 = (j14 * j) + (jI & 4294967295L);
                int i8 = (int) j19;
                iArr2[3] = (i7 >>> 31) | (i8 << 1);
                int i9 = i8 >>> 31;
                long jI2 = by8.i(j14, j6, j19 >>> 32, j16);
                long jI3 = by8.i(j14, j9, jI2 >>> 32, j18);
                long j20 = j17 + (jI3 >>> 32);
                long j21 = ((long) iArr[4]) & 4294967295L;
                long j22 = (((long) iArr2[7]) & 4294967295L) + (j20 >>> 32);
                long j23 = j20 & 4294967295L;
                long j24 = (((long) iArr2[8]) & 4294967295L) + (j22 >>> 32);
                long j25 = (j21 * j) + (jI2 & 4294967295L);
                int i10 = (int) j25;
                iArr2[4] = i9 | (i10 << 1);
                int i11 = i10 >>> 31;
                long jI4 = by8.i(j21, j6, j25 >>> 32, jI3 & 4294967295L);
                long jI5 = by8.i(j21, j9, jI4 >>> 32, j23);
                long jI6 = by8.i(j21, j14, jI5 >>> 32, j22 & 4294967295L);
                long j26 = j24 + (jI6 >>> 32);
                int i12 = (int) jI4;
                iArr2[5] = (i12 << 1) | i11;
                int i13 = (int) jI5;
                iArr2[6] = (i12 >>> 31) | (i13 << 1);
                int i14 = i13 >>> 31;
                int i15 = (int) jI6;
                iArr2[7] = i14 | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) j26;
                iArr2[8] = i16 | (i17 << 1);
                iArr2[9] = ((iArr2[9] + ((int) (j26 >>> 32))) << 1) | (i17 >>> 31);
                return;
            }
            i3 = i4;
        }
    }

    public static int t(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        long j5 = ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L)) + (j4 >> 32);
        iArr3[4] = (int) j5;
        return (int) (j5 >> 32);
    }

    public static void u(int[] iArr, int[] iArr2) {
        long j = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j;
        long j2 = ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j >> 32);
        iArr2[1] = (int) j2;
        long j3 = ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j2 >> 32);
        iArr2[2] = (int) j3;
        long j4 = ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j3 >> 32);
        iArr2[3] = (int) j4;
        iArr2[4] = (int) (((((long) iArr2[4]) & 4294967295L) - (4294967295L & ((long) iArr[4]))) + (j4 >> 32));
    }

    public static BigInteger v(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                q1f.a(bArr, i2, (4 - i) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }
}
