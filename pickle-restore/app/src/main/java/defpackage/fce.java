package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fce {
    public static final pt2 a = pt2.y1;
    public static final bvb b = bvb.d;
    public static final pt2 c = pt2.D1;
    public static final ija d = ija.a;
    public static final pt2 e = pt2.g;
    public static final bvb f = bvb.c;
    public static final pt2 g = pt2.X;
    public static final bvb h = bvb.a;
    public static final pt2 i = pt2.A1;

    public static final Object a(ly3 ly3Var, kotlin.jvm.functions.Function0<Object> b75Var, mc3 mc3Var) {
        Object obj;
        kz7 kz7VarH;
        Object objI;
        i9 i9Var;
        if (((fl7) ly3Var).a.B1) {
            fl7 fl7Var = (fl7) ly3Var;
            if (!fl7Var.a.B1) {
                gu5.b("visitAncestors called on an unattached node");
            }
            fl7 fl7Var2 = fl7Var.a.e;
            yg6 yg6VarI = m1f.i(ly3Var);
            loop0: while (true) {
                obj = null;
                if (yg6VarI == null) {
                    break;
                }
                if ((((fl7) yg6VarI.T1.g).d & 524288) != 0) {
                    while (fl7Var2 != null) {
                        if ((fl7Var2.c & 524288) != 0) {
                            fl7 fl7VarE = fl7Var2;
                            qr7 qr7Var = null;
                            while (fl7VarE != null) {
                                if (fl7VarE instanceof iy0) {
                                    obj = fl7VarE;
                                    break loop0;
                                }
                                if ((fl7VarE.c & 524288) != 0 && (fl7VarE instanceof oy3)) {
                                    int i2 = 0;
                                    for (fl7 fl7Var3 = ((oy3) fl7VarE).D1; fl7Var3 != null; fl7Var3 = fl7Var3.f) {
                                        if ((fl7Var3.c & 524288) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                fl7VarE = fl7Var3;
                                            } else {
                                                if (qr7Var == null) {
                                                    qr7Var = new qr7(new fl7[16]);
                                                }
                                                if (fl7VarE != null) {
                                                    qr7Var.b(fl7VarE);
                                                    fl7VarE = null;
                                                }
                                                qr7Var.b(fl7Var3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                fl7VarE = m1f.e(qr7Var);
                            }
                        }
                        fl7Var2 = fl7Var2.e;
                    }
                }
                yg6VarI = yg6VarI.w();
                fl7Var2 = (yg6VarI == null || (i9Var = yg6VarI.T1) == null) ? null : (wdb) i9Var.f;
            }
            iy0 iy0Var = (iy0) obj;
            if (iy0Var != null && (objI = iy0Var.I((kz7VarH = m1f.h(ly3Var)), new nk(4, b75Var, kz7VarH), mc3Var)) == af3.a) {
                return objI;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static d56 b(c56 c56Var) {
        float f2;
        d56 d56Var = new d56(0.2f, 3.2f, 0.22f, 1.6f, 9.0f, 0.45f, 0.9f, 0.32f, 0.18f, 0.012f, 0.6f);
        switch (c56Var.ordinal()) {
            case 0:
                return d56Var;
            case 1:
                return d56.a(d56Var, 0.24f, 2.6f, 0.11f, 1.4f, 0.0f, 0.35f, 0.0f, 0.11f, 0.022f, 1.1f, 2135901183);
            case 2:
            case 8:
                return d56.a(d56Var, 0.1f, 4.5f, 0.42f, 1.1f, 0.0f, 0.25f, 0.18f, 0.4f, 0.004f, 0.0f, 2144158719);
            case 3:
                return d56.a(d56Var, 0.0f, 0.0f, 0.0f, 1.7f, 7.5f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 2147426303);
            case 4:
                return d56.a(d56Var, 0.26f, 2.4f, 0.55f, 0.9f, 0.0f, 0.15f, 0.26f, 0.4f, 0.004f, 0.0f, 2144093183);
            case 5:
            case 6:
            case 10:
                int iOrdinal = c56Var.ordinal();
                if (iOrdinal != 6) {
                    f2 = iOrdinal != 10 ? 1.1f : 0.9f;
                } else {
                    f2 = 1.2f;
                }
                return d56.a(d56Var, 0.05f, 6.0f, 0.55f, f2, c56Var == c56.Metal ? 11.0f : 9.0f, 0.4f, 0.1f, 0.5f, 0.002f, 0.0f, 2144142335);
            case 7:
                return d56.a(d56Var, 0.22f, 2.6f, 0.38f, 1.0f, 0.0f, 0.22f, 0.0f, 0.3f, 0.008f, 0.7f, 2135901183);
            case 9:
                return d56.a(d56Var, 0.16f, 3.0f, 0.3f, 1.3f, 0.0f, 0.35f, 0.0f, 0.0f, 0.01f, 0.0f, 2145338367);
            case 11:
                return d56.a(d56Var, 0.18f, 3.6f, 0.24f, 2.1f, 0.0f, 0.55f, 0.0f, 0.0f, 0.0f, 0.0f, 2147435519);
            default:
                d21.g();
                return null;
        }
    }

    public static List c(rpa rpaVar, int i2, rpa rpaVar2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iT = rpaVar.t(i2);
        int i3 = i2 + iT;
        int iF = rpaVar.f(rpaVar.b, rpaVar.q(i2));
        int iF2 = rpaVar.f(rpaVar.b, rpaVar.q(i3));
        int i4 = iF2 - iF;
        boolean z5 = i2 >= 0 && (rpaVar.b[(rpaVar.q(i2) * 5) + 1] & 201326592) != 0;
        rpaVar2.v(iT);
        rpaVar2.w(i4, rpaVar2.t);
        if (rpaVar.g < i3) {
            rpaVar.A(i3);
        }
        if (rpaVar.k < iF2) {
            rpaVar.B(iF2, i3);
        }
        int[] iArr = rpaVar2.b;
        int i5 = rpaVar2.t;
        int i6 = i5 * 5;
        System.arraycopy(rpaVar.b, i2 * 5, iArr, i6, (i3 * 5) - (i2 * 5));
        Object[] objArr = rpaVar2.c;
        int i7 = rpaVar2.i;
        System.arraycopy(rpaVar.c, iF, objArr, i7, i4);
        int i8 = rpaVar2.v;
        iArr[i6 + 2] = i8;
        int i9 = i5 - i2;
        int i10 = i5 + iT;
        int iF3 = i7 - rpaVar2.f(iArr, i5);
        int i11 = rpaVar2.m;
        int i12 = rpaVar2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i13 = i11;
        int i14 = i5;
        while (i14 < i10) {
            if (i14 != i5) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i9;
            }
            int[] iArr2 = iArr;
            iArr2[(i14 * 5) + 4] = rpa.h(rpaVar2.f(iArr, i14) + iF3, i13 < i14 ? 0 : rpaVar2.k, i12, length);
            if (i14 == i13) {
                i13++;
            }
            i14++;
            i5 = i5;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        rpaVar2.m = i13;
        int iB = qpa.b(rpaVar.d, i2, rpaVar.o());
        int iB2 = qpa.b(rpaVar.d, i3, rpaVar.o());
        if (iB < iB2) {
            ArrayList arrayList = rpaVar.d;
            ArrayList arrayList2 = new ArrayList(iB2 - iB);
            for (int i16 = iB; i16 < iB2; i16++) {
                b95 b95Var = (b95) arrayList.get(i16);
                b95Var.a += i9;
                arrayList2.add(b95Var);
            }
            rpaVar2.d.addAll(qpa.b(rpaVar2.d, rpaVar2.t, rpaVar2.o()), arrayList2);
            arrayList.subList(iB, iB2).clear();
            list = arrayList2;
        } else {
            list = vj4.a;
        }
        if (!list.isEmpty()) {
            HashMap map = rpaVar.e;
            HashMap map2 = rpaVar2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i17 = 0; i17 < size; i17++) {
                }
            }
        }
        int i18 = rpaVar2.v;
        rpaVar2.N(i8);
        int iD = rpaVar.D(rpaVar.b, i2);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iD >= 0;
            if (z7) {
                rpaVar.O();
                rpaVar.a(iD - rpaVar.t);
                rpaVar.O();
            }
            rpaVar.a(i2 - rpaVar.t);
            boolean zG = rpaVar.G();
            if (z7) {
                rpaVar.L();
                rpaVar.i();
                rpaVar.L();
                rpaVar.i();
            }
            z4 = zG;
        } else {
            boolean zH = rpaVar.H(i2, iT);
            rpaVar.I(iF, i4, i2 - 1);
            z4 = zH;
        }
        if (z4) {
            p23.a("Unexpectedly removed anchors");
        }
        int i19 = rpaVar2.o;
        int i20 = iArr3[i6 + 1];
        rpaVar2.o = i19 + ((1073741824 & i20) != 0 ? 1 : i20 & 67108863);
        if (z2) {
            rpaVar2.t = i10;
            rpaVar2.i = i7 + i4;
        }
        if (z6) {
            rpaVar2.S(i8);
        }
        return list;
    }
}
