package com.google.protobuf;

import defpackage.cp4;
import defpackage.d21;
import defpackage.i41;
import defpackage.mn5;
import defpackage.zl3;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final l f = new l(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public l(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static l c() {
        return new l(0, new int[8], new Object[8], true);
    }

    public final void a(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final int b() {
        int iH;
        int iJ;
        int iD;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iD = d.d(i5);
                } else if (i6 == 2) {
                    iD = d.a(i5, (i41) this.c[i3]);
                } else if (i6 == 3) {
                    iH = d.h(i5) * 2;
                    iJ = ((l) this.c[i3]).b();
                } else {
                    if (i6 != 5) {
                        d21.q(InvalidProtocolBufferException.b());
                        return 0;
                    }
                    ((Integer) this.c[i3]).getClass();
                    iD = d.c(i5);
                }
                i2 = iD + i2;
            } else {
                long jLongValue = ((Long) this.c[i3]).longValue();
                iH = d.h(i5);
                iJ = d.j(jLongValue);
            }
            i2 = iJ + iH + i2;
        }
        this.d = i2;
        return i2;
    }

    public final void d(int i, Object obj) {
        if (!this.e) {
            mn5.e();
            return;
        }
        a(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(zl3 zl3Var) throws CodedOutputStream$OutOfSpaceException {
        if (this.a == 0) {
            return;
        }
        zl3Var.getClass();
        d dVar = (d) zl3Var.b;
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            Object obj = this.c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                long jLongValue = ((Long) obj).longValue();
                dVar.r(i3, 0);
                dVar.t(jLongValue);
            } else if (i4 == 1) {
                long jLongValue2 = ((Long) obj).longValue();
                dVar.r(i3, 1);
                dVar.o(jLongValue2);
            } else if (i4 == 2) {
                zl3Var.M(i3, (i41) obj);
            } else if (i4 == 3) {
                dVar.r(i3, 3);
                ((l) obj).e(zl3Var);
                dVar.r(i3, 4);
            } else if (i4 != 5) {
                cp4.l(InvalidProtocolBufferException.b());
                return;
            } else {
                int iIntValue = ((Integer) obj).intValue();
                dVar.r(i3, 5);
                dVar.n(iIntValue);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        int i = this.a;
        if (i == lVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = lVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = lVar.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
