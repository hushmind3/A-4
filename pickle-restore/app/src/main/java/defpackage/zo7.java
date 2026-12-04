package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zo7 {
    public final v7 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public zo7(v7 v7Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iG;
        int i5;
        this.a = v7Var;
        this.b = i;
        if (fa3.j(j) != 0 || fa3.i(j) != 0) {
            hu5.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) v7Var.f;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                i3 = 0;
                z = false;
                break;
            }
            ac8 ac8Var = (ac8) arrayList2.get(i6);
            fo foVar = ac8Var.a;
            int iH = fa3.h(j);
            if (fa3.c(j)) {
                i4 = i6;
                iG = fa3.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i4 = i6;
                iG = fa3.g(j);
            }
            i3 = 0;
            ao aoVar = new ao(foVar, this.b - i7, i2, ha3.b(0, iH, 0, iG, 5));
            float fB = aoVar.b() + f;
            hkb hkbVar = aoVar.d;
            int i8 = i7 + hkbVar.g;
            arrayList.add(new zb8(aoVar, ac8Var.b, ac8Var.c, i7, i8, f, fB));
            if (!hkbVar.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != at2.i((ArrayList) this.a.f)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = fB;
            }
            z = true;
            i7 = i8;
            f = fB;
            break;
        }
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = fa3.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            zb8 zb8Var = (zb8) arrayList.get(i9);
            List list = zb8Var.a.f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                q69 q69Var = (q69) list.get(i10);
                arrayList4.add(q69Var != null ? zb8Var.a(q69Var) : null);
            }
            et2.v(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.c).size()) {
            int size4 = ((List) this.a.c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = zs2.X(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public final void a(long j, float[] fArr) {
        j(ukb.f(j));
        k(ukb.e(j));
        x79 x79Var = new x79();
        x79Var.a = 0;
        rxe.e(this.h, j, new lw0(j, fArr, x79Var, new w79()));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(i, arrayList));
        ao aoVar = zb8Var.a;
        return aoVar.d.e(i - zb8Var.d) + zb8Var.f;
    }

    public final int c(int i, boolean z) {
        int iF;
        l(i);
        ArrayList arrayList = this.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(i, arrayList));
        ao aoVar = zb8Var.a;
        int i2 = i - zb8Var.d;
        hkb hkbVar = aoVar.d;
        if (z) {
            Layout layout = hkbVar.f;
            ThreadLocal threadLocal = lkb.a;
            if (layout.getEllipsisCount(i2) <= 0 || hkbVar.b != TextUtils.TruncateAt.END) {
                v7 v7VarC = hkbVar.c();
                Layout layout2 = (Layout) v7VarC.b;
                iF = v7VarC.I(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iF = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iF = hkbVar.f(i2);
        }
        return iF + zb8Var.b;
    }

    public final int d(int i) {
        int iB;
        int length = ((ou) this.a.b).b.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iB = arrayList.size() - 1;
        } else {
            iB = i < 0 ? 0 : rxe.b(i, arrayList);
        }
        zb8 zb8Var = (zb8) arrayList.get(iB);
        return zb8Var.a.d.g(zb8Var.d(i)) + zb8Var.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.d(arrayList, f));
        int i = zb8Var.c - zb8Var.b;
        int i2 = zb8Var.d;
        if (i == 0) {
            return i2;
        }
        ao aoVar = zb8Var.a;
        float f2 = f - zb8Var.f;
        hkb hkbVar = aoVar.d;
        int i3 = (int) f2;
        int i4 = hkbVar.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = hkbVar.f.getLineForVertical(i3 - hkbVar.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        l(i);
        ArrayList arrayList = this.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(i, arrayList));
        ao aoVar = zb8Var.a;
        return aoVar.d.h(i - zb8Var.d) + zb8Var.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.d(arrayList, fIntBitsToFloat));
        int i2 = zb8Var.c;
        int i3 = zb8Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        ao aoVar = zb8Var.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - zb8Var.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        hkb hkbVar = aoVar.d;
        int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits));
        Layout layout = hkbVar.f;
        int lineForVertical = layout.getLineForVertical(iIntBitsToFloat - hkbVar.h);
        if (lineForVertical >= hkbVar.g) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (hkbVar.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(q69 q69Var, int i, zq9 zq9Var) {
        long jB;
        long j;
        float f = q69Var.b;
        ArrayList arrayList = this.h;
        int iD = rxe.d(arrayList, f);
        float f2 = ((zb8) arrayList.get(iD)).g;
        float f3 = q69Var.d;
        if (f2 >= f3 || iD == arrayList.size() - 1) {
            zb8 zb8Var = (zb8) arrayList.get(iD);
            return zb8Var.b(zb8Var.a.c(zb8Var.c(q69Var), i, zq9Var), true);
        }
        int iD2 = rxe.d(arrayList, f3);
        long jB2 = ukb.b;
        while (true) {
            jB = ukb.b;
            if (!ukb.b(jB2, jB) || iD > iD2) {
                break;
            }
            zb8 zb8Var2 = (zb8) arrayList.get(iD);
            jB2 = zb8Var2.b(zb8Var2.a.c(zb8Var2.c(q69Var), i, zq9Var), true);
            iD++;
        }
        if (ukb.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = ukb.b;
            if (!ukb.b(jB, j) || iD > iD2) {
                break;
            }
            zb8 zb8Var3 = (zb8) arrayList.get(iD2);
            jB = zb8Var3.b(zb8Var3.a.c(zb8Var3.c(q69Var), i, zq9Var), true);
            iD2--;
        }
        return ukb.b(jB, j) ? jB2 : wme.a((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void i(vh1 vh1Var, long j, yia yiaVar, mhb mhbVar, j94 j94Var) {
        vh1Var.i();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zb8 zb8Var = (zb8) arrayList.get(i);
            zb8Var.a.f(vh1Var, j, yiaVar, mhbVar, j94Var);
            vh1Var.n(0.0f, zb8Var.a.b());
        }
        vh1Var.o();
    }

    public final void j(int i) {
        ou ouVar = (ou) this.a.b;
        if (i < 0 || i >= ouVar.b.length()) {
            StringBuilder sbM = qz3.m(i, "offset(", ") is out of bounds [0, ");
            sbM.append(ouVar.b.length());
            sbM.append(')');
            hu5.a(sbM.toString());
        }
    }

    public final void k(int i) {
        ou ouVar = (ou) this.a.b;
        if (i < 0 || i > ouVar.b.length()) {
            StringBuilder sbM = qz3.m(i, "offset(", ") is out of bounds [0, ");
            sbM.append(ouVar.b.length());
            sbM.append(']');
            hu5.a(sbM.toString());
        }
    }

    public final void l(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        hu5.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')');
    }
}
