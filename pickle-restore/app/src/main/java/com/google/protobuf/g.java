package com.google.protobuf;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.aw5;
import defpackage.aw7;
import defpackage.az4;
import defpackage.ba7;
import defpackage.cp4;
import defpackage.cs4;
import defpackage.cx5;
import defpackage.cx6;
import defpackage.d0d;
import defpackage.d57;
import defpackage.dgc;
import defpackage.fw0;
import defpackage.hyb;
import defpackage.i41;
import defpackage.in3;
import defpackage.ix5;
import defpackage.je3;
import defpackage.jgc;
import defpackage.jyb;
import defpackage.lgc;
import defpackage.lx5;
import defpackage.mg1;
import defpackage.mn5;
import defpackage.mq6;
import defpackage.n30;
import defpackage.o64;
import defpackage.oy7;
import defpackage.p2;
import defpackage.pda;
import defpackage.t97;
import defpackage.tr2;
import defpackage.tt9;
import defpackage.uu4;
import defpackage.xf6;
import defpackage.xu4;
import defpackage.y49;
import defpackage.y97;
import defpackage.yr4;
import defpackage.z3;
import defpackage.zl3;
import defpackage.zq9;
import defpackage.zx8;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements tt9 {
    public static final int[] o = new int[0];
    public static final Unsafe p;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final a e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final oy7 k;
    public final mq6 l;
    public final k m;
    public final ba7 n;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new p2(2));
        } catch (Throwable unused) {
            unsafe = null;
        }
        p = unsafe;
    }

    public g(int[] iArr, Object[] objArr, int i, int i2, a aVar, boolean z, int[] iArr2, int i3, int i4, oy7 oy7Var, mq6 mq6Var, k kVar, cs4 cs4Var, ba7 ba7Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = aVar instanceof e;
        this.g = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = oy7Var;
        this.l = mq6Var;
        this.m = kVar;
        this.e = aVar;
        this.n = ba7Var;
    }

    public static long A(int i) {
        return i & 1048575;
    }

    public static int B(Object obj, long j) {
        return ((Integer) jyb.j(obj, j)).intValue();
    }

    public static long C(Object obj, long j) {
        return ((Long) jyb.j(obj, j)).longValue();
    }

    public static Field L(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbR = je3.r("Field ", str, " for ");
            sbR.append(cls.getName());
            sbR.append(" not found. Known fields are ");
            sbR.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbR.toString());
        }
    }

    public static int R(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void U(int i, Object obj, zl3 zl3Var) throws CodedOutputStream$OutOfSpaceException {
        if (!(obj instanceof String)) {
            zl3Var.M(i, (i41) obj);
            return;
        }
        d dVar = (d) zl3Var.b;
        dVar.r(i, 2);
        dVar.q((String) obj);
    }

    public static void l(Object obj) {
        if (s(obj)) {
            return;
        }
        in3.n(mg1.h(obj, "Mutating immutable message: "));
    }

    public static int m(byte[] bArr, int i, int i2, jgc jgcVar, Class cls, n30 n30Var) {
        switch (jgcVar.ordinal()) {
            case 0:
                n30Var.c = Double.valueOf(Double.longBitsToDouble(d0d.l(bArr, i)));
                return i + 8;
            case 1:
                n30Var.c = Float.valueOf(Float.intBitsToFloat(d0d.k(bArr, i)));
                return i + 4;
            case 2:
            case 3:
                int iV = d0d.v(bArr, i, n30Var);
                n30Var.c = Long.valueOf(n30Var.b);
                return iV;
            case 4:
            case 12:
            case 13:
                int iT = d0d.t(bArr, i, n30Var);
                n30Var.c = Integer.valueOf(n30Var.a);
                return iT;
            case 5:
            case 15:
                n30Var.c = Long.valueOf(d0d.l(bArr, i));
                return i + 8;
            case 6:
            case 14:
                n30Var.c = Integer.valueOf(d0d.k(bArr, i));
                return i + 4;
            case 7:
                int iV2 = d0d.v(bArr, i, n30Var);
                n30Var.c = Boolean.valueOf(n30Var.b != 0);
                return iV2;
            case 8:
                return d0d.q(bArr, i, n30Var);
            case 9:
            default:
                cp4.h("unsupported field type.");
                return 0;
            case 10:
                return d0d.n(zx8.c.a(cls), bArr, i, i2, n30Var);
            case 11:
                return d0d.j(bArr, i, n30Var);
            case 16:
                int iT2 = d0d.t(bArr, i, n30Var);
                n30Var.c = Integer.valueOf(tr2.h(n30Var.a));
                return iT2;
            case 17:
                int iV3 = d0d.v(bArr, i, n30Var);
                n30Var.c = Long.valueOf(tr2.j(n30Var.b));
                return iV3;
        }
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof e) {
            return ((e) obj).j();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0321  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a8  */
    public static g z(y49 y49Var, oy7 oy7Var, mq6 mq6Var, k kVar, cs4 cs4Var, ba7 ba7Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        Object[] objArr;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i15;
        int i16;
        int i17;
        Field fieldL;
        int i18;
        char cCharAt9;
        int i19;
        Field fieldL2;
        Field fieldL3;
        int i20;
        char cCharAt10;
        int i21;
        int i22;
        char cCharAt11;
        int i23;
        int i24;
        char cCharAt12;
        int i25;
        int i26;
        char cCharAt13;
        if (!(y49Var instanceof y49)) {
            aw7.a();
            return null;
        }
        int i27 = 0;
        boolean z = (y49Var.d & 1) != 1;
        String str = y49Var.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (str.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt4 = str.charAt(i);
        if (iCharAt4 >= 55296) {
            int i30 = iCharAt4 & 8191;
            int i31 = 13;
            while (true) {
                i26 = i29 + 1;
                cCharAt13 = str.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i26;
            }
            iCharAt4 = i30 | (cCharAt13 << i31);
            i29 = i26;
        }
        if (iCharAt4 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            iCharAt3 = 0;
            iArr = o;
            i3 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt5 = str.charAt(i29);
            if (iCharAt5 >= 55296) {
                int i33 = iCharAt5 & 8191;
                int i34 = 13;
                while (true) {
                    i12 = i32 + 1;
                    cCharAt8 = str.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i12;
                }
                iCharAt5 = i33 | (cCharAt8 << i34);
                i32 = i12;
            }
            int i35 = i32 + 1;
            int iCharAt6 = str.charAt(i32);
            if (iCharAt6 >= 55296) {
                int i36 = iCharAt6 & 8191;
                int i37 = 13;
                while (true) {
                    i11 = i35 + 1;
                    cCharAt7 = str.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i11;
                }
                iCharAt6 = i36 | (cCharAt7 << i37);
                i35 = i11;
            }
            int i38 = i35 + 1;
            int iCharAt7 = str.charAt(i35);
            if (iCharAt7 >= 55296) {
                int i39 = iCharAt7 & 8191;
                int i40 = 13;
                while (true) {
                    i10 = i38 + 1;
                    cCharAt6 = str.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i10;
                }
                iCharAt7 = i39 | (cCharAt6 << i40);
                i38 = i10;
            }
            int i41 = i38 + 1;
            int iCharAt8 = str.charAt(i38);
            if (iCharAt8 >= 55296) {
                int i42 = iCharAt8 & 8191;
                int i43 = 13;
                while (true) {
                    i9 = i41 + 1;
                    cCharAt5 = str.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i9;
                }
                iCharAt8 = i42 | (cCharAt5 << i43);
                i41 = i9;
            }
            int i44 = i41 + 1;
            iCharAt = str.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & 8191;
                int i46 = 13;
                while (true) {
                    i8 = i44 + 1;
                    cCharAt4 = str.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i8;
                }
                iCharAt = i45 | (cCharAt4 << i46);
                i44 = i8;
            }
            int i47 = i44 + 1;
            iCharAt2 = str.charAt(i44);
            if (iCharAt2 >= 55296) {
                int i48 = iCharAt2 & 8191;
                int i49 = 13;
                while (true) {
                    i7 = i47 + 1;
                    cCharAt3 = str.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i7;
                }
                iCharAt2 = i48 | (cCharAt3 << i49);
                i47 = i7;
            }
            int i50 = i47 + 1;
            int iCharAt9 = str.charAt(i47);
            if (iCharAt9 >= 55296) {
                int i51 = iCharAt9 & 8191;
                int i52 = 13;
                while (true) {
                    i6 = i50 + 1;
                    cCharAt2 = str.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i6;
                }
                iCharAt9 = i51 | (cCharAt2 << i52);
                i50 = i6;
            }
            int i53 = i50 + 1;
            iCharAt3 = str.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = i53;
                int i56 = 13;
                while (true) {
                    i5 = i55 + 1;
                    cCharAt = str.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i56;
                    i56 += 13;
                    i55 = i5;
                }
                iCharAt3 = i54 | (cCharAt << i56);
                i53 = i5;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i2 = (iCharAt5 * 2) + iCharAt6;
            i3 = iCharAt7;
            i4 = iCharAt8;
            iArr = iArr2;
            i27 = iCharAt5;
            i29 = i53;
        }
        Object[] objArr2 = y49Var.c;
        Class<?> cls = y49Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        int i57 = i27;
        Object[] objArr3 = new Object[iCharAt * 2];
        int i58 = iCharAt2 + iCharAt3;
        int i59 = i58;
        int i60 = iCharAt3;
        int i61 = 0;
        int i62 = 0;
        while (i29 < length) {
            int i63 = i29 + 1;
            int iCharAt10 = str.charAt(i29);
            int i64 = length;
            if (iCharAt10 >= 55296) {
                int i65 = iCharAt10 & 8191;
                int i66 = i63;
                int i67 = 13;
                while (true) {
                    i24 = i66 + 1;
                    cCharAt12 = str.charAt(i66);
                    i25 = i65;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i65 = i25 | ((cCharAt12 & 8191) << i67);
                    i67 += 13;
                    i66 = i24;
                }
                iCharAt10 = i25 | (cCharAt12 << i67);
                i13 = i24;
            } else {
                i13 = i63;
            }
            int i68 = i13 + 1;
            int iCharAt11 = str.charAt(i13);
            int i69 = iCharAt10;
            if (iCharAt11 >= 55296) {
                int i70 = iCharAt11 & 8191;
                int i71 = i68;
                int i72 = 13;
                while (true) {
                    i22 = i71 + 1;
                    cCharAt11 = str.charAt(i71);
                    i23 = i70;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i70 = i23 | ((cCharAt11 & 8191) << i72);
                    i72 += 13;
                    i71 = i22;
                }
                iCharAt11 = i23 | (cCharAt11 << i72);
                i14 = i22;
            } else {
                i14 = i68;
            }
            int[] iArr4 = iArr3;
            int i73 = iCharAt11 & 255;
            int i74 = i3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i62] = i61;
                i62++;
            }
            Unsafe unsafe = p;
            int i75 = i4;
            if (i73 >= 51) {
                int i76 = i14 + 1;
                int iCharAt12 = str.charAt(i14);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i20 = i78 + 1;
                        cCharAt10 = str.charAt(i78);
                        i21 = i77;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 = i21 | ((cCharAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i20;
                    }
                    iCharAt12 = i21 | (cCharAt10 << i79);
                    i19 = i20;
                } else {
                    i19 = i76;
                }
                int i80 = iCharAt12;
                int i81 = i73 - 51;
                int i82 = i19;
                if (i81 == 9 || i81 == 17) {
                    objArr = objArr2;
                    objArr3[xf6.q(i61, 3, 2, 1)] = objArr[i2];
                    i2++;
                } else if (i81 != 12 || z) {
                    objArr = objArr2;
                } else {
                    objArr = objArr2;
                    objArr3[xf6.q(i61, 3, 2, 1)] = objArr[i2];
                    i2++;
                }
                int i83 = i80 * 2;
                Object obj = objArr[i83];
                if (obj instanceof Field) {
                    fieldL2 = (Field) obj;
                } else {
                    fieldL2 = L(cls, (String) obj);
                    objArr[i83] = fieldL2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldL2);
                int i84 = i83 + 1;
                Object obj2 = objArr[i84];
                if (obj2 instanceof Field) {
                    fieldL3 = (Field) obj2;
                } else {
                    fieldL3 = L(cls, (String) obj2);
                    objArr[i84] = fieldL3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL3);
                i17 = iObjectFieldOffset3;
                z = z;
                iArr = iArr;
                i15 = i82;
                i16 = 0;
            } else {
                objArr = objArr2;
                int i85 = i2 + 1;
                Field fieldL4 = L(cls, (String) objArr[i2]);
                if (i73 == 9 || i73 == 17) {
                    objArr3[xf6.q(i61, 3, 2, 1)] = fieldL4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        z = z;
                        iArr = iArr;
                        i2 += 2;
                        objArr3[xf6.q(i61, 3, 2, 1)] = objArr[i85];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        if (!z) {
                            z = z;
                            iArr = iArr;
                            i2 += 2;
                            objArr3[xf6.q(i61, 3, 2, 1)] = objArr[i85];
                        }
                    } else if (i73 == 50) {
                        int i86 = i60 + 1;
                        iArr[i60] = i61;
                        int i87 = (i61 / 3) * 2;
                        int i88 = i2 + 2;
                        objArr3[i87] = objArr[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr3[i87 + 1] = objArr[i88];
                            i2 += 3;
                            z = z;
                            iArr = iArr;
                            i60 = i86;
                        } else {
                            z = z;
                            i2 = i88;
                            i60 = i86;
                            iArr = iArr;
                        }
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                    if ((iCharAt11 & 4096) == 4096 || i73 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    } else {
                        i15 = i14 + 1;
                        int iCharAt13 = str.charAt(i14);
                        if (iCharAt13 >= 55296) {
                            int i89 = iCharAt13 & 8191;
                            int i90 = 13;
                            while (true) {
                                i18 = i15 + 1;
                                cCharAt9 = str.charAt(i15);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i89 |= (cCharAt9 & 8191) << i90;
                                i90 += 13;
                                i15 = i18;
                            }
                            iCharAt13 = i89 | (cCharAt9 << i90);
                            i15 = i18;
                        }
                        int i91 = (iCharAt13 / 32) + (i57 * 2);
                        Object obj3 = objArr[i91];
                        if (obj3 instanceof Field) {
                            fieldL = (Field) obj3;
                        } else {
                            fieldL = L(cls, (String) obj3);
                            objArr[i91] = fieldL;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL);
                        i16 = iCharAt13 % 32;
                    }
                    if (i73 >= 18 && i73 <= 49) {
                        iArr[i59] = iObjectFieldOffset;
                        i59++;
                    }
                    i17 = iObjectFieldOffset;
                }
                i2 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i15 = i14;
                    i16 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i15 = i14;
                    i16 = 0;
                }
                if (i73 >= 18) {
                    iArr[i59] = iObjectFieldOffset;
                    i59++;
                }
                i17 = iObjectFieldOffset;
            }
            int i92 = i61 + 1;
            iArr4[i61] = i69;
            int i93 = i61 + 2;
            String str2 = str;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i73 << 20) | i17;
            i61 += 3;
            iArr4[i93] = (i16 << 20) | iObjectFieldOffset2;
            i29 = i15;
            z = z;
            iArr3 = iArr4;
            length = i64;
            str = str2;
            i3 = i74;
            iArr = iArr;
            i4 = i75;
            objArr2 = objArr;
        }
        return new g(iArr3, objArr3, i3, i4, y49Var.a, z, iArr, iCharAt3, i58, oy7Var, mq6Var, kVar, cs4Var, ba7Var);
    }

    public final int D(Object obj, byte[] bArr, int i, int i2, int i3, long j, n30 n30Var) throws InvalidProtocolBufferException {
        int iM;
        Object objP = p(i3);
        Unsafe unsafe = p;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((y97) object).a) {
            y97 y97VarE = y97.b.e();
            ba7.b(y97VarE, object);
            unsafe.putObject(obj, j, y97VarE);
            object = y97VarE;
        }
        pda pdaVar = ((t97) objP).a;
        y97 y97Var = (y97) object;
        int iT = d0d.t(bArr, i, n30Var);
        int i4 = n30Var.a;
        if (i4 < 0 || i4 > i2 - iT) {
            throw InvalidProtocolBufferException.e();
        }
        int i5 = iT + i4;
        Object obj2 = pdaVar.c;
        Object obj3 = pdaVar.e;
        Object obj4 = obj2;
        Object obj5 = obj3;
        while (iT < i5) {
            int iS = iT + 1;
            int i6 = bArr[iT];
            if (i6 < 0) {
                iS = d0d.s(i6, bArr, iS, n30Var);
                i6 = n30Var.a;
            }
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i7 != 1) {
                if (i7 == 2) {
                    jgc jgcVar = (jgc) pdaVar.d;
                    if (i8 == jgcVar.b) {
                        iM = m(bArr, iS, i2, jgcVar, obj3.getClass(), n30Var);
                        obj5 = n30Var.c;
                        iT = iM;
                    }
                }
                iT = d0d.z(i6, bArr, iS, i2, n30Var);
            } else {
                jgc jgcVar2 = (jgc) pdaVar.b;
                if (i8 == jgcVar2.b) {
                    iM = m(bArr, iS, i2, jgcVar2, null, n30Var);
                    obj4 = n30Var.c;
                    iT = iM;
                } else {
                    iT = d0d.z(i6, bArr, iS, i2, n30Var);
                }
            }
        }
        if (iT != i5) {
            throw InvalidProtocolBufferException.d();
        }
        y97Var.put(obj4, obj5);
        return i5;
    }

    public final int E(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, n30 n30Var) throws InvalidProtocolBufferException {
        int i9;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = p;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(d0d.l(bArr, i))));
                int i10 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(d0d.k(bArr, i))));
                int i11 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iV = d0d.v(bArr, i, n30Var);
                unsafe.putObject(obj, j, Long.valueOf(n30Var.b));
                unsafe.putInt(obj, j2, i4);
                return iV;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iT = d0d.t(bArr, i, n30Var);
                unsafe.putObject(obj, j, Integer.valueOf(n30Var.a));
                unsafe.putInt(obj, j2, i4);
                return iT;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(d0d.l(bArr, i)));
                int i12 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(d0d.k(bArr, i)));
                int i13 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i13;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iV2 = d0d.v(bArr, i, n30Var);
                unsafe.putObject(obj, j, Boolean.valueOf(n30Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iV2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iT2 = d0d.t(bArr, i, n30Var);
                int i14 = n30Var.a;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!o.a.f(bArr, iT2, iT2 + i14)) {
                            throw InvalidProtocolBufferException.a();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iT2, i14, lx5.a));
                    iT2 += i14;
                }
                unsafe.putInt(obj, j2, i4);
                return iT2;
            case 60:
                i9 = i;
                if (i5 == 2) {
                    Object objY = y(i4, obj, i8);
                    int iY = d0d.y(objY, q(i8), bArr, i9, i2, n30Var);
                    Q(i4, obj, objY, i8);
                    return iY;
                }
                return i9;
            case 61:
                i9 = i;
                if (i5 == 2) {
                    int iJ = d0d.j(bArr, i9, n30Var);
                    unsafe.putObject(obj, j, n30Var.c);
                    unsafe.putInt(obj, j2, i4);
                    return iJ;
                }
                return i9;
            case 63:
                i9 = i;
                if (i5 == 0) {
                    int iT3 = d0d.t(bArr, i9, n30Var);
                    int i15 = n30Var.a;
                    o(i8);
                    unsafe.putObject(obj, j, Integer.valueOf(i15));
                    unsafe.putInt(obj, j2, i4);
                    return iT3;
                }
                return i9;
            case 66:
                i9 = i;
                if (i5 == 0) {
                    int iT4 = d0d.t(bArr, i9, n30Var);
                    unsafe.putObject(obj, j, Integer.valueOf(tr2.h(n30Var.a)));
                    unsafe.putInt(obj, j2, i4);
                    return iT4;
                }
                return i9;
            case 67:
                i9 = i;
                if (i5 == 0) {
                    int iV3 = d0d.v(bArr, i9, n30Var);
                    unsafe.putObject(obj, j, Long.valueOf(tr2.j(n30Var.b)));
                    unsafe.putInt(obj, j2, i4);
                    return iV3;
                }
                return i9;
            case 68:
                if (i5 == 3) {
                    Object objY2 = y(i4, obj, i8);
                    int iX = d0d.x(objY2, q(i8), bArr, i, i2, (i3 & (-8)) | 4, n30Var);
                    Q(i4, obj, objY2, i8);
                    return iX;
                }
            default:
                return i;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 10201. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int F(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.n30 r32) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.F(java.lang.Object, byte[], int, int, int, n30):int");
    }

    public final int G(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j, int i6, long j2, n30 n30Var) throws InvalidProtocolBufferException {
        int iT;
        int i7;
        int i8;
        int iU;
        Unsafe unsafe = p;
        ix5 ix5VarD = (ix5) unsafe.getObject(obj, j2);
        if (!((z3) ix5VarD).a) {
            int size = ix5VarD.size();
            ix5VarD = ix5VarD.d(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, ix5VarD);
        }
        ix5 ix5Var = ix5VarD;
        switch (i6) {
            case 18:
            case 35:
                if (i4 == 2) {
                    o64 o64Var = (o64) ix5Var;
                    int iT2 = d0d.t(bArr, i, n30Var);
                    int i9 = n30Var.a + iT2;
                    while (iT2 < i9) {
                        o64Var.c(Double.longBitsToDouble(d0d.l(bArr, iT2)));
                        iT2 += 8;
                    }
                    if (iT2 == i9) {
                        return iT2;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 != 1) {
                    return i;
                }
                o64 o64Var2 = (o64) ix5Var;
                o64Var2.c(Double.longBitsToDouble(d0d.l(bArr, i)));
                int i10 = i + 8;
                while (i10 < i2) {
                    int iT3 = d0d.t(bArr, i10, n30Var);
                    if (i3 != n30Var.a) {
                        return i10;
                    }
                    o64Var2.c(Double.longBitsToDouble(d0d.l(bArr, iT3)));
                    i10 = iT3 + 8;
                }
                return i10;
            case 19:
            case 36:
                if (i4 == 2) {
                    az4 az4Var = (az4) ix5Var;
                    int iT4 = d0d.t(bArr, i, n30Var);
                    int i11 = n30Var.a + iT4;
                    while (iT4 < i11) {
                        az4Var.c(Float.intBitsToFloat(d0d.k(bArr, iT4)));
                        iT4 += 4;
                    }
                    if (iT4 == i11) {
                        return iT4;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 != 5) {
                    return i;
                }
                az4 az4Var2 = (az4) ix5Var;
                az4Var2.c(Float.intBitsToFloat(d0d.k(bArr, i)));
                int i12 = i + 4;
                while (i12 < i2) {
                    int iT5 = d0d.t(bArr, i12, n30Var);
                    if (i3 != n30Var.a) {
                        return i12;
                    }
                    az4Var2.c(Float.intBitsToFloat(d0d.k(bArr, iT5)));
                    i12 = iT5 + 4;
                }
                return i12;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i4 == 2) {
                    d57 d57Var = (d57) ix5Var;
                    int iT6 = d0d.t(bArr, i, n30Var);
                    int i13 = n30Var.a + iT6;
                    while (iT6 < i13) {
                        iT6 = d0d.v(bArr, iT6, n30Var);
                        d57Var.c(n30Var.b);
                    }
                    if (iT6 == i13) {
                        return iT6;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 != 0) {
                    return i;
                }
                d57 d57Var2 = (d57) ix5Var;
                int iV = d0d.v(bArr, i, n30Var);
                d57Var2.c(n30Var.b);
                while (iV < i2) {
                    int iT7 = d0d.t(bArr, iV, n30Var);
                    if (i3 != n30Var.a) {
                        return iV;
                    }
                    iV = d0d.v(bArr, iT7, n30Var);
                    d57Var2.c(n30Var.b);
                }
                return iV;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
            case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
            case 39:
            case 43:
                iT = i;
                if (i4 == 2) {
                    aw5 aw5Var = (aw5) ix5Var;
                    int iT8 = d0d.t(bArr, i, n30Var);
                    int i14 = n30Var.a + iT8;
                    while (iT8 < i14) {
                        iT8 = d0d.t(bArr, iT8, n30Var);
                        aw5Var.c(n30Var.a);
                    }
                    if (iT8 == i14) {
                        return iT8;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 == 0) {
                    return d0d.u(i3, bArr, iT, i2, ix5Var, n30Var);
                }
                break;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
            case 40:
            case 46:
                iT = i;
                if (i4 == 2) {
                    d57 d57Var3 = (d57) ix5Var;
                    int iT9 = d0d.t(bArr, i, n30Var);
                    int i15 = n30Var.a + iT9;
                    while (iT9 < i15) {
                        d57Var3.c(d0d.l(bArr, iT9));
                        iT9 += 8;
                    }
                    if (iT9 == i15) {
                        return iT9;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 == 1) {
                    d57 d57Var4 = (d57) ix5Var;
                    d57Var4.c(d0d.l(bArr, i));
                    while (true) {
                        i7 = iT + 8;
                        if (i7 < i2) {
                            iT = d0d.t(bArr, i7, n30Var);
                            if (i3 == n30Var.a) {
                                d57Var4.c(d0d.l(bArr, iT));
                            }
                        }
                    }
                    return i7;
                }
                break;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
            case 31:
            case 41:
            case 45:
                iT = i;
                if (i4 == 2) {
                    aw5 aw5Var2 = (aw5) ix5Var;
                    int iT10 = d0d.t(bArr, i, n30Var);
                    int i16 = n30Var.a + iT10;
                    while (iT10 < i16) {
                        aw5Var2.c(d0d.k(bArr, iT10));
                        iT10 += 4;
                    }
                    if (iT10 == i16) {
                        return iT10;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 == 5) {
                    aw5 aw5Var3 = (aw5) ix5Var;
                    aw5Var3.c(d0d.k(bArr, i));
                    while (true) {
                        i8 = iT + 4;
                        if (i8 < i2) {
                            iT = d0d.t(bArr, i8, n30Var);
                            if (i3 == n30Var.a) {
                                aw5Var3.c(d0d.k(bArr, iT));
                            }
                        }
                    }
                    return i8;
                }
                break;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
            case 42:
                iT = i;
                if (i4 == 2) {
                    fw0 fw0Var = (fw0) ix5Var;
                    int iT11 = d0d.t(bArr, i, n30Var);
                    int i17 = n30Var.a + iT11;
                    while (iT11 < i17) {
                        iT11 = d0d.v(bArr, iT11, n30Var);
                        fw0Var.c(n30Var.b != 0);
                    }
                    if (iT11 == i17) {
                        return iT11;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 == 0) {
                    fw0 fw0Var2 = (fw0) ix5Var;
                    int iV2 = d0d.v(bArr, i, n30Var);
                    fw0Var2.c(n30Var.b != 0);
                    while (iV2 < i2) {
                        int iT12 = d0d.t(bArr, iV2, n30Var);
                        if (i3 != n30Var.a) {
                            return iV2;
                        }
                        iV2 = d0d.v(bArr, iT12, n30Var);
                        fw0Var2.c(n30Var.b != 0);
                    }
                    return iV2;
                }
                break;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                iT = i;
                if (i4 == 2) {
                    if ((j & 536870912) == 0) {
                        int iT13 = d0d.t(bArr, i, n30Var);
                        int i18 = n30Var.a;
                        if (i18 < 0) {
                            throw InvalidProtocolBufferException.c();
                        }
                        if (i18 == 0) {
                            ix5Var.add("");
                        } else {
                            ix5Var.add(new String(bArr, iT13, i18, lx5.a));
                            iT13 += i18;
                        }
                        while (iT13 < i2) {
                            int iT14 = d0d.t(bArr, iT13, n30Var);
                            if (i3 != n30Var.a) {
                                return iT13;
                            }
                            iT13 = d0d.t(bArr, iT14, n30Var);
                            int i19 = n30Var.a;
                            if (i19 < 0) {
                                throw InvalidProtocolBufferException.c();
                            }
                            if (i19 == 0) {
                                ix5Var.add("");
                            } else {
                                ix5Var.add(new String(bArr, iT13, i19, lx5.a));
                                iT13 += i19;
                            }
                        }
                        return iT13;
                    }
                    int iT15 = d0d.t(bArr, i, n30Var);
                    int i20 = n30Var.a;
                    if (i20 < 0) {
                        throw InvalidProtocolBufferException.c();
                    }
                    if (i20 == 0) {
                        ix5Var.add("");
                    } else {
                        int i21 = iT15 + i20;
                        if (!o.a.f(bArr, iT15, i21)) {
                            throw InvalidProtocolBufferException.a();
                        }
                        ix5Var.add(new String(bArr, iT15, i20, lx5.a));
                        iT15 = i21;
                    }
                    while (iT15 < i2) {
                        int iT16 = d0d.t(bArr, iT15, n30Var);
                        if (i3 != n30Var.a) {
                            return iT15;
                        }
                        iT15 = d0d.t(bArr, iT16, n30Var);
                        int i22 = n30Var.a;
                        if (i22 < 0) {
                            throw InvalidProtocolBufferException.c();
                        }
                        if (i22 == 0) {
                            ix5Var.add("");
                        } else {
                            int i23 = iT15 + i22;
                            if (!o.a.f(bArr, iT15, i23)) {
                                throw InvalidProtocolBufferException.a();
                            }
                            ix5Var.add(new String(bArr, iT15, i22, lx5.a));
                            iT15 = i23;
                        }
                    }
                    return iT15;
                }
                break;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return i4 == 2 ? d0d.o(q(i5), i3, bArr, i, i2, ix5Var, n30Var) : i;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                if (i4 != 2) {
                    return i;
                }
                int iT17 = d0d.t(bArr, i, n30Var);
                int i24 = n30Var.a;
                if (i24 < 0) {
                    throw InvalidProtocolBufferException.c();
                }
                if (i24 > bArr.length - iT17) {
                    throw InvalidProtocolBufferException.e();
                }
                if (i24 == 0) {
                    ix5Var.add(i41.b);
                } else {
                    ix5Var.add(i41.f(bArr, iT17, i24));
                    iT17 += i24;
                }
                while (iT17 < i2) {
                    int iT18 = d0d.t(bArr, iT17, n30Var);
                    if (i3 != n30Var.a) {
                        return iT17;
                    }
                    iT17 = d0d.t(bArr, iT18, n30Var);
                    int i25 = n30Var.a;
                    if (i25 < 0) {
                        throw InvalidProtocolBufferException.c();
                    }
                    if (i25 > bArr.length - iT17) {
                        throw InvalidProtocolBufferException.e();
                    }
                    if (i25 == 0) {
                        ix5Var.add(i41.b);
                    } else {
                        ix5Var.add(i41.f(bArr, iT17, i25));
                        iT17 += i25;
                    }
                }
                return iT17;
            case 30:
            case 44:
                if (i4 == 2) {
                    aw5 aw5Var4 = (aw5) ix5Var;
                    iU = d0d.t(bArr, i, n30Var);
                    int i26 = n30Var.a + iU;
                    while (iU < i26) {
                        iU = d0d.t(bArr, iU, n30Var);
                        aw5Var4.c(n30Var.a);
                    }
                    if (iU != i26) {
                        throw InvalidProtocolBufferException.e();
                    }
                } else {
                    if (i4 != 0) {
                        return i;
                    }
                    iU = d0d.u(i3, bArr, i, i2, ix5Var, n30Var);
                }
                o(i5);
                Class cls = i.a;
                return iU;
            case 33:
            case 47:
                if (i4 == 2) {
                    aw5 aw5Var5 = (aw5) ix5Var;
                    int iT19 = d0d.t(bArr, i, n30Var);
                    int i27 = n30Var.a + iT19;
                    while (iT19 < i27) {
                        iT19 = d0d.t(bArr, iT19, n30Var);
                        aw5Var5.c(tr2.h(n30Var.a));
                    }
                    if (iT19 == i27) {
                        return iT19;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 != 0) {
                    return i;
                }
                aw5 aw5Var6 = (aw5) ix5Var;
                int iT20 = d0d.t(bArr, i, n30Var);
                aw5Var6.c(tr2.h(n30Var.a));
                while (iT20 < i2) {
                    int iT21 = d0d.t(bArr, iT20, n30Var);
                    if (i3 != n30Var.a) {
                        return iT20;
                    }
                    iT20 = d0d.t(bArr, iT21, n30Var);
                    aw5Var6.c(tr2.h(n30Var.a));
                }
                return iT20;
            case 34:
            case 48:
                if (i4 == 2) {
                    d57 d57Var5 = (d57) ix5Var;
                    int iT22 = d0d.t(bArr, i, n30Var);
                    int i28 = n30Var.a + iT22;
                    while (iT22 < i28) {
                        iT22 = d0d.v(bArr, iT22, n30Var);
                        d57Var5.c(tr2.j(n30Var.b));
                    }
                    if (iT22 == i28) {
                        return iT22;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                if (i4 != 0) {
                    return i;
                }
                d57 d57Var6 = (d57) ix5Var;
                int iV3 = d0d.v(bArr, i, n30Var);
                d57Var6.c(tr2.j(n30Var.b));
                while (iV3 < i2) {
                    int iT23 = d0d.t(bArr, iV3, n30Var);
                    if (i3 != n30Var.a) {
                        return iV3;
                    }
                    iV3 = d0d.v(bArr, iT23, n30Var);
                    d57Var6.c(tr2.j(n30Var.b));
                }
                return iV3;
            case 49:
                if (i4 == 3) {
                    tt9 tt9VarQ = q(i5);
                    int i29 = (i3 & (-8)) | 4;
                    int iM = d0d.m(tt9VarQ, bArr, i, i2, i29, n30Var);
                    tt9 tt9Var = tt9VarQ;
                    int i30 = i29;
                    ix5Var.add(n30Var.c);
                    while (iM < i2) {
                        int iT24 = d0d.t(bArr, iM, n30Var);
                        if (i3 != n30Var.a) {
                            return iM;
                        }
                        tt9 tt9Var2 = tt9Var;
                        int i31 = i30;
                        iM = d0d.m(tt9Var2, bArr, iT24, i2, i31, n30Var);
                        ix5Var.add(n30Var.c);
                        tt9Var = tt9Var2;
                        i30 = i31;
                    }
                    return iM;
                }
            default:
                return i;
        }
        return iT;
    }

    public final void H(Object obj, long j, c cVar, tt9 tt9Var, yr4 yr4Var) throws InvalidProtocolBufferException {
        int iL;
        List listC = this.l.c(obj, j);
        b bVar = cVar.a;
        int i = cVar.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            e eVarD = tt9Var.d();
            cVar.c(eVarD, tt9Var, yr4Var);
            tt9Var.b(eVarD);
            listC.add(eVarD);
            if (bVar.l() || cVar.d != 0) {
                return;
            } else {
                iL = bVar.L();
            }
        } while (iL == i);
        cVar.d = iL;
    }

    public final void I(Object obj, int i, c cVar, tt9 tt9Var, yr4 yr4Var) throws InvalidProtocolBufferException {
        int iL;
        List listC = this.l.c(obj, i & 1048575);
        b bVar = cVar.a;
        int i2 = cVar.b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            e eVarD = tt9Var.d();
            cVar.d(eVarD, tt9Var, yr4Var);
            tt9Var.b(eVarD);
            listC.add(eVarD);
            if (bVar.l() || cVar.d != 0) {
                return;
            } else {
                iL = bVar.L();
            }
        } while (iL == i2);
        cVar.d = iL;
    }

    public final void J(Object obj, int i, c cVar) {
        if ((536870912 & i) != 0) {
            jyb.q(obj, i & 1048575, cVar.v());
        } else if (this.f) {
            jyb.q(obj, i & 1048575, cVar.t());
        } else {
            jyb.q(obj, i & 1048575, cVar.f());
        }
    }

    public final void K(Object obj, int i, c cVar) throws InvalidProtocolBufferException {
        boolean z = (536870912 & i) != 0;
        mq6 mq6Var = this.l;
        if (z) {
            cVar.u(mq6Var.c(obj, i & 1048575), true);
        } else {
            cVar.u(mq6Var.c(obj, i & 1048575), false);
        }
    }

    public final void M(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        jyb.o(j, obj, (1 << (i2 >>> 20)) | jyb.h(obj, j));
    }

    public final void N(int i, Object obj, int i2) {
        jyb.o(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int O(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void P(int i, Object obj, Object obj2) {
        p.putObject(obj, S(i) & 1048575, obj2);
        M(i, obj);
    }

    public final void Q(int i, Object obj, Object obj2, int i2) {
        p.putObject(obj, S(i2) & 1048575, obj2);
        N(i, obj, i2);
    }

    public final int S(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0153  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:52:0x0171  */
    /* JADX WARN: Code duplicated, block: B:53:0x0182  */
    /* JADX WARN: Code duplicated, block: B:54:0x0189  */
    /* JADX WARN: Code duplicated, block: B:56:0x0192  */
    /* JADX WARN: Code duplicated, block: B:58:0x0196  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x01be  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x0200  */
    /* JADX WARN: Code duplicated, block: B:73:0x0207  */
    /* JADX WARN: Code duplicated, block: B:74:0x020d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0213  */
    /* JADX WARN: Code duplicated, block: B:76:0x021e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0229  */
    /* JADX WARN: Code duplicated, block: B:78:0x0234  */
    /* JADX WARN: Code duplicated, block: B:79:0x023b  */
    /* JADX WARN: Code duplicated, block: B:84:0x015c A[SYNTHETIC] */
    public final void T(zl3 zl3Var, int i, Object obj, int i2) throws CodedOutputStream$OutOfSpaceException {
        int iJ;
        int size;
        int i3;
        int i4;
        int iH;
        int size2;
        int i5;
        if (obj != null) {
            Object objP = p(i2);
            this.n.getClass();
            pda pdaVar = ((t97) objP).a;
            jgc jgcVar = (jgc) pdaVar.d;
            jgc jgcVar2 = (jgc) pdaVar.b;
            d dVar = (d) zl3Var.b;
            for (Map.Entry entry : ((y97) obj).entrySet()) {
                dVar.r(i, 2);
                Object key = entry.getKey();
                Object value = entry.getValue();
                int i6 = uu4.c;
                int iH2 = d.h(1);
                dgc dgcVar = jgc.d;
                if (jgcVar2 == dgcVar) {
                    iH2 *= 2;
                }
                int iJ2 = 8;
                switch (jgcVar2.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        iJ = 8;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key2);
                                uu4.b(dVar, jgcVar, 2, value2);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key3 = entry.getKey();
                                Object value3 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key3);
                                uu4.b(dVar, jgcVar, 2, value3);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key4 = entry.getKey();
                                Object value4 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key4);
                                uu4.b(dVar, jgcVar, 2, value4);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key5 = entry.getKey();
                                Object value5 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key5);
                                uu4.b(dVar, jgcVar, 2, value5);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key6 = entry.getKey();
                                Object value6 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key6);
                                uu4.b(dVar, jgcVar, 2, value6);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key7 = entry.getKey();
                                Object value7 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key7);
                                uu4.b(dVar, jgcVar, 2, value7);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key8 = entry.getKey();
                                Object value8 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key8);
                                uu4.b(dVar, jgcVar, 2, value8);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key9 = entry.getKey();
                                Object value9 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key9);
                                uu4.b(dVar, jgcVar, 2, value9);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key10 = entry.getKey();
                                Object value10 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key10);
                                uu4.b(dVar, jgcVar, 2, value10);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11 = entry.getKey();
                                Object value11 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11);
                                uu4.b(dVar, jgcVar, 2, value11);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key12 = entry.getKey();
                                Object value12 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key12);
                                uu4.b(dVar, jgcVar, 2, value12);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key13 = entry.getKey();
                                Object value13 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key13);
                                uu4.b(dVar, jgcVar, 2, value13);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key14 = entry.getKey();
                                Object value14 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key14);
                                uu4.b(dVar, jgcVar, 2, value14);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key15 = entry.getKey();
                                Object value15 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key15);
                                uu4.b(dVar, jgcVar, 2, value15);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key16 = entry.getKey();
                                Object value16 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key16);
                                uu4.b(dVar, jgcVar, 2, value16);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key17 = entry.getKey();
                                Object value17 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key17);
                                uu4.b(dVar, jgcVar, 2, value17);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue >> 31) ^ (iIntValue << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key18 = entry.getKey();
                                Object value18 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key18);
                                uu4.b(dVar, jgcVar, 2, value18);
                                break;
                            case 17:
                                long jLongValue = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue >> 63) ^ (jLongValue << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key19 = entry.getKey();
                                Object value19 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key19);
                                uu4.b(dVar, jgcVar, 2, value19);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 1:
                        ((Float) key).getClass();
                        iJ = 4;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key110 = entry.getKey();
                                Object value110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key110);
                                uu4.b(dVar, jgcVar, 2, value110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111 = entry.getKey();
                                Object value111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111);
                                uu4.b(dVar, jgcVar, 2, value111);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key112 = entry.getKey();
                                Object value112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key112);
                                uu4.b(dVar, jgcVar, 2, value112);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key113 = entry.getKey();
                                Object value113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key113);
                                uu4.b(dVar, jgcVar, 2, value113);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key114 = entry.getKey();
                                Object value114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key114);
                                uu4.b(dVar, jgcVar, 2, value114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key115 = entry.getKey();
                                Object value115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key115);
                                uu4.b(dVar, jgcVar, 2, value115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key116 = entry.getKey();
                                Object value116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key116);
                                uu4.b(dVar, jgcVar, 2, value116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key117 = entry.getKey();
                                Object value117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key117);
                                uu4.b(dVar, jgcVar, 2, value117);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key118 = entry.getKey();
                                Object value118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key118);
                                uu4.b(dVar, jgcVar, 2, value118);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key119 = entry.getKey();
                                Object value119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key119);
                                uu4.b(dVar, jgcVar, 2, value119);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1110 = entry.getKey();
                                Object value1110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1110);
                                uu4.b(dVar, jgcVar, 2, value1110);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111 = entry.getKey();
                                Object value1111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111);
                                uu4.b(dVar, jgcVar, 2, value1111);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1112 = entry.getKey();
                                Object value1112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1112);
                                uu4.b(dVar, jgcVar, 2, value1112);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1113 = entry.getKey();
                                Object value1113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1113);
                                uu4.b(dVar, jgcVar, 2, value1113);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1114 = entry.getKey();
                                Object value1114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1114);
                                uu4.b(dVar, jgcVar, 2, value1114);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1115 = entry.getKey();
                                Object value1115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1115);
                                uu4.b(dVar, jgcVar, 2, value1115);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1116 = entry.getKey();
                                Object value1116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1116);
                                uu4.b(dVar, jgcVar, 2, value1116);
                                break;
                            case 17:
                                long jLongValue2 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1117 = entry.getKey();
                                Object value1117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1117);
                                uu4.b(dVar, jgcVar, 2, value1117);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 2:
                        iJ = d.j(((Long) key).longValue());
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1118 = entry.getKey();
                                Object value1118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1118);
                                uu4.b(dVar, jgcVar, 2, value1118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1119 = entry.getKey();
                                Object value1119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1119);
                                uu4.b(dVar, jgcVar, 2, value1119);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11110 = entry.getKey();
                                Object value11110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11110);
                                uu4.b(dVar, jgcVar, 2, value11110);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111 = entry.getKey();
                                Object value11111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111);
                                uu4.b(dVar, jgcVar, 2, value11111);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11112 = entry.getKey();
                                Object value11112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11112);
                                uu4.b(dVar, jgcVar, 2, value11112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11113 = entry.getKey();
                                Object value11113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11113);
                                uu4.b(dVar, jgcVar, 2, value11113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11114 = entry.getKey();
                                Object value11114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11114);
                                uu4.b(dVar, jgcVar, 2, value11114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key11115 = entry.getKey();
                                Object value11115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11115);
                                uu4.b(dVar, jgcVar, 2, value11115);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11116 = entry.getKey();
                                Object value11116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11116);
                                uu4.b(dVar, jgcVar, 2, value11116);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11117 = entry.getKey();
                                Object value11117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11117);
                                uu4.b(dVar, jgcVar, 2, value11117);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11118 = entry.getKey();
                                Object value11118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11118);
                                uu4.b(dVar, jgcVar, 2, value11118);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11119 = entry.getKey();
                                Object value11119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11119);
                                uu4.b(dVar, jgcVar, 2, value11119);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111110 = entry.getKey();
                                Object value111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111110);
                                uu4.b(dVar, jgcVar, 2, value111110);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111 = entry.getKey();
                                Object value111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111);
                                uu4.b(dVar, jgcVar, 2, value111111);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111112 = entry.getKey();
                                Object value111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111112);
                                uu4.b(dVar, jgcVar, 2, value111112);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111113 = entry.getKey();
                                Object value111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111113);
                                uu4.b(dVar, jgcVar, 2, value111113);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111114 = entry.getKey();
                                Object value111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111114);
                                uu4.b(dVar, jgcVar, 2, value111114);
                                break;
                            case 17:
                                long jLongValue3 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111115 = entry.getKey();
                                Object value111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111115);
                                uu4.b(dVar, jgcVar, 2, value111115);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 3:
                        iJ = d.j(((Long) key).longValue());
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111116 = entry.getKey();
                                Object value111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111116);
                                uu4.b(dVar, jgcVar, 2, value111116);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111117 = entry.getKey();
                                Object value111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111117);
                                uu4.b(dVar, jgcVar, 2, value111117);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111118 = entry.getKey();
                                Object value111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111118);
                                uu4.b(dVar, jgcVar, 2, value111118);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111119 = entry.getKey();
                                Object value111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111119);
                                uu4.b(dVar, jgcVar, 2, value111119);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111110 = entry.getKey();
                                Object value1111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111110);
                                uu4.b(dVar, jgcVar, 2, value1111110);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111 = entry.getKey();
                                Object value1111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111);
                                uu4.b(dVar, jgcVar, 2, value1111111);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111112 = entry.getKey();
                                Object value1111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111112);
                                uu4.b(dVar, jgcVar, 2, value1111112);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111113 = entry.getKey();
                                Object value1111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111113);
                                uu4.b(dVar, jgcVar, 2, value1111113);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111114 = entry.getKey();
                                Object value1111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111114);
                                uu4.b(dVar, jgcVar, 2, value1111114);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key1111115 = entry.getKey();
                                Object value1111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111115);
                                uu4.b(dVar, jgcVar, 2, value1111115);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111116 = entry.getKey();
                                Object value1111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111116);
                                uu4.b(dVar, jgcVar, 2, value1111116);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111117 = entry.getKey();
                                Object value1111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111117);
                                uu4.b(dVar, jgcVar, 2, value1111117);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111118 = entry.getKey();
                                Object value1111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111118);
                                uu4.b(dVar, jgcVar, 2, value1111118);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111119 = entry.getKey();
                                Object value1111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111119);
                                uu4.b(dVar, jgcVar, 2, value1111119);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111110 = entry.getKey();
                                Object value11111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111110);
                                uu4.b(dVar, jgcVar, 2, value11111110);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111 = entry.getKey();
                                Object value11111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111);
                                uu4.b(dVar, jgcVar, 2, value11111111);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111112 = entry.getKey();
                                Object value11111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111112);
                                uu4.b(dVar, jgcVar, 2, value11111112);
                                break;
                            case 17:
                                long jLongValue4 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111113 = entry.getKey();
                                Object value11111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111113);
                                uu4.b(dVar, jgcVar, 2, value11111113);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 4:
                        iJ = d.f(((Integer) key).intValue());
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111114 = entry.getKey();
                                Object value11111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111114);
                                uu4.b(dVar, jgcVar, 2, value11111114);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111115 = entry.getKey();
                                Object value11111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111115);
                                uu4.b(dVar, jgcVar, 2, value11111115);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111116 = entry.getKey();
                                Object value11111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111116);
                                uu4.b(dVar, jgcVar, 2, value11111116);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111117 = entry.getKey();
                                Object value11111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111117);
                                uu4.b(dVar, jgcVar, 2, value11111117);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111118 = entry.getKey();
                                Object value11111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111118);
                                uu4.b(dVar, jgcVar, 2, value11111118);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111119 = entry.getKey();
                                Object value11111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111119);
                                uu4.b(dVar, jgcVar, 2, value11111119);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111110 = entry.getKey();
                                Object value111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111110);
                                uu4.b(dVar, jgcVar, 2, value111111110);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111 = entry.getKey();
                                Object value111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111112 = entry.getKey();
                                Object value111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111112);
                                uu4.b(dVar, jgcVar, 2, value111111112);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key111111113 = entry.getKey();
                                Object value111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111113);
                                uu4.b(dVar, jgcVar, 2, value111111113);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111114 = entry.getKey();
                                Object value111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111114);
                                uu4.b(dVar, jgcVar, 2, value111111114);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111115 = entry.getKey();
                                Object value111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111115);
                                uu4.b(dVar, jgcVar, 2, value111111115);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111116 = entry.getKey();
                                Object value111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111116);
                                uu4.b(dVar, jgcVar, 2, value111111116);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111117 = entry.getKey();
                                Object value111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111117);
                                uu4.b(dVar, jgcVar, 2, value111111117);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111118 = entry.getKey();
                                Object value111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111118);
                                uu4.b(dVar, jgcVar, 2, value111111118);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111119 = entry.getKey();
                                Object value111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111119);
                                uu4.b(dVar, jgcVar, 2, value111111119);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111110 = entry.getKey();
                                Object value1111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111110);
                                break;
                            case 17:
                                long jLongValue5 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111 = entry.getKey();
                                Object value1111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 5:
                        ((Long) key).getClass();
                        iJ = 8;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111112 = entry.getKey();
                                Object value1111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111112);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111113 = entry.getKey();
                                Object value1111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111113);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111114 = entry.getKey();
                                Object value1111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111114);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111115 = entry.getKey();
                                Object value1111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111115);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111116 = entry.getKey();
                                Object value1111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111116);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111117 = entry.getKey();
                                Object value1111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111117);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111118 = entry.getKey();
                                Object value1111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111118);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111119 = entry.getKey();
                                Object value1111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111119);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111110 = entry.getKey();
                                Object value11111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111110);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111 = entry.getKey();
                                Object value11111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111112 = entry.getKey();
                                Object value11111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111112);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111113 = entry.getKey();
                                Object value11111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111113);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111114 = entry.getKey();
                                Object value11111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111114);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111115 = entry.getKey();
                                Object value11111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111115);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111116 = entry.getKey();
                                Object value11111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111116);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111117 = entry.getKey();
                                Object value11111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111117);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111118 = entry.getKey();
                                Object value11111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111118);
                                break;
                            case 17:
                                long jLongValue6 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111119 = entry.getKey();
                                Object value11111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111119);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 6:
                        ((Integer) key).getClass();
                        iJ = 4;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111110 = entry.getKey();
                                Object value111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111 = entry.getKey();
                                Object value111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111112 = entry.getKey();
                                Object value111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111112);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111113 = entry.getKey();
                                Object value111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111113);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111114 = entry.getKey();
                                Object value111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111115 = entry.getKey();
                                Object value111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111116 = entry.getKey();
                                Object value111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111117 = entry.getKey();
                                Object value111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111117);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111118 = entry.getKey();
                                Object value111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111118);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111119 = entry.getKey();
                                Object value111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111119);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111110 = entry.getKey();
                                Object value1111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111110);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111 = entry.getKey();
                                Object value1111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111112 = entry.getKey();
                                Object value1111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111112);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111113 = entry.getKey();
                                Object value1111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111113);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111114 = entry.getKey();
                                Object value1111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111114);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111115 = entry.getKey();
                                Object value1111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111115);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111116 = entry.getKey();
                                Object value1111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111116);
                                break;
                            case 17:
                                long jLongValue7 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111117 = entry.getKey();
                                Object value1111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111117);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 7:
                        ((Boolean) key).getClass();
                        iJ = 1;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111118 = entry.getKey();
                                Object value1111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111119 = entry.getKey();
                                Object value1111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111119);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111110 = entry.getKey();
                                Object value11111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111110);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111 = entry.getKey();
                                Object value11111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111112 = entry.getKey();
                                Object value11111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111113 = entry.getKey();
                                Object value11111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111114 = entry.getKey();
                                Object value11111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111115 = entry.getKey();
                                Object value11111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111115);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111116 = entry.getKey();
                                Object value11111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111116);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111117 = entry.getKey();
                                Object value11111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111117);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111118 = entry.getKey();
                                Object value11111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111118);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111119 = entry.getKey();
                                Object value11111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111119);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111110 = entry.getKey();
                                Object value111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111110);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111 = entry.getKey();
                                Object value111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111112 = entry.getKey();
                                Object value111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111112);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111113 = entry.getKey();
                                Object value111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111113);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111114 = entry.getKey();
                                Object value111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111114);
                                break;
                            case 17:
                                long jLongValue8 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111115 = entry.getKey();
                                Object value111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111115);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 8:
                        if (key instanceof i41) {
                            size = ((i41) key).size();
                            i3 = d.i(size);
                            iJ = size + i3;
                        } else {
                            iJ = d.g((String) key);
                        }
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111116 = entry.getKey();
                                Object value111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111111116);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111117 = entry.getKey();
                                Object value111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111111117);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111118 = entry.getKey();
                                Object value111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111111118);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111119 = entry.getKey();
                                Object value111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111111119);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111110 = entry.getKey();
                                Object value1111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111111110);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111 = entry.getKey();
                                Object value1111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111112 = entry.getKey();
                                Object value1111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111111112);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111113 = entry.getKey();
                                Object value1111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111111113);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111114 = entry.getKey();
                                Object value1111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111111114);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111115 = entry.getKey();
                                Object value1111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111111115);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111116 = entry.getKey();
                                Object value1111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111111116);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111117 = entry.getKey();
                                Object value1111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111111117);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111118 = entry.getKey();
                                Object value1111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111111118);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111119 = entry.getKey();
                                Object value1111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111111119);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111110 = entry.getKey();
                                Object value11111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111111110);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111 = entry.getKey();
                                Object value11111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111112 = entry.getKey();
                                Object value11111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111111112);
                                break;
                            case 17:
                                long jLongValue9 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111113 = entry.getKey();
                                Object value11111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111111113);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 9:
                        iJ = ((e) ((a) key)).a(null);
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111114 = entry.getKey();
                                Object value11111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111111114);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111115 = entry.getKey();
                                Object value11111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111111115);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111116 = entry.getKey();
                                Object value11111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111111116);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111117 = entry.getKey();
                                Object value11111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111111117);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111118 = entry.getKey();
                                Object value11111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111111118);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111119 = entry.getKey();
                                Object value11111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111111119);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111110 = entry.getKey();
                                Object value111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111111110);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111 = entry.getKey();
                                Object value111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111112 = entry.getKey();
                                Object value111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111111112);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111113 = entry.getKey();
                                Object value111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111111113);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111114 = entry.getKey();
                                Object value111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111111114);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111115 = entry.getKey();
                                Object value111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111111115);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111116 = entry.getKey();
                                Object value111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111111111116);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111117 = entry.getKey();
                                Object value111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111111111117);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111118 = entry.getKey();
                                Object value111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111111111118);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111119 = entry.getKey();
                                Object value111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111111111119);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111110 = entry.getKey();
                                Object value1111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111110);
                                break;
                            case 17:
                                long jLongValue10 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111 = entry.getKey();
                                Object value1111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 10:
                        size = ((e) ((a) key)).a(null);
                        i3 = d.i(size);
                        iJ = size + i3;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111112 = entry.getKey();
                                Object value1111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111112);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111113 = entry.getKey();
                                Object value1111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111113);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111114 = entry.getKey();
                                Object value1111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111114);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111115 = entry.getKey();
                                Object value1111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111115);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111116 = entry.getKey();
                                Object value1111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111116);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111117 = entry.getKey();
                                Object value1111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111117);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111118 = entry.getKey();
                                Object value1111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111118);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111119 = entry.getKey();
                                Object value1111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111119);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111110 = entry.getKey();
                                Object value11111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111110);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111 = entry.getKey();
                                Object value11111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111112 = entry.getKey();
                                Object value11111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111112);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111113 = entry.getKey();
                                Object value11111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111113);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111114 = entry.getKey();
                                Object value11111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111114);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111115 = entry.getKey();
                                Object value11111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111115);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111116 = entry.getKey();
                                Object value11111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111116);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111117 = entry.getKey();
                                Object value11111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111117);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111118 = entry.getKey();
                                Object value11111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111118);
                                break;
                            case 17:
                                long jLongValue11 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111119 = entry.getKey();
                                Object value11111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111119);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 11:
                        if (key instanceof i41) {
                            size = ((i41) key).size();
                            i3 = d.i(size);
                        } else {
                            size = ((byte[]) key).length;
                            i3 = d.i(size);
                        }
                        iJ = size + i3;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111110 = entry.getKey();
                                Object value111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111 = entry.getKey();
                                Object value111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111112 = entry.getKey();
                                Object value111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111112);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111113 = entry.getKey();
                                Object value111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111113);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111114 = entry.getKey();
                                Object value111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111115 = entry.getKey();
                                Object value111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111116 = entry.getKey();
                                Object value111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111117 = entry.getKey();
                                Object value111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111117);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111118 = entry.getKey();
                                Object value111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111118);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111119 = entry.getKey();
                                Object value111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111119);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111110 = entry.getKey();
                                Object value1111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111110);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111112 = entry.getKey();
                                Object value1111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111112);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111113 = entry.getKey();
                                Object value1111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111113);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111114 = entry.getKey();
                                Object value1111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111114);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111115 = entry.getKey();
                                Object value1111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111115);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111116 = entry.getKey();
                                Object value1111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111116);
                                break;
                            case 17:
                                long jLongValue12 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111117 = entry.getKey();
                                Object value1111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111117);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 12:
                        iJ = d.i(((Integer) key).intValue());
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111118 = entry.getKey();
                                Object value1111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111119 = entry.getKey();
                                Object value1111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111119);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111110 = entry.getKey();
                                Object value11111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111110);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111112 = entry.getKey();
                                Object value11111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111113 = entry.getKey();
                                Object value11111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111114 = entry.getKey();
                                Object value11111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111115 = entry.getKey();
                                Object value11111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111115);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111116 = entry.getKey();
                                Object value11111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111116);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111117 = entry.getKey();
                                Object value11111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111117);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111118 = entry.getKey();
                                Object value11111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111118);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111119 = entry.getKey();
                                Object value11111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111119);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111110);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111112);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111113);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111114);
                                break;
                            case 17:
                                long jLongValue13 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111115);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 13:
                        iJ = key instanceof cx5 ? d.f(((cx5) key).a()) : d.f(((Integer) key).intValue());
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111116);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111117);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111118);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111119);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111110);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111112);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111113);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111114);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111115);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111116);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111117);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111118);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111119);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111110);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111112);
                                break;
                            case 17:
                                long jLongValue14 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111113);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 14:
                        ((Integer) key).getClass();
                        iJ = 4;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111114);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111115);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111116);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111117);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111118);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111119);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111110);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111112);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111113);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111114);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111115);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111116);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111117);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111118);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111119);
                                break;
                            case 16:
                                int iIntValue15 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111110);
                                break;
                            case 17:
                                long jLongValue15 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 15:
                        ((Long) key).getClass();
                        iJ = 8;
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111112);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111113);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111114);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111115);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111116);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111117);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111118);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111119);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111110);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111112);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111113);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111114);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111115);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111116);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111117);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111118);
                                break;
                            case 17:
                                long jLongValue16 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111119);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 16:
                        int iIntValue17 = ((Integer) key).intValue();
                        iJ = d.i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111110);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111112);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111113);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111114);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111115);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111116);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111117);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111118);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111119);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111110);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111111);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111112);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111113);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111114);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111115);
                                break;
                            case 16:
                                int iIntValue18 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111116);
                                break;
                            case 17:
                                long jLongValue17 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111117);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    case 17:
                        long jLongValue18 = ((Long) key).longValue();
                        iJ = d.j((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                        i4 = iJ + iH2;
                        iH = d.h(2);
                        if (jgcVar == dgcVar) {
                            iH *= 2;
                        }
                        switch (jgcVar.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111118);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key1111111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key1111111111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value1111111111111111111111111111119);
                                break;
                            case 2:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111110);
                                break;
                            case 3:
                                iJ2 = d.j(((Long) value).longValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111111);
                                break;
                            case 4:
                                iJ2 = d.f(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111112);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111113);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111114);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iJ2 = 1;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111115);
                                break;
                            case 8:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                    iJ2 = i5 + size2;
                                } else {
                                    iJ2 = d.g((String) value);
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111111116 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111116);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111116);
                                break;
                            case 9:
                                iJ2 = ((e) ((a) value)).a(null);
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111111117 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111117);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111117);
                                break;
                            case 10:
                                size2 = ((e) ((a) value)).a(null);
                                i5 = d.i(size2);
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111111118 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111118);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111118);
                                break;
                            case 11:
                                if (value instanceof i41) {
                                    size2 = ((i41) value).size();
                                    i5 = d.i(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    i5 = d.i(size2);
                                }
                                iJ2 = i5 + size2;
                                dVar.s(iJ2 + iH + i4);
                                Object key11111111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111111119 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key11111111111111111111111111111119);
                                uu4.b(dVar, jgcVar, 2, value11111111111111111111111111111119);
                                break;
                            case 12:
                                iJ2 = d.i(((Integer) value).intValue());
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111111110 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111110);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111110);
                                break;
                            case 13:
                                if (value instanceof cx5) {
                                    iJ2 = d.f(((cx5) value).a());
                                } else {
                                    iJ2 = d.f(((Integer) value).intValue());
                                }
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111111 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111111);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111111);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iJ2 = 4;
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111111112 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111112);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111112);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111111113 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111113);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111113);
                                break;
                            case 16:
                                int iIntValue19 = ((Integer) value).intValue();
                                iJ2 = d.i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111111114 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111114);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111114);
                                break;
                            case 17:
                                long jLongValue19 = ((Long) value).longValue();
                                iJ2 = d.j((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                                dVar.s(iJ2 + iH + i4);
                                Object key111111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111111115 = entry.getValue();
                                uu4.b(dVar, jgcVar2, 1, key111111111111111111111111111111115);
                                uu4.b(dVar, jgcVar, 2, value111111111111111111111111111111115);
                                break;
                            default:
                                cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                                break;
                        }
                        break;
                    default:
                        cp4.h("There is no way to get here, but the compiler thinks otherwise.");
                        break;
                }
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.tt9
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                i.w(this.m, obj, obj2);
                return;
            }
            int iS = S(i);
            long j = 1048575 & iS;
            int i2 = iArr[i];
            switch (R(iS)) {
                case 0:
                    if (!r(i, obj2)) {
                        obj3 = obj;
                    } else {
                        hyb hybVar = jyb.c;
                        obj3 = obj;
                        hybVar.g(obj3, j, hybVar.c(obj2, j));
                        M(i, obj3);
                    }
                    break;
                case 1:
                    if (r(i, obj2)) {
                        hyb hybVar2 = jyb.c;
                        hybVar2.h(obj, j, hybVar2.d(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (r(i, obj2)) {
                        jyb.p(j, jyb.i(obj2, j), obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (r(i, obj2)) {
                        jyb.p(j, jyb.i(obj2, j), obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (r(i, obj2)) {
                        jyb.o(j, obj, jyb.h(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (r(i, obj2)) {
                        jyb.p(j, jyb.i(obj2, j), obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (r(i, obj2)) {
                        jyb.o(j, obj, jyb.h(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (r(i, obj2)) {
                        hyb hybVar3 = jyb.c;
                        hybVar3.e(obj, j, hybVar3.a(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (r(i, obj2)) {
                        jyb.q(obj, j, jyb.j(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (r(i, obj2)) {
                        jyb.q(obj, j, jyb.j(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (r(i, obj2)) {
                        jyb.o(j, obj, jyb.h(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (r(i, obj2)) {
                        jyb.o(j, obj, jyb.h(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (r(i, obj2)) {
                        jyb.o(j, obj, jyb.h(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (r(i, obj2)) {
                        jyb.p(j, jyb.i(obj2, j), obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (r(i, obj2)) {
                        jyb.o(j, obj, jyb.h(obj2, j));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (r(i, obj2)) {
                        jyb.p(j, jyb.i(obj2, j), obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.l.b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = i.a;
                    Object objJ = jyb.j(obj, j);
                    Object objJ2 = jyb.j(obj2, j);
                    this.n.getClass();
                    jyb.q(obj, j, ba7.b(objJ, objJ2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (t(i2, obj2, i)) {
                        jyb.q(obj, j, jyb.j(obj2, j));
                        N(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    w(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(i2, obj2, i)) {
                        jyb.q(obj, j, jyb.j(obj2, j));
                        N(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    w(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[SYNTHETIC] */
    @Override // defpackage.tt9
    public final void b(Object obj) {
        if (s(obj)) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                eVar.p(Integer.MAX_VALUE);
                eVar.memoizedHashCode = 0;
                eVar.l();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iS = S(i);
                long j = 1048575 & iS;
                int iR = R(iS);
                Unsafe unsafe = p;
                if (iR != 9) {
                    switch (iR) {
                        case 17:
                            if (r(i, obj)) {
                                q(i).b(unsafe.getObject(obj, j));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        case 30:
                        case 31:
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.l.a(obj, j);
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                this.n.getClass();
                                ((y97) object).a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (r(i, obj)) {
                    q(i).b(unsafe.getObject(obj, j));
                }
            }
            ((m) this.m).getClass();
            ((e) obj).unknownFields.e = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0103  */
    @Override // defpackage.tt9
    public final boolean c(Object obj) {
        int iR;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean zR = true;
            if (i2 >= this.i) {
                return true;
            }
            int i4 = this.h[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int iS = S(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = p.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & iS) == 0) {
                iR = R(iS);
                if (iR != 9 || iR == 17) {
                    if (i == 1048575) {
                        zR = r(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zR = false;
                    }
                    if (!zR || q(i4).c(jyb.j(obj, iS & 1048575))) {
                        i2++;
                    }
                } else {
                    if (iR != 27) {
                        if (iR == 60 || iR == 68) {
                            if (!t(i5, obj, i4) || q(i4).c(jyb.j(obj, iS & 1048575))) {
                                i2++;
                            }
                        } else if (iR != 49) {
                            if (iR != 50) {
                                continue;
                            } else {
                                Object objJ = jyb.j(obj, iS & 1048575);
                                this.n.getClass();
                                y97 y97Var = (y97) objJ;
                                if (!y97Var.isEmpty() && ((jgc) ((t97) p(i4)).a.d).a == lgc.Y) {
                                    tt9 tt9VarA = null;
                                    for (Object obj2 : y97Var.values()) {
                                        if (tt9VarA == null) {
                                            tt9VarA = zx8.c.a(obj2.getClass());
                                        }
                                        if (!tt9VarA.c(obj2)) {
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    List list = (List) jyb.j(obj, iS & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        tt9 tt9VarQ = q(i4);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (tt9VarQ.c(list.get(i9))) {
                            }
                        }
                    }
                    i2++;
                }
            } else {
                if (i == 1048575 ? r(i4, obj) : (i3 & i8) != 0) {
                    iR = R(iS);
                    if (iR != 9) {
                    }
                    if (i == 1048575) {
                        zR = r(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zR = false;
                    }
                    if (!zR) {
                        continue;
                    }
                    i2++;
                }
            }
            return false;
        }
    }

    @Override // defpackage.tt9
    public final e d() {
        this.k.getClass();
        return ((e) this.e).n();
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0610 A[Catch: all -> 0x0456, TryCatch #5 {all -> 0x0456, blocks: (B:144:0x060b, B:146:0x0610, B:147:0x0615, B:104:0x0399, B:106:0x03a0, B:107:0x03b0, B:108:0x03c0, B:109:0x03d0, B:110:0x03e0, B:111:0x03f0, B:112:0x0400, B:113:0x0411, B:114:0x0422, B:115:0x0438, B:118:0x0459, B:119:0x0477, B:120:0x0491, B:121:0x04ac, B:122:0x04c9, B:123:0x04e3, B:124:0x04f8, B:125:0x0512, B:126:0x051f, B:127:0x053b, B:128:0x0556, B:129:0x0570, B:130:0x058a, B:131:0x05a4, B:132:0x05be, B:133:0x05df, B:134:0x05f5, B:138:0x0600), top: B:169:0x060b }] */
    /* JADX WARN: Code duplicated, block: B:150:0x061d A[LOOP:2: B:149:0x061b->B:150:0x061d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x0635 A[LOOP:3: B:157:0x0633->B:158:0x0635, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x063f  */
    /* JADX WARN: Code duplicated, block: B:190:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.tt9
    public final void e(Object obj, c cVar, yr4 yr4Var) throws Throwable {
        c cVar2;
        c cVar3;
        g gVar = this;
        Object obj2 = obj;
        c cVar4 = cVar;
        yr4 yr4Var2 = yr4Var;
        yr4Var2.getClass();
        l(obj2);
        k kVar = gVar.m;
        int[] iArr = gVar.h;
        int i = gVar.j;
        int i2 = gVar.i;
        l lVarA = null;
        while (true) {
            try {
                int iA = cVar4.a();
                int iO = (iA < gVar.c || iA > gVar.d) ? -1 : gVar.O(iA, 0);
                if (iO >= 0) {
                    int iS = gVar.S(iO);
                    try {
                        int iR = R(iS);
                        mq6 mq6Var = gVar.l;
                        switch (iR) {
                            case 0:
                                int i3 = iO;
                                c cVar5 = cVar4;
                                gVar = gVar;
                                long jA = A(iS);
                                cVar5.z(1);
                                try {
                                    Object obj3 = obj2;
                                    cVar2 = cVar;
                                    try {
                                        jyb.c.g(obj3, jA, Double.longBitsToDouble(cVar5.a.R()));
                                        obj2 = obj3;
                                        try {
                                            gVar.M(i3, obj2);
                                            break;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            try {
                                                kVar.getClass();
                                                if (lVarA == null) {
                                                    lVarA = kVar.a(obj2);
                                                }
                                                if (!kVar.b(lVarA, cVar2)) {
                                                    while (i2 < i) {
                                                        gVar.n(iArr[i2], obj2, lVarA);
                                                        i2++;
                                                    }
                                                    if (lVarA == null) {
                                                        return;
                                                    }
                                                    ((e) obj2).unknownFields = lVarA;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                while (i2 < i) {
                                                    gVar.n(iArr[i2], obj2, lVarA);
                                                    i2++;
                                                }
                                                if (lVarA != null) {
                                                    ((m) kVar).getClass();
                                                    ((e) obj2).unknownFields = lVarA;
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                        obj2 = obj3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj3;
                                        while (i2 < i) {
                                            gVar.n(iArr[i2], obj2, lVarA);
                                            i2++;
                                        }
                                        if (lVarA != null) {
                                            ((m) kVar).getClass();
                                            ((e) obj2).unknownFields = lVarA;
                                        }
                                        throw th;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                    cVar2 = cVar;
                                }
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 1:
                                int i4 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA2 = A(iS);
                                cVar3.z(5);
                                jyb.c.h(obj2, jA2, Float.intBitsToFloat(cVar3.a.Q()));
                                gVar.M(i4, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 2:
                                int i5 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA3 = A(iS);
                                cVar3.z(0);
                                jyb.p(jA3, cVar3.a.T(), obj2);
                                gVar.M(i5, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 3:
                                int i6 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA4 = A(iS);
                                cVar3.z(0);
                                jyb.p(jA4, cVar3.a.T(), obj2);
                                gVar.M(i6, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 4:
                                int i7 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA5 = A(iS);
                                cVar3.z(0);
                                jyb.o(jA5, obj2, cVar3.a.S());
                                gVar.M(i7, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 5:
                                int i8 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA6 = A(iS);
                                cVar3.z(1);
                                jyb.p(jA6, cVar3.a.R(), obj2);
                                gVar.M(i8, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 6:
                                int i9 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA7 = A(iS);
                                cVar3.z(5);
                                jyb.o(jA7, obj2, cVar3.a.Q());
                                gVar.M(i9, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 7:
                                int i10 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA8 = A(iS);
                                cVar3.z(0);
                                jyb.c.e(obj2, jA8, cVar3.a.v());
                                gVar.M(i10, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 8:
                                cVar3 = cVar4;
                                gVar = gVar;
                                gVar.J(obj2, iS, cVar3);
                                gVar.M(iO, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 9:
                                gVar = gVar;
                                int i11 = iO;
                                cVar3 = cVar4;
                                a aVar = (a) gVar.x(i11, obj2);
                                tt9 tt9VarQ = gVar.q(i11);
                                cVar3.z(2);
                                cVar3.d(aVar, tt9VarQ, yr4Var2);
                                gVar.P(i11, obj2, aVar);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 10:
                                cVar3 = cVar4;
                                gVar = gVar;
                                jyb.q(obj2, A(iS), cVar3.f());
                                gVar.M(iO, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 11:
                                int i12 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA9 = A(iS);
                                cVar3.z(0);
                                jyb.o(jA9, obj2, cVar3.a.S());
                                gVar.M(i12, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 12:
                                int i13 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.z(0);
                                int iS2 = cVar3.a.S();
                                gVar.o(i13);
                                jyb.o(A(iS), obj2, iS2);
                                gVar.M(i13, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 13:
                                int i14 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA10 = A(iS);
                                cVar3.z(5);
                                jyb.o(jA10, obj2, cVar3.a.Q());
                                gVar.M(i14, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 14:
                                int i15 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA11 = A(iS);
                                cVar3.z(1);
                                jyb.p(jA11, cVar3.a.R(), obj2);
                                gVar.M(i15, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 15:
                                int i16 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA12 = A(iS);
                                cVar3.z(0);
                                jyb.o(jA12, obj2, tr2.h(cVar3.a.S()));
                                gVar.M(i16, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 16:
                                int i17 = iO;
                                cVar3 = cVar4;
                                gVar = gVar;
                                long jA13 = A(iS);
                                cVar3.z(0);
                                jyb.p(jA13, tr2.j(cVar3.a.T()), obj2);
                                gVar.M(i17, obj2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 17:
                                gVar = gVar;
                                int i18 = iO;
                                cVar3 = cVar4;
                                a aVar2 = (a) gVar.x(i18, obj2);
                                cVar3.b(aVar2, gVar.q(i18), yr4Var2);
                                gVar.P(i18, obj2, aVar2);
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 18:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.h(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 19:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.m(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 20:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.o(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 21:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.x(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.n(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.l(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.k(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                                cVar3 = cVar4;
                                gVar = gVar;
                                cVar3.e(mq6Var.c(obj2, A(iS)));
                                cVar2 = cVar3;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                                cVar3 = cVar4;
                                gVar = gVar;
                                try {
                                    gVar.K(obj2, iS, cVar3);
                                    cVar2 = cVar3;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                    cVar2 = cVar3;
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, cVar2)) {
                                        while (i2 < i) {
                                            gVar.n(iArr[i2], obj2, lVarA);
                                            i2++;
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((e) obj2).unknownFields = lVarA;
                                    }
                                }
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                                try {
                                    try {
                                        gVar.I(obj2, iS, cVar4, gVar.q(iO), yr4Var);
                                        gVar = gVar;
                                        cVar3 = cVar4;
                                        cVar2 = cVar3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                        cVar2 = cVar4;
                                        kVar.getClass();
                                        if (lVarA == null) {
                                            lVarA = kVar.a(obj2);
                                        }
                                        if (!kVar.b(lVarA, cVar2)) {
                                            while (i2 < i) {
                                                gVar.n(iArr[i2], obj2, lVarA);
                                                i2++;
                                            }
                                            if (lVarA == null) {
                                                return;
                                            }
                                            ((e) obj2).unknownFields = lVarA;
                                        }
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                }
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                                cVar4.g(mq6Var.c(obj2, A(iS)));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                                cVar4.w(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 30:
                                cVar4.i(mq6Var.c(obj2, iS & 1048575));
                                gVar.o(iO);
                                Class cls = i.a;
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 31:
                                cVar4.p(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                                cVar4.q(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 33:
                                cVar4.r(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 34:
                                cVar4.s(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 35:
                                cVar4.h(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 36:
                                cVar4.m(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 37:
                                cVar4.o(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 38:
                                cVar4.x(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 39:
                                cVar4.n(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 40:
                                cVar4.l(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 41:
                                cVar4.k(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 42:
                                cVar4.e(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 43:
                                cVar4.w(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 44:
                                cVar4.i(mq6Var.c(obj2, iS & 1048575));
                                gVar.o(iO);
                                Class cls2 = i.a;
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 45:
                                cVar4.p(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 46:
                                cVar4.q(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 47:
                                cVar4.r(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 48:
                                cVar4.s(mq6Var.c(obj2, iS & 1048575));
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 49:
                                obj2 = obj;
                                try {
                                    gVar.H(obj2, iS & 1048575, cVar, gVar.q(iO), yr4Var);
                                    cVar4 = cVar;
                                    gVar = gVar;
                                    cVar2 = cVar4;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                    gVar = gVar;
                                    cVar2 = cVar;
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, cVar2)) {
                                        while (i2 < i) {
                                            gVar.n(iArr[i2], obj2, lVarA);
                                            i2++;
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((e) obj2).unknownFields = lVarA;
                                    }
                                }
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 50:
                                try {
                                    gVar.u(obj2, iO, gVar.p(iO), yr4Var2, cVar);
                                    obj2 = obj;
                                    cVar2 = cVar;
                                    gVar = gVar;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                    obj2 = obj;
                                    cVar2 = cVar;
                                    gVar = gVar;
                                    kVar.getClass();
                                    if (lVarA == null) {
                                        lVarA = kVar.a(obj2);
                                    }
                                    if (!kVar.b(lVarA, cVar2)) {
                                        while (i2 < i) {
                                            gVar.n(iArr[i2], obj2, lVarA);
                                            i2++;
                                        }
                                        if (lVarA == null) {
                                            return;
                                        }
                                        ((e) obj2).unknownFields = lVarA;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                    gVar = gVar;
                                    while (i2 < i) {
                                        gVar.n(iArr[i2], obj2, lVarA);
                                        i2++;
                                    }
                                    if (lVarA != null) {
                                        ((m) kVar).getClass();
                                        ((e) obj2).unknownFields = lVarA;
                                    }
                                    throw th;
                                }
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 51:
                                cVar4.z(1);
                                jyb.q(obj2, iS & 1048575, Double.valueOf(Double.longBitsToDouble(cVar4.a.R())));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 52:
                                cVar4.z(5);
                                jyb.q(obj2, iS & 1048575, Float.valueOf(Float.intBitsToFloat(cVar4.a.Q())));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 53:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Long.valueOf(cVar4.a.T()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 54:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Long.valueOf(cVar4.a.T()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 55:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Integer.valueOf(cVar4.a.S()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 56:
                                cVar4.z(1);
                                jyb.q(obj2, iS & 1048575, Long.valueOf(cVar4.a.R()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 57:
                                cVar4.z(5);
                                jyb.q(obj2, iS & 1048575, Integer.valueOf(cVar4.a.Q()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 58:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Boolean.valueOf(cVar4.a.v()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 59:
                                gVar.J(obj2, iS, cVar4);
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 60:
                                a aVar3 = (a) gVar.y(iA, obj2, iO);
                                tt9 tt9VarQ2 = gVar.q(iO);
                                cVar4.z(2);
                                cVar4.d(aVar3, tt9VarQ2, yr4Var2);
                                gVar.Q(iA, obj2, aVar3, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 61:
                                jyb.q(obj2, iS & 1048575, cVar4.f());
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 62:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Integer.valueOf(cVar4.a.S()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 63:
                                cVar4.z(0);
                                int iS3 = cVar4.a.S();
                                gVar.o(iO);
                                jyb.q(obj2, iS & 1048575, Integer.valueOf(iS3));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 64:
                                cVar4.z(5);
                                jyb.q(obj2, iS & 1048575, Integer.valueOf(cVar4.a.Q()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 65:
                                cVar4.z(1);
                                jyb.q(obj2, iS & 1048575, Long.valueOf(cVar4.a.R()));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 66:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Integer.valueOf(tr2.h(cVar4.a.S())));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 67:
                                cVar4.z(0);
                                jyb.q(obj2, iS & 1048575, Long.valueOf(tr2.j(cVar4.a.T())));
                                gVar.N(iA, obj2, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            case 68:
                                a aVar4 = (a) gVar.y(iA, obj2, iO);
                                cVar4.b(aVar4, gVar.q(iO), yr4Var2);
                                gVar.Q(iA, obj2, aVar4, iO);
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                            default:
                                if (lVarA == null) {
                                    lVarA = kVar.a(obj2);
                                }
                                if (!kVar.b(lVarA, cVar4)) {
                                    while (i2 < i) {
                                        gVar.n(iArr[i2], obj2, lVarA);
                                        i2++;
                                    }
                                    if (lVarA == null) {
                                        return;
                                    }
                                }
                                gVar = gVar;
                                cVar2 = cVar4;
                                yr4Var2 = yr4Var;
                                cVar4 = cVar2;
                                gVar = gVar;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        gVar.n(iArr[i2], obj2, lVarA);
                        i2++;
                    }
                    if (lVarA == null) {
                        return;
                    } else {
                        ((m) kVar).getClass();
                    }
                } else {
                    kVar.getClass();
                    if (lVarA == null) {
                        lVarA = kVar.a(obj2);
                    }
                    if (!kVar.b(lVarA, cVar4)) {
                        while (i2 < i) {
                            gVar.n(iArr[i2], obj2, lVarA);
                            i2++;
                        }
                        if (lVarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        ((e) obj2).unknownFields = lVarA;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.tt9
    public final void f(java.lang.Object r24, byte[] r25, int r26, int r27, defpackage.n30 r28) {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.f(java.lang.Object, byte[], int, int, n30):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.tt9
    public final void g(Object obj, zl3 zl3Var) throws CodedOutputStream$OutOfSpaceException {
        int i;
        char c;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        zl3Var.getClass();
        d dVar = (d) zl3Var.b;
        k kVar = this.m;
        int i3 = 1048575;
        boolean z5 = true;
        boolean z6 = this.g;
        int[] iArr = this.a;
        if (!z6) {
            int i4 = 1048575;
            int i5 = 0;
            int i6 = 0;
            int i7 = 1048575;
            for (int length = iArr.length; i5 < length; length = length) {
                int iS = S(i5);
                int i8 = iArr[i5];
                int i9 = i4;
                int iR = R(iS);
                boolean z7 = z5;
                Unsafe unsafe = p;
                if (iR <= 17) {
                    int i10 = iArr[i5 + 2];
                    int i11 = i10 & i9;
                    if (i11 != i7) {
                        i6 = unsafe.getInt(obj, i11);
                        i7 = i11;
                    }
                    i = (z7 ? 1 : 0) << (i10 >>> 20);
                } else {
                    i = 0;
                }
                int i12 = i;
                long j = iS & i9;
                switch (iR) {
                    case 0:
                        c = 5;
                        if ((i12 & i6) != 0) {
                            long jDoubleToRawLongBits = Double.doubleToRawLongBits(jyb.c.c(obj, j));
                            z = true;
                            dVar.r(i8, 1);
                            dVar.o(jDoubleToRawLongBits);
                        } else {
                            z = true;
                        }
                        break;
                    case 1:
                        if ((i12 & i6) != 0) {
                            int iFloatToRawIntBits = Float.floatToRawIntBits(jyb.c.d(obj, j));
                            c = 5;
                            dVar.r(i8, 5);
                            dVar.n(iFloatToRawIntBits);
                        } else {
                            c = 5;
                        }
                        z = true;
                        break;
                    case 2:
                        if ((i12 & i6) != 0) {
                            long j2 = unsafe.getLong(obj, j);
                            dVar.r(i8, 0);
                            dVar.t(j2);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 3:
                        if ((i12 & i6) != 0) {
                            long j3 = unsafe.getLong(obj, j);
                            dVar.r(i8, 0);
                            dVar.t(j3);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 4:
                        if ((i12 & i6) != 0) {
                            int i13 = unsafe.getInt(obj, j);
                            dVar.r(i8, 0);
                            dVar.p(i13);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 5:
                        if ((i12 & i6) != 0) {
                            long j4 = unsafe.getLong(obj, j);
                            dVar.r(i8, 1);
                            dVar.o(j4);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 6:
                        if ((i12 & i6) != 0) {
                            int i14 = unsafe.getInt(obj, j);
                            dVar.r(i8, 5);
                            dVar.n(i14);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 7:
                        if ((i12 & i6) != 0) {
                            boolean zA = jyb.c.a(obj, j);
                            dVar.r(i8, 0);
                            dVar.k(zA ? (byte) 1 : (byte) 0);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 8:
                        if ((i12 & i6) != 0) {
                            U(i8, unsafe.getObject(obj, j), zl3Var);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 9:
                        if ((i12 & i6) != 0) {
                            zl3Var.U(i8, unsafe.getObject(obj, j), q(i5));
                        }
                        z = true;
                        c = 5;
                        break;
                    case 10:
                        if ((i12 & i6) != 0) {
                            zl3Var.M(i8, (i41) unsafe.getObject(obj, j));
                        }
                        z = true;
                        c = 5;
                        break;
                    case 11:
                        if ((i12 & i6) != 0) {
                            int i15 = unsafe.getInt(obj, j);
                            dVar.r(i8, 0);
                            dVar.s(i15);
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 12:
                        if ((i12 & i6) != 0) {
                            int i16 = unsafe.getInt(obj, j);
                            dVar.r(i8, 0);
                            dVar.p(i16);
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 13:
                        if ((i12 & i6) != 0) {
                            int i17 = unsafe.getInt(obj, j);
                            dVar.r(i8, 5);
                            dVar.n(i17);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 14:
                        if ((i12 & i6) != 0) {
                            long j5 = unsafe.getLong(obj, j);
                            dVar.r(i8, 1);
                            dVar.o(j5);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 15:
                        if ((i12 & i6) != 0) {
                            int i18 = unsafe.getInt(obj, j);
                            dVar.r(i8, 0);
                            dVar.s((i18 >> 31) ^ (i18 << 1));
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 16:
                        if ((i12 & i6) != 0) {
                            long j6 = unsafe.getLong(obj, j);
                            dVar.r(i8, 0);
                            dVar.t((j6 >> 63) ^ (j6 << 1));
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 17:
                        if ((i12 & i6) != 0) {
                            zl3Var.R(i8, unsafe.getObject(obj, j), q(i5));
                        }
                        z = true;
                        c = 5;
                        break;
                    case 18:
                        i.A(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 19:
                        i.E(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 20:
                        i.H(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 21:
                        i.P(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        i.G(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        i.D(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        i.C(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        i.y(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        i.N(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var);
                        z = true;
                        c = 5;
                        break;
                    case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        i.I(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, q(i5));
                        z = true;
                        c = 5;
                        break;
                    case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        i.z(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var);
                        z = true;
                        c = 5;
                        break;
                    case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        i.O(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 30:
                        i.B(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 31:
                        i.J(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        i.K(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 33:
                        i.L(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 34:
                        i.M(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, false);
                        z = true;
                        c = 5;
                        break;
                    case 35:
                        z2 = z7 ? 1 : 0;
                        i.A(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 36:
                        z2 = z7 ? 1 : 0;
                        i.E(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 37:
                        z2 = z7 ? 1 : 0;
                        i.H(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 38:
                        z2 = z7 ? 1 : 0;
                        i.P(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 39:
                        z2 = z7 ? 1 : 0;
                        i.G(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 40:
                        z2 = z7 ? 1 : 0;
                        i.D(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 41:
                        z2 = z7 ? 1 : 0;
                        i.C(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 42:
                        z2 = z7 ? 1 : 0;
                        i.y(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 43:
                        z2 = z7 ? 1 : 0;
                        i.O(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 44:
                        z2 = z7 ? 1 : 0;
                        i.B(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 45:
                        z2 = z7 ? 1 : 0;
                        i.J(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 46:
                        z2 = z7 ? 1 : 0;
                        i.K(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 47:
                        z2 = z7 ? 1 : 0;
                        i.L(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, z2);
                        z = z2;
                        c = 5;
                        break;
                    case 48:
                        z2 = true;
                        i.M(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, true);
                        z = z2;
                        c = 5;
                        break;
                    case 49:
                        i.F(iArr[i5], (List) unsafe.getObject(obj, j), zl3Var, q(i5));
                        z = true;
                        c = 5;
                        break;
                    case 50:
                        T(zl3Var, i8, unsafe.getObject(obj, j), i5);
                        z = true;
                        c = 5;
                        break;
                    case 51:
                        if (t(i8, obj, i5)) {
                            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) jyb.j(obj, j)).doubleValue());
                            dVar.r(i8, 1);
                            dVar.o(jDoubleToRawLongBits2);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 52:
                        if (t(i8, obj, i5)) {
                            int iFloatToRawIntBits2 = Float.floatToRawIntBits(((Float) jyb.j(obj, j)).floatValue());
                            dVar.r(i8, 5);
                            dVar.n(iFloatToRawIntBits2);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 53:
                        z3 = false;
                        if (t(i8, obj, i5)) {
                            long jC = C(obj, j);
                            dVar.r(i8, 0);
                            dVar.t(jC);
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 54:
                        z3 = false;
                        if (t(i8, obj, i5)) {
                            long jC2 = C(obj, j);
                            dVar.r(i8, 0);
                            dVar.t(jC2);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 55:
                        if (t(i8, obj, i5)) {
                            int iB = B(obj, j);
                            z3 = false;
                            dVar.r(i8, 0);
                            dVar.p(iB);
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 56:
                        if (t(i8, obj, i5)) {
                            long jC3 = C(obj, j);
                            dVar.r(i8, 1);
                            dVar.o(jC3);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 57:
                        if (t(i8, obj, i5)) {
                            int iB2 = B(obj, j);
                            dVar.r(i8, 5);
                            dVar.n(iB2);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 58:
                        if (t(i8, obj, i5)) {
                            boolean zBooleanValue = ((Boolean) jyb.j(obj, j)).booleanValue();
                            dVar.r(i8, 0);
                            dVar.k(zBooleanValue ? (byte) 1 : (byte) 0);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 59:
                        if (t(i8, obj, i5)) {
                            U(i8, unsafe.getObject(obj, j), zl3Var);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 60:
                        if (t(i8, obj, i5)) {
                            zl3Var.U(i8, unsafe.getObject(obj, j), q(i5));
                        }
                        z = true;
                        c = 5;
                        break;
                    case 61:
                        if (t(i8, obj, i5)) {
                            zl3Var.M(i8, (i41) unsafe.getObject(obj, j));
                        }
                        z = true;
                        c = 5;
                        break;
                    case 62:
                        z3 = false;
                        if (t(i8, obj, i5)) {
                            int iB3 = B(obj, j);
                            dVar.r(i8, 0);
                            dVar.s(iB3);
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 63:
                        if (t(i8, obj, i5)) {
                            int iB4 = B(obj, j);
                            z3 = false;
                            dVar.r(i8, 0);
                            dVar.p(iB4);
                            z = true;
                            c = 5;
                        }
                        z = true;
                        c = 5;
                        break;
                    case 64:
                        if (t(i8, obj, i5)) {
                            int iB5 = B(obj, j);
                            dVar.r(i8, 5);
                            dVar.n(iB5);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 65:
                        if (t(i8, obj, i5)) {
                            long jC4 = C(obj, j);
                            dVar.r(i8, z7 ? 1 : 0);
                            dVar.o(jC4);
                        }
                        z = true;
                        c = 5;
                        break;
                    case 66:
                        z4 = false;
                        if (t(i8, obj, i5)) {
                            int iB6 = B(obj, j);
                            dVar.r(i8, 0);
                            dVar.s((iB6 >> 31) ^ (iB6 << 1));
                            z = z7 ? 1 : 0;
                            c = 5;
                        }
                        z = z7 ? 1 : 0;
                        c = 5;
                        break;
                    case 67:
                        if (t(i8, obj, i5)) {
                            long jC5 = C(obj, j);
                            long j7 = (jC5 >> 63) ^ (jC5 << (z7 ? 1L : 0L));
                            z4 = false;
                            dVar.r(i8, 0);
                            dVar.t(j7);
                            z = z7 ? 1 : 0;
                            c = 5;
                        }
                        z = z7 ? 1 : 0;
                        c = 5;
                        break;
                    case 68:
                        if (t(i8, obj, i5)) {
                            zl3Var.R(i8, unsafe.getObject(obj, j), q(i5));
                        }
                        z = z7 ? 1 : 0;
                        c = 5;
                        break;
                    default:
                        z = z7 ? 1 : 0;
                        c = 5;
                        break;
                }
                i5 += 3;
                z5 = z;
                i4 = i9;
                kVar = kVar;
            }
            ((m) kVar).getClass();
            ((e) obj).unknownFields.e(zl3Var);
            return;
        }
        int length2 = iArr.length;
        int i19 = 0;
        while (i19 < length2) {
            int iS2 = S(i19);
            int i20 = iArr[i19];
            switch (R(iS2)) {
                case 0:
                    i2 = i3;
                    if (r(i19, obj)) {
                        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(jyb.c.c(obj, iS2 & i2));
                        dVar.r(i20, 1);
                        dVar.o(jDoubleToRawLongBits3);
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 1:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iFloatToRawIntBits3 = Float.floatToRawIntBits(jyb.c.d(obj, iS2 & i2));
                        dVar.r(i20, 5);
                        dVar.n(iFloatToRawIntBits3);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 2:
                    i2 = i3;
                    if (r(i19, obj)) {
                        long jI = jyb.i(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.t(jI);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 3:
                    i2 = i3;
                    if (r(i19, obj)) {
                        long jI2 = jyb.i(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.t(jI2);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 4:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iH = jyb.h(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.p(iH);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 5:
                    i2 = i3;
                    if (r(i19, obj)) {
                        long jI3 = jyb.i(obj, iS2 & i2);
                        dVar.r(i20, 1);
                        dVar.o(jI3);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 6:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iH2 = jyb.h(obj, iS2 & i2);
                        dVar.r(i20, 5);
                        dVar.n(iH2);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 7:
                    i2 = i3;
                    if (r(i19, obj)) {
                        boolean zA2 = jyb.c.a(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.k(zA2 ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 8:
                    i2 = i3;
                    if (r(i19, obj)) {
                        U(i20, jyb.j(obj, iS2 & i2), zl3Var);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 9:
                    i2 = i3;
                    if (r(i19, obj)) {
                        zl3Var.U(i20, jyb.j(obj, iS2 & i2), q(i19));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 10:
                    i2 = i3;
                    if (r(i19, obj)) {
                        zl3Var.M(i20, (i41) jyb.j(obj, iS2 & i2));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 11:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iH3 = jyb.h(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.s(iH3);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 12:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iH4 = jyb.h(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.p(iH4);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 13:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iH5 = jyb.h(obj, iS2 & i2);
                        dVar.r(i20, 5);
                        dVar.n(iH5);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 14:
                    i2 = i3;
                    if (r(i19, obj)) {
                        long jI4 = jyb.i(obj, iS2 & i2);
                        dVar.r(i20, 1);
                        dVar.o(jI4);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 15:
                    i2 = i3;
                    if (r(i19, obj)) {
                        int iH6 = jyb.h(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.s((iH6 >> 31) ^ (iH6 << 1));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 16:
                    i2 = i3;
                    if (r(i19, obj)) {
                        long jI5 = jyb.i(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.t((jI5 << 1) ^ (jI5 >> 63));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 17:
                    i2 = i3;
                    if (r(i19, obj)) {
                        zl3Var.R(i20, jyb.j(obj, iS2 & i2), q(i19));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 18:
                    i2 = i3;
                    i.A(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 19:
                    i2 = i3;
                    i.E(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 20:
                    i2 = i3;
                    i.H(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 21:
                    i2 = i3;
                    i.P(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    i2 = i3;
                    i.G(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    i2 = i3;
                    i.D(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    i2 = i3;
                    i.C(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    i2 = i3;
                    i.y(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    i2 = i3;
                    i.N(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    i2 = i3;
                    i.I(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, q(i19));
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    i2 = i3;
                    i.z(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    i2 = i3;
                    i.O(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 30:
                    i2 = i3;
                    i.B(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 31:
                    i2 = i3;
                    i.J(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    i2 = i3;
                    i.K(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 33:
                    i2 = i3;
                    i.L(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 34:
                    i2 = i3;
                    i.M(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, false);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 35:
                    i2 = i3;
                    i.A(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 36:
                    i2 = i3;
                    i.E(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 37:
                    i2 = i3;
                    i.H(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 38:
                    i2 = i3;
                    i.P(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 39:
                    i2 = i3;
                    i.G(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 40:
                    i2 = i3;
                    i.D(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 41:
                    i2 = i3;
                    i.C(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 42:
                    i2 = i3;
                    i.y(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 43:
                    i2 = i3;
                    i.O(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 44:
                    i2 = i3;
                    i.B(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 45:
                    i2 = i3;
                    i.J(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 46:
                    i2 = i3;
                    i.K(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 47:
                    i2 = i3;
                    i.L(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 48:
                    i2 = i3;
                    i.M(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, true);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 49:
                    i2 = i3;
                    i.F(iArr[i19], (List) jyb.j(obj, iS2 & i2), zl3Var, q(i19));
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 50:
                    i2 = i3;
                    T(zl3Var, i20, jyb.j(obj, iS2 & i2), i19);
                    continue;
                    i19 += 3;
                    i3 = i2;
                    break;
                case 51:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) jyb.j(obj, iS2 & i2)).doubleValue());
                        dVar.r(i20, 1);
                        dVar.o(jDoubleToRawLongBits4);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 52:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iFloatToRawIntBits4 = Float.floatToRawIntBits(((Float) jyb.j(obj, iS2 & i2)).floatValue());
                        dVar.r(i20, 5);
                        dVar.n(iFloatToRawIntBits4);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 53:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        long jC6 = C(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.t(jC6);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 54:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        long jC7 = C(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.t(jC7);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 55:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iB7 = B(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.p(iB7);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 56:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        long jC8 = C(obj, iS2 & i2);
                        dVar.r(i20, 1);
                        dVar.o(jC8);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 57:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iB8 = B(obj, iS2 & i2);
                        dVar.r(i20, 5);
                        dVar.n(iB8);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 58:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        boolean zBooleanValue2 = ((Boolean) jyb.j(obj, iS2 & i2)).booleanValue();
                        dVar.r(i20, 0);
                        dVar.k(zBooleanValue2 ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 59:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        U(i20, jyb.j(obj, iS2 & i2), zl3Var);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 60:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        zl3Var.U(i20, jyb.j(obj, iS2 & i2), q(i19));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 61:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        zl3Var.M(i20, (i41) jyb.j(obj, iS2 & i2));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 62:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iB9 = B(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.s(iB9);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 63:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iB10 = B(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.p(iB10);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 64:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iB11 = B(obj, iS2 & i2);
                        dVar.r(i20, 5);
                        dVar.n(iB11);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 65:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        long jC9 = C(obj, iS2 & i2);
                        dVar.r(i20, 1);
                        dVar.o(jC9);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 66:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        int iB12 = B(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.s((iB12 >> 31) ^ (iB12 << 1));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 67:
                    i2 = i3;
                    if (t(i20, obj, i19)) {
                        long jC10 = C(obj, iS2 & i2);
                        dVar.r(i20, 0);
                        dVar.t((jC10 << 1) ^ (jC10 >> 63));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
                case 68:
                    if (t(i20, obj, i19)) {
                        i2 = i3;
                        zl3Var.R(i20, jyb.j(obj, iS2 & i3), q(i19));
                    }
                    i19 += 3;
                    i3 = i2;
                    break;
            }
            i2 = i3;
            i19 += 3;
            i3 = i2;
        }
        ((m) kVar).getClass();
        ((e) obj).unknownFields.e(zl3Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.tt9
    public final int h(e eVar) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iS = S(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iS;
            int i6 = 1237;
            int iHashCode = 37;
            switch (R(iS)) {
                case 0:
                    i = i3 * 53;
                    iB = lx5.b(Double.doubleToLongBits(jyb.c.c(eVar, j)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(jyb.c.d(eVar, j));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = lx5.b(jyb.i(eVar, j));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = lx5.b(jyb.i(eVar, j));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = jyb.h(eVar, j);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = lx5.b(jyb.i(eVar, j));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = jyb.h(eVar, j);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zA = jyb.c.a(eVar, j);
                    Charset charset = lx5.a;
                    if (zA) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) jyb.j(eVar, j)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objJ = jyb.j(eVar, j);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = jyb.j(eVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = jyb.h(eVar, j);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = jyb.h(eVar, j);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = jyb.h(eVar, j);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = lx5.b(jyb.i(eVar, j));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = jyb.h(eVar, j);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = lx5.b(jyb.i(eVar, j));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objJ2 = jyb.j(eVar, j);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iB = jyb.j(eVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = jyb.j(eVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = lx5.b(Double.doubleToLongBits(((Double) jyb.j(eVar, j)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) jyb.j(eVar, j)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = lx5.b(C(eVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = lx5.b(C(eVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = B(eVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = lx5.b(C(eVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = B(eVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (t(i5, eVar, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) jyb.j(eVar, j)).booleanValue();
                        Charset charset2 = lx5.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = ((String) jyb.j(eVar, j)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = jyb.j(eVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = jyb.j(eVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = B(eVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = B(eVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = B(eVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = lx5.b(C(eVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = B(eVar, j);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = lx5.b(C(eVar, j));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (t(i5, eVar, i4)) {
                        i = i3 * 53;
                        iB = jyb.j(eVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        ((m) this.m).getClass();
        return eVar.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:222:0x060d A[PHI: r7
  0x060d: PHI (r7v3 int) = 
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v8 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v11 int)
  (r7v2 int)
  (r7v12 int)
  (r7v2 int)
  (r7v13 int)
  (r7v2 int)
  (r7v14 int)
  (r7v2 int)
  (r7v15 int)
  (r7v2 int)
  (r7v16 int)
  (r7v2 int)
  (r7v17 int)
  (r7v2 int)
  (r7v18 int)
  (r7v2 int)
  (r7v19 int)
  (r7v2 int)
  (r7v20 int)
  (r7v2 int)
  (r7v21 int)
  (r7v2 int)
  (r7v22 int)
  (r7v2 int)
  (r7v23 int)
  (r7v2 int)
  (r7v24 int)
  (r7v2 int)
  (r7v25 int)
  (r7v26 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v32 int)
  (r7v2 int)
  (r7v2 int)
  (r7v33 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v40 int)
  (r7v2 int)
 binds: [B:216:0x05f4, B:384:0x0a65, B:381:0x0a47, B:382:0x0a49, B:378:0x0a37, B:375:0x0a25, B:372:0x0a13, B:369:0x0a08, B:366:0x09fc, B:363:0x09e5, B:360:0x09cc, B:357:0x09b8, B:348:0x095f, B:333:0x08ca, B:334:0x08cc, B:330:0x08b4, B:331:0x08b6, B:327:0x089e, B:328:0x08a0, B:324:0x0888, B:325:0x088a, B:321:0x0872, B:322:0x0874, B:318:0x085c, B:319:0x085e, B:315:0x0846, B:316:0x0848, B:312:0x0830, B:313:0x0832, B:309:0x0818, B:310:0x081a, B:306:0x0802, B:307:0x0804, B:303:0x07ec, B:304:0x07ee, B:300:0x07d6, B:301:0x07d8, B:297:0x07c0, B:298:0x07c2, B:294:0x07aa, B:295:0x07ac, B:292:0x079d, B:283:0x075c, B:280:0x074f, B:277:0x073b, B:274:0x0727, B:271:0x0713, B:268:0x0707, B:265:0x06fb, B:260:0x06ea, B:257:0x06d6, B:253:0x06be, B:250:0x069e, B:251:0x06a0, B:247:0x068c, B:244:0x0679, B:241:0x0666, B:238:0x065a, B:234:0x064b, B:230:0x0632, B:226:0x0617, B:221:0x060c, B:219:0x05fc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.tt9
    public final int i(e eVar) {
        k kVar;
        int i;
        int iH;
        int iJ;
        int iF;
        int iG;
        int iA;
        int iH2;
        int i2;
        char c;
        int iH3;
        int iJ2;
        int iE;
        int iH4;
        int iJ3;
        int iD;
        int iH5;
        int iG2;
        int iB;
        int iE2;
        k kVar2 = this.m;
        ba7 ba7Var = this.n;
        int i3 = 1048575;
        Unsafe unsafe = p;
        int i4 = 1;
        boolean z = this.g;
        int[] iArr = this.a;
        if (!z) {
            int i5 = 1048575;
            int i6 = 0;
            int iP = 0;
            int i7 = 0;
            while (i6 < iArr.length) {
                int iS = S(i6);
                int i8 = iArr[i6];
                int iR = R(iS);
                if (iR <= 17) {
                    int i9 = iArr[i6 + 2];
                    int i10 = i9 & 1048575;
                    i = 1 << (i9 >>> 20);
                    kVar = kVar2;
                    if (i10 != i5) {
                        i7 = unsafe.getInt(eVar, i10);
                        i5 = i10;
                    }
                } else {
                    kVar = kVar2;
                    i = 0;
                }
                long j = iS & 1048575;
                switch (iR) {
                    case 0:
                        if ((i7 & i) != 0) {
                            iP = xf6.p(i8, 8, iP);
                        }
                        break;
                    case 1:
                        if ((i7 & i) != 0) {
                            iP = xf6.p(i8, 4, iP);
                        }
                        break;
                    case 2:
                        if ((i7 & i) != 0) {
                            long j2 = unsafe.getLong(eVar, j);
                            iH = d.h(i8);
                            iJ = d.j(j2);
                            iF = iJ + iH;
                            iP += iF;
                        }
                        break;
                    case 3:
                        if ((i7 & i) != 0) {
                            long j3 = unsafe.getLong(eVar, j);
                            iH = d.h(i8);
                            iJ = d.j(j3);
                            iF = iJ + iH;
                            iP += iF;
                        }
                        break;
                    case 4:
                        if ((i7 & i) != 0) {
                            iF = d.f(unsafe.getInt(eVar, j)) + d.h(i8);
                            iP += iF;
                        }
                        break;
                    case 5:
                        if ((i7 & i) != 0) {
                            iF = d.d(i8);
                            iP += iF;
                        }
                        break;
                    case 6:
                        if ((i7 & i) != 0) {
                            iF = d.c(i8);
                            iP += iF;
                        }
                        break;
                    case 7:
                        if ((i7 & i) != 0) {
                            iP = xf6.p(i8, 1, iP);
                        }
                        break;
                    case 8:
                        if ((i7 & i) != 0) {
                            Object object = unsafe.getObject(eVar, j);
                            if (object instanceof i41) {
                                int iH6 = d.h(i8);
                                int size = ((i41) object).size();
                                iG = xf6.b(size, size, iH6, iP);
                            } else {
                                iG = d.g((String) object) + d.h(i8) + iP;
                            }
                            iP = iG;
                        }
                        break;
                    case 9:
                        if ((i7 & i) != 0) {
                            Object object2 = unsafe.getObject(eVar, j);
                            tt9 tt9VarQ = q(i6);
                            Class cls = i.a;
                            int iH7 = d.h(i8);
                            int iA2 = ((a) object2).a(tt9VarQ);
                            iP = xf6.b(iA2, iA2, iH7, iP);
                        }
                        break;
                    case 10:
                        if ((i7 & i) != 0) {
                            iA = d.a(i8, (i41) unsafe.getObject(eVar, j));
                            iP += iA;
                        }
                        break;
                    case 11:
                        if ((i7 & i) != 0) {
                            int i11 = unsafe.getInt(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.i(i11);
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 12:
                        if ((i7 & i) != 0) {
                            int i12 = unsafe.getInt(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.f(i12);
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 13:
                        if ((i7 & i) != 0) {
                            iP = xf6.p(i8, 4, iP);
                        }
                        break;
                    case 14:
                        if ((i7 & i) != 0) {
                            c = '\b';
                            iP = xf6.p(i8, 8, iP);
                        }
                        break;
                    case 15:
                        if ((i7 & i) != 0) {
                            int i13 = unsafe.getInt(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.i((i13 >> 31) ^ (i13 << 1));
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 16:
                        if ((i7 & i) != 0) {
                            long j4 = unsafe.getLong(eVar, j);
                            iH3 = d.h(i8);
                            iJ2 = d.j((j4 >> 63) ^ (j4 << 1));
                            iA = iJ2 + iH3;
                            iP += iA;
                        }
                        break;
                    case 17:
                        if ((i7 & i) != 0) {
                            iA = d.e(i8, (a) unsafe.getObject(eVar, j), q(i6));
                            iP += iA;
                        }
                        break;
                    case 18:
                        iA = i.f(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 19:
                        iA = i.d(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 20:
                        iA = i.j(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 21:
                        iA = i.t(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        iA = i.h(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        iA = i.f(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                        iA = i.d(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                        List list = (List) unsafe.getObject(eVar, j);
                        Class cls2 = i.a;
                        int size2 = list.size();
                        iP += size2 == 0 ? 0 : (d.h(i8) + 1) * size2;
                        break;
                    case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        iA = i.q(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        iA = i.l(i8, (List) unsafe.getObject(eVar, j), q(i6));
                        iP += iA;
                        break;
                    case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        iA = i.a(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        iA = i.r(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 30:
                        iA = i.b(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 31:
                        iA = i.d(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        iA = i.f(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 33:
                        iA = i.m(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 34:
                        iA = i.o(i8, (List) unsafe.getObject(eVar, j));
                        iP += iA;
                        break;
                    case 35:
                        int iG3 = i.g((List) unsafe.getObject(eVar, j));
                        if (iG3 > 0) {
                            iP = xf6.b(iG3, d.h(i8), iG3, iP);
                        }
                        break;
                    case 36:
                        int iE3 = i.e((List) unsafe.getObject(eVar, j));
                        if (iE3 > 0) {
                            iP = xf6.b(iE3, d.h(i8), iE3, iP);
                        }
                        break;
                    case 37:
                        int iK = i.k((List) unsafe.getObject(eVar, j));
                        if (iK > 0) {
                            iP = xf6.b(iK, d.h(i8), iK, iP);
                        }
                        break;
                    case 38:
                        int iU = i.u((List) unsafe.getObject(eVar, j));
                        if (iU > 0) {
                            iP = xf6.b(iU, d.h(i8), iU, iP);
                        }
                        break;
                    case 39:
                        int i14 = i.i((List) unsafe.getObject(eVar, j));
                        if (i14 > 0) {
                            iP = xf6.b(i14, d.h(i8), i14, iP);
                        }
                        break;
                    case 40:
                        int iG4 = i.g((List) unsafe.getObject(eVar, j));
                        if (iG4 > 0) {
                            iP = xf6.b(iG4, d.h(i8), iG4, iP);
                        }
                        break;
                    case 41:
                        int iE4 = i.e((List) unsafe.getObject(eVar, j));
                        if (iE4 > 0) {
                            iP = xf6.b(iE4, d.h(i8), iE4, iP);
                        }
                        break;
                    case 42:
                        List list2 = (List) unsafe.getObject(eVar, j);
                        Class cls3 = i.a;
                        int size3 = list2.size();
                        if (size3 > 0) {
                            iP = xf6.b(size3, d.h(i8), size3, iP);
                        }
                        break;
                    case 43:
                        int iS2 = i.s((List) unsafe.getObject(eVar, j));
                        if (iS2 > 0) {
                            iP = xf6.b(iS2, d.h(i8), iS2, iP);
                        }
                        break;
                    case 44:
                        int iC = i.c((List) unsafe.getObject(eVar, j));
                        if (iC > 0) {
                            iP = xf6.b(iC, d.h(i8), iC, iP);
                        }
                        break;
                    case 45:
                        int iE5 = i.e((List) unsafe.getObject(eVar, j));
                        if (iE5 > 0) {
                            iP = xf6.b(iE5, d.h(i8), iE5, iP);
                        }
                        break;
                    case 46:
                        int iG5 = i.g((List) unsafe.getObject(eVar, j));
                        if (iG5 > 0) {
                            iP = xf6.b(iG5, d.h(i8), iG5, iP);
                        }
                        break;
                    case 47:
                        int iN = i.n((List) unsafe.getObject(eVar, j));
                        if (iN > 0) {
                            iP = xf6.b(iN, d.h(i8), iN, iP);
                        }
                        break;
                    case 48:
                        int iP2 = i.p((List) unsafe.getObject(eVar, j));
                        if (iP2 > 0) {
                            iP = xf6.b(iP2, d.h(i8), iP2, iP);
                        }
                        break;
                    case 49:
                        List list3 = (List) unsafe.getObject(eVar, j);
                        tt9 tt9VarQ2 = q(i6);
                        Class cls4 = i.a;
                        int size4 = list3.size();
                        if (size4 == 0) {
                            iE = 0;
                        } else {
                            iE = 0;
                            for (int i15 = 0; i15 < size4; i15++) {
                                iE += d.e(i8, (a) list3.get(i15), tt9VarQ2);
                            }
                        }
                        iP += iE;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(eVar, j);
                        Object objP = p(i6);
                        ba7Var.getClass();
                        iA = ba7.a(i8, object3, objP);
                        iP += iA;
                        break;
                    case 51:
                        if (t(i8, eVar, i6)) {
                            c = '\b';
                            iP = xf6.p(i8, 8, iP);
                        }
                        break;
                    case 52:
                        if (t(i8, eVar, i6)) {
                            iP = xf6.p(i8, 4, iP);
                        }
                        break;
                    case 53:
                        if (t(i8, eVar, i6)) {
                            long jC = C(eVar, j);
                            iH3 = d.h(i8);
                            iJ2 = d.j(jC);
                            iA = iJ2 + iH3;
                            iP += iA;
                        }
                        break;
                    case 54:
                        if (t(i8, eVar, i6)) {
                            long jC2 = C(eVar, j);
                            iH3 = d.h(i8);
                            iJ2 = d.j(jC2);
                            iA = iJ2 + iH3;
                            iP += iA;
                        }
                        break;
                    case 55:
                        if (t(i8, eVar, i6)) {
                            int iB2 = B(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.f(iB2);
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 56:
                        if (t(i8, eVar, i6)) {
                            iA = d.d(i8);
                            iP += iA;
                        }
                        break;
                    case 57:
                        if (t(i8, eVar, i6)) {
                            iA = d.c(i8);
                            iP += iA;
                        }
                        break;
                    case 58:
                        if (t(i8, eVar, i6)) {
                            iP = xf6.p(i8, 1, iP);
                        }
                        break;
                    case 59:
                        if (t(i8, eVar, i6)) {
                            Object object4 = unsafe.getObject(eVar, j);
                            if (object4 instanceof i41) {
                                int iH8 = d.h(i8);
                                int size5 = ((i41) object4).size();
                                iG = xf6.b(size5, size5, iH8, iP);
                            } else {
                                iG = d.g((String) object4) + d.h(i8) + iP;
                            }
                            iP = iG;
                        }
                        break;
                    case 60:
                        if (t(i8, eVar, i6)) {
                            Object object5 = unsafe.getObject(eVar, j);
                            tt9 tt9VarQ3 = q(i6);
                            Class cls5 = i.a;
                            int iH9 = d.h(i8);
                            int iA3 = ((a) object5).a(tt9VarQ3);
                            iP = xf6.b(iA3, iA3, iH9, iP);
                        }
                        break;
                    case 61:
                        if (t(i8, eVar, i6)) {
                            iA = d.a(i8, (i41) unsafe.getObject(eVar, j));
                            iP += iA;
                        }
                        break;
                    case 62:
                        if (t(i8, eVar, i6)) {
                            int iB3 = B(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.i(iB3);
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 63:
                        if (t(i8, eVar, i6)) {
                            int iB4 = B(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.f(iB4);
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 64:
                        if (t(i8, eVar, i6)) {
                            iP = xf6.p(i8, 4, iP);
                        }
                        break;
                    case 65:
                        if (t(i8, eVar, i6)) {
                            c = '\b';
                            iP = xf6.p(i8, 8, iP);
                        }
                        break;
                    case 66:
                        if (t(i8, eVar, i6)) {
                            int iB5 = B(eVar, j);
                            iH2 = d.h(i8);
                            i2 = d.i((iB5 >> 31) ^ (iB5 << 1));
                            iA = i2 + iH2;
                            iP += iA;
                        }
                        break;
                    case 67:
                        if (t(i8, eVar, i6)) {
                            long jC3 = C(eVar, j);
                            iH3 = d.h(i8);
                            iJ2 = d.j((jC3 >> 63) ^ (jC3 << 1));
                            iA = iJ2 + iH3;
                            iP += iA;
                        }
                        break;
                    case 68:
                        if (t(i8, eVar, i6)) {
                            iA = d.e(i8, (a) unsafe.getObject(eVar, j), q(i6));
                            iP += iA;
                        }
                        break;
                    default:
                        break;
                }
                i6 += 3;
                kVar2 = kVar;
            }
            ((m) kVar2).getClass();
            return eVar.unknownFields.b() + iP;
        }
        int i16 = 0;
        int iP3 = 0;
        while (i16 < iArr.length) {
            int iS3 = S(i16);
            int iR2 = R(iS3);
            int i17 = iArr[i16];
            int i18 = i3;
            long j5 = iS3 & i3;
            if (iR2 >= xu4.b.a && iR2 <= xu4.c.a) {
                int i19 = iArr[i16 + 2];
            }
            switch (iR2) {
                case 0:
                    if (r(i16, eVar)) {
                        iP3 = xf6.p(i17, 8, iP3);
                    }
                    break;
                case 1:
                    if (r(i16, eVar)) {
                        iP3 = xf6.p(i17, 4, iP3);
                    }
                    break;
                case 2:
                    if (r(i16, eVar)) {
                        long jI = jyb.i(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.j(jI);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 3:
                    if (r(i16, eVar)) {
                        long jI2 = jyb.i(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.j(jI2);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 4:
                    if (r(i16, eVar)) {
                        int iH10 = jyb.h(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.f(iH10);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 5:
                    if (r(i16, eVar)) {
                        iD = d.d(i17);
                        iP3 += iD;
                    }
                    break;
                case 6:
                    if (r(i16, eVar)) {
                        iD = d.c(i17);
                        iP3 += iD;
                    }
                    break;
                case 7:
                    int i20 = i4;
                    if (r(i16, eVar)) {
                        iP3 = xf6.p(i17, i20, iP3);
                    }
                    break;
                case 8:
                    if (r(i16, eVar)) {
                        Object objJ = jyb.j(eVar, j5);
                        if (objJ instanceof i41) {
                            int iH11 = d.h(i17);
                            int size6 = ((i41) objJ).size();
                            iB = xf6.b(size6, size6, iH11, iP3);
                            iP3 = iB;
                        } else {
                            iH5 = d.h(i17);
                            iG2 = d.g((String) objJ);
                            iP3 = iG2 + iH5 + iP3;
                        }
                    }
                    break;
                case 9:
                    if (r(i16, eVar)) {
                        Object objJ2 = jyb.j(eVar, j5);
                        tt9 tt9VarQ4 = q(i16);
                        Class cls6 = i.a;
                        int iH12 = d.h(i17);
                        int iA4 = ((a) objJ2).a(tt9VarQ4);
                        iP3 = xf6.b(iA4, iA4, iH12, iP3);
                    }
                    break;
                case 10:
                    if (r(i16, eVar)) {
                        iD = d.a(i17, (i41) jyb.j(eVar, j5));
                        iP3 += iD;
                    }
                    break;
                case 11:
                    if (r(i16, eVar)) {
                        int iH13 = jyb.h(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.i(iH13);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 12:
                    if (r(i16, eVar)) {
                        int iH14 = jyb.h(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.f(iH14);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 13:
                    if (r(i16, eVar)) {
                        iP3 = xf6.p(i17, 4, iP3);
                    }
                    break;
                case 14:
                    if (r(i16, eVar)) {
                        iP3 = xf6.p(i17, 8, iP3);
                    }
                    break;
                case 15:
                    if (r(i16, eVar)) {
                        int iH15 = jyb.h(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.i((iH15 >> 31) ^ (iH15 << 1));
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 16:
                    int i21 = i4;
                    if (r(i16, eVar)) {
                        long jI3 = jyb.i(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.j((jI3 >> 63) ^ (jI3 << i21));
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 17:
                    if (r(i16, eVar)) {
                        iD = d.e(i17, (a) jyb.j(eVar, j5), q(i16));
                        iP3 += iD;
                    }
                    break;
                case 18:
                    iD = i.f(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 19:
                    iD = i.d(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 20:
                    iD = i.j(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 21:
                    iD = i.t(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    iD = i.h(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    iD = i.f(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    iD = i.d(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    List list4 = (List) jyb.j(eVar, j5);
                    Class cls7 = i.a;
                    int size7 = list4.size();
                    iD = size7 == 0 ? 0 : (d.h(i17) + 1) * size7;
                    iP3 += iD;
                    break;
                case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    iD = i.q(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    iD = i.l(i17, (List) jyb.j(eVar, j5), q(i16));
                    iP3 += iD;
                    break;
                case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    iD = i.a(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    iD = i.r(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 30:
                    iD = i.b(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 31:
                    iD = i.d(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    iD = i.f(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 33:
                    iD = i.m(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 34:
                    iD = i.o(i17, (List) jyb.j(eVar, j5));
                    iP3 += iD;
                    break;
                case 35:
                    int iG6 = i.g((List) unsafe.getObject(eVar, j5));
                    if (iG6 > 0) {
                        iP3 = xf6.b(iG6, d.h(i17), iG6, iP3);
                    }
                    break;
                case 36:
                    int iE6 = i.e((List) unsafe.getObject(eVar, j5));
                    if (iE6 > 0) {
                        iP3 = xf6.b(iE6, d.h(i17), iE6, iP3);
                    }
                    break;
                case 37:
                    int iK2 = i.k((List) unsafe.getObject(eVar, j5));
                    if (iK2 > 0) {
                        iP3 = xf6.b(iK2, d.h(i17), iK2, iP3);
                    }
                    break;
                case 38:
                    int iU2 = i.u((List) unsafe.getObject(eVar, j5));
                    if (iU2 > 0) {
                        iP3 = xf6.b(iU2, d.h(i17), iU2, iP3);
                    }
                    break;
                case 39:
                    int i22 = i.i((List) unsafe.getObject(eVar, j5));
                    if (i22 > 0) {
                        iP3 = xf6.b(i22, d.h(i17), i22, iP3);
                    }
                    break;
                case 40:
                    int iG7 = i.g((List) unsafe.getObject(eVar, j5));
                    if (iG7 > 0) {
                        iP3 = xf6.b(iG7, d.h(i17), iG7, iP3);
                    }
                    break;
                case 41:
                    int iE7 = i.e((List) unsafe.getObject(eVar, j5));
                    if (iE7 > 0) {
                        iP3 = xf6.b(iE7, d.h(i17), iE7, iP3);
                    }
                    break;
                case 42:
                    List list5 = (List) unsafe.getObject(eVar, j5);
                    Class cls8 = i.a;
                    int size8 = list5.size();
                    if (size8 > 0) {
                        iP3 = xf6.b(size8, d.h(i17), size8, iP3);
                    }
                    break;
                case 43:
                    int iS4 = i.s((List) unsafe.getObject(eVar, j5));
                    if (iS4 > 0) {
                        iP3 = xf6.b(iS4, d.h(i17), iS4, iP3);
                    }
                    break;
                case 44:
                    int iC2 = i.c((List) unsafe.getObject(eVar, j5));
                    if (iC2 > 0) {
                        iP3 = xf6.b(iC2, d.h(i17), iC2, iP3);
                    }
                    break;
                case 45:
                    int iE8 = i.e((List) unsafe.getObject(eVar, j5));
                    if (iE8 > 0) {
                        iP3 = xf6.b(iE8, d.h(i17), iE8, iP3);
                    }
                    break;
                case 46:
                    int iG8 = i.g((List) unsafe.getObject(eVar, j5));
                    if (iG8 > 0) {
                        iP3 = xf6.b(iG8, d.h(i17), iG8, iP3);
                    }
                    break;
                case 47:
                    int iN2 = i.n((List) unsafe.getObject(eVar, j5));
                    if (iN2 > 0) {
                        iP3 = xf6.b(iN2, d.h(i17), iN2, iP3);
                    }
                    break;
                case 48:
                    int iP4 = i.p((List) unsafe.getObject(eVar, j5));
                    if (iP4 > 0) {
                        iP3 = xf6.b(iP4, d.h(i17), iP4, iP3);
                    }
                    break;
                case 49:
                    List list6 = (List) jyb.j(eVar, j5);
                    tt9 tt9VarQ5 = q(i16);
                    Class cls9 = i.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        iE2 = 0;
                    } else {
                        int i23 = 0;
                        iE2 = 0;
                        while (i23 < size9) {
                            iE2 = d.e(i17, (a) list6.get(i23), tt9VarQ5) + iE2;
                            i23++;
                            i4 = i4;
                        }
                    }
                    iP3 = iE2 + iP3;
                    break;
                case 50:
                    Object objJ3 = jyb.j(eVar, j5);
                    Object objP2 = p(i16);
                    ba7Var.getClass();
                    iD = ba7.a(i17, objJ3, objP2);
                    iP3 += iD;
                    break;
                case 51:
                    if (t(i17, eVar, i16)) {
                        iP3 = xf6.p(i17, 8, iP3);
                    }
                    break;
                case 52:
                    if (t(i17, eVar, i16)) {
                        iP3 = xf6.p(i17, 4, iP3);
                    }
                    break;
                case 53:
                    if (t(i17, eVar, i16)) {
                        long jC4 = C(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.j(jC4);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 54:
                    if (t(i17, eVar, i16)) {
                        long jC5 = C(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.j(jC5);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 55:
                    if (t(i17, eVar, i16)) {
                        int iB6 = B(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.f(iB6);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 56:
                    if (t(i17, eVar, i16)) {
                        iD = d.d(i17);
                        iP3 += iD;
                    }
                    break;
                case 57:
                    if (t(i17, eVar, i16)) {
                        iD = d.c(i17);
                        iP3 += iD;
                    }
                    break;
                case 58:
                    if (t(i17, eVar, i16)) {
                        iP3 = xf6.p(i17, i4, iP3);
                    }
                    break;
                case 59:
                    if (t(i17, eVar, i16)) {
                        Object objJ4 = jyb.j(eVar, j5);
                        if (objJ4 instanceof i41) {
                            int iH16 = d.h(i17);
                            int size10 = ((i41) objJ4).size();
                            iB = xf6.b(size10, size10, iH16, iP3);
                            iP3 = iB;
                        } else {
                            iH5 = d.h(i17);
                            iG2 = d.g((String) objJ4);
                            iP3 = iG2 + iH5 + iP3;
                        }
                    }
                    break;
                case 60:
                    if (t(i17, eVar, i16)) {
                        Object objJ5 = jyb.j(eVar, j5);
                        tt9 tt9VarQ6 = q(i16);
                        Class cls10 = i.a;
                        int iH17 = d.h(i17);
                        int iA5 = ((a) objJ5).a(tt9VarQ6);
                        iP3 = xf6.b(iA5, iA5, iH17, iP3);
                    }
                    break;
                case 61:
                    if (t(i17, eVar, i16)) {
                        iD = d.a(i17, (i41) jyb.j(eVar, j5));
                        iP3 += iD;
                    }
                    break;
                case 62:
                    if (t(i17, eVar, i16)) {
                        int iB7 = B(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.i(iB7);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 63:
                    if (t(i17, eVar, i16)) {
                        int iB8 = B(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.f(iB8);
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 64:
                    if (t(i17, eVar, i16)) {
                        iP3 = xf6.p(i17, 4, iP3);
                    }
                    break;
                case 65:
                    if (t(i17, eVar, i16)) {
                        iP3 = xf6.p(i17, 8, iP3);
                    }
                    break;
                case 66:
                    if (t(i17, eVar, i16)) {
                        int iB9 = B(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.i((iB9 >> 31) ^ (iB9 << 1));
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 67:
                    if (t(i17, eVar, i16)) {
                        long jC6 = C(eVar, j5);
                        iH4 = d.h(i17);
                        iJ3 = d.j((jC6 >> 63) ^ (jC6 << i4));
                        iP3 += iJ3 + iH4;
                    }
                    break;
                case 68:
                    if (t(i17, eVar, i16)) {
                        iD = d.e(i17, (a) jyb.j(eVar, j5), q(i16));
                        iP3 += iD;
                    }
                    break;
            }
            i16 += 3;
            i3 = i18;
            i4 = 1;
        }
        ((m) kVar2).getClass();
        return eVar.unknownFields.b() + iP3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // defpackage.tt9
    public final boolean j(e eVar, e eVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zX = true;
            if (i < length) {
                int iS = S(i);
                long j = iS & 1048575;
                switch (R(iS)) {
                    case 0:
                        if (!k(eVar, eVar2, i)) {
                            zX = false;
                        } else {
                            hyb hybVar = jyb.c;
                            if (Double.doubleToLongBits(hybVar.c(eVar, j)) != Double.doubleToLongBits(hybVar.c(eVar2, j))) {
                                zX = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(eVar, eVar2, i)) {
                            zX = false;
                        } else {
                            hyb hybVar2 = jyb.c;
                            if (Float.floatToIntBits(hybVar2.d(eVar, j)) != Float.floatToIntBits(hybVar2.d(eVar2, j))) {
                                zX = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(eVar, eVar2, i) || jyb.i(eVar, j) != jyb.i(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 3:
                        if (!k(eVar, eVar2, i) || jyb.i(eVar, j) != jyb.i(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 4:
                        if (!k(eVar, eVar2, i) || jyb.h(eVar, j) != jyb.h(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 5:
                        if (!k(eVar, eVar2, i) || jyb.i(eVar, j) != jyb.i(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 6:
                        if (!k(eVar, eVar2, i) || jyb.h(eVar, j) != jyb.h(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 7:
                        if (!k(eVar, eVar2, i)) {
                            zX = false;
                        } else {
                            hyb hybVar3 = jyb.c;
                            if (hybVar3.a(eVar, j) != hybVar3.a(eVar2, j)) {
                                zX = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(eVar, eVar2, i) || !i.x(jyb.j(eVar, j), jyb.j(eVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 9:
                        if (!k(eVar, eVar2, i) || !i.x(jyb.j(eVar, j), jyb.j(eVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 10:
                        if (!k(eVar, eVar2, i) || !i.x(jyb.j(eVar, j), jyb.j(eVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 11:
                        if (!k(eVar, eVar2, i) || jyb.h(eVar, j) != jyb.h(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 12:
                        if (!k(eVar, eVar2, i) || jyb.h(eVar, j) != jyb.h(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 13:
                        if (!k(eVar, eVar2, i) || jyb.h(eVar, j) != jyb.h(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 14:
                        if (!k(eVar, eVar2, i) || jyb.i(eVar, j) != jyb.i(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 15:
                        if (!k(eVar, eVar2, i) || jyb.h(eVar, j) != jyb.h(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 16:
                        if (!k(eVar, eVar2, i) || jyb.i(eVar, j) != jyb.i(eVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 17:
                        if (!k(eVar, eVar2, i) || !i.x(jyb.j(eVar, j), jyb.j(eVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    case 30:
                    case 31:
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zX = i.x(jyb.j(eVar, j), jyb.j(eVar2, j));
                        break;
                    case 50:
                        zX = i.x(jyb.j(eVar, j), jyb.j(eVar2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (jyb.h(eVar, j2) != jyb.h(eVar2, j2) || !i.x(jyb.j(eVar, j), jyb.j(eVar2, j))) {
                            zX = false;
                        }
                        break;
                }
                if (zX) {
                    i += 3;
                }
            } else {
                m mVar = (m) this.m;
                mVar.getClass();
                l lVar = eVar.unknownFields;
                mVar.getClass();
                if (lVar.equals(eVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean k(e eVar, e eVar2, int i) {
        return r(i, eVar) == r(i, eVar2);
    }

    public final void n(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (jyb.j(obj, S(i) & 1048575) == null) {
            return;
        }
        o(i);
    }

    public final void o(int i) {
        if (this.b[xf6.q(i, 3, 2, 1)] == null) {
            return;
        }
        aw7.a();
    }

    public final Object p(int i) {
        return this.b[(i / 3) * 2];
    }

    public final tt9 q(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        tt9 tt9Var = (tt9) objArr[i2];
        if (tt9Var != null) {
            return tt9Var;
        }
        tt9 tt9VarA = zx8.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = tt9VarA;
        return tt9VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & jyb.h(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iS = S(i);
        long j2 = iS & 1048575;
        switch (R(iS)) {
            case 0:
                if (Double.doubleToRawLongBits(jyb.c.c(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(jyb.c.d(obj, j2)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (jyb.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (jyb.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (jyb.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (jyb.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (jyb.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return jyb.c.a(obj, j2);
            case 8:
                Object objJ = jyb.j(obj, j2);
                if (objJ instanceof String) {
                    return !((String) objJ).isEmpty();
                }
                if (objJ instanceof i41) {
                    return !i41.b.equals(objJ);
                }
                zq9.b();
                return false;
            case 9:
                if (jyb.j(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !i41.b.equals(jyb.j(obj, j2));
            case 11:
                if (jyb.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (jyb.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (jyb.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (jyb.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (jyb.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (jyb.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (jyb.j(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                zq9.b();
                return false;
        }
    }

    public final boolean t(int i, Object obj, int i2) {
        return jyb.h(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void u(Object obj, int i, Object obj2, yr4 yr4Var, c cVar) throws InvalidProtocolBufferException {
        long jS = S(i) & 1048575;
        Object objJ = jyb.j(obj, jS);
        ba7 ba7Var = this.n;
        if (objJ == null) {
            ba7Var.getClass();
            objJ = y97.b.e();
            jyb.q(obj, jS, objJ);
        } else {
            ba7Var.getClass();
            if (!((y97) objJ).a) {
                Object objE = y97.b.e();
                ba7.b(objE, objJ);
                jyb.q(obj, jS, objE);
                objJ = objE;
            }
        }
        ba7Var.getClass();
        y97 y97Var = (y97) objJ;
        pda pdaVar = ((t97) obj2).a;
        cVar.z(2);
        b bVar = cVar.a;
        int iU = bVar.u(bVar.S());
        Object objJ2 = pdaVar.c;
        Object obj3 = pdaVar.e;
        Object objJ3 = obj3;
        while (true) {
            try {
                int iA = cVar.a();
                if (iA == Integer.MAX_VALUE || bVar.l()) {
                    break;
                }
                if (iA == 1) {
                    objJ2 = cVar.j((jgc) pdaVar.b, null, null);
                } else if (iA != 2) {
                    try {
                        if (!cVar.A()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!cVar.A()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objJ3 = cVar.j((jgc) pdaVar.d, obj3.getClass(), yr4Var);
                }
            } catch (Throwable th) {
                bVar.Z = iU;
                bVar.V();
                throw th;
            }
        }
        y97Var.put(objJ2, objJ3);
        bVar.Z = iU;
        bVar.V();
    }

    public final void v(int i, Object obj, Object obj2) {
        if (r(i, obj2)) {
            long jS = S(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                mn5.h(this.a[i], obj2);
                return;
            }
            tt9 tt9VarQ = q(i);
            if (!r(i, obj)) {
                if (s(object)) {
                    e eVarD = tt9VarQ.d();
                    tt9VarQ.a(eVarD, object);
                    unsafe.putObject(obj, jS, eVarD);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                M(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!s(object2)) {
                e eVarD2 = tt9VarQ.d();
                tt9VarQ.a(eVarD2, object2);
                unsafe.putObject(obj, jS, eVarD2);
                object2 = eVarD2;
            }
            tt9VarQ.a(object2, object);
        }
    }

    public final void w(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (t(i2, obj2, i)) {
            long jS = S(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                mn5.h(iArr[i], obj2);
                return;
            }
            tt9 tt9VarQ = q(i);
            if (!t(i2, obj, i)) {
                if (s(object)) {
                    e eVarD = tt9VarQ.d();
                    tt9VarQ.a(eVarD, object);
                    unsafe.putObject(obj, jS, eVarD);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                N(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!s(object2)) {
                e eVarD2 = tt9VarQ.d();
                tt9VarQ.a(eVarD2, object2);
                unsafe.putObject(obj, jS, eVarD2);
                object2 = eVarD2;
            }
            tt9VarQ.a(object2, object);
        }
    }

    public final Object x(int i, Object obj) {
        tt9 tt9VarQ = q(i);
        long jS = S(i) & 1048575;
        if (!r(i, obj)) {
            return tt9VarQ.d();
        }
        Object object = p.getObject(obj, jS);
        if (s(object)) {
            return object;
        }
        e eVarD = tt9VarQ.d();
        if (object != null) {
            tt9VarQ.a(eVarD, object);
        }
        return eVarD;
    }

    public final Object y(int i, Object obj, int i2) {
        tt9 tt9VarQ = q(i2);
        if (!t(i, obj, i2)) {
            return tt9VarQ.d();
        }
        Object object = p.getObject(obj, S(i2) & 1048575);
        if (s(object)) {
            return object;
        }
        e eVarD = tt9VarQ.d();
        if (object != null) {
            tt9VarQ.a(eVarD, object);
        }
        return eVarD;
    }
}
