package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jkb {
    public final ikb a;
    public final zo7 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public jkb(ikb ikbVar, zo7 zo7Var, long j) {
        this.a = ikbVar;
        this.b = zo7Var;
        this.c = j;
        ArrayList arrayList = zo7Var.h;
        float fD = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((zb8) arrayList.get(0)).a.d.d(0);
        if (!arrayList.isEmpty()) {
            zb8 zb8Var = (zb8) zs2.Q(arrayList);
            hkb hkbVar = zb8Var.a.d;
            fD = hkbVar.d(hkbVar.g - 1) + zb8Var.f;
        }
        this.e = fD;
        this.f = zo7Var.g;
    }

    public final cd9 a(int i) {
        zo7 zo7Var = this.b;
        zo7Var.k(i);
        int length = ((ou) zo7Var.a.b).b.length();
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(i == length ? arrayList.size() - 1 : rxe.b(i, arrayList));
        return zb8Var.a.d.f.isRtlCharAt(zb8Var.d(i)) ? cd9.b : cd9.a;
    }

    public final q69 b(int i) {
        float fJ;
        float fJ2;
        float fI;
        float fI2;
        zo7 zo7Var = this.b;
        zo7Var.j(i);
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.b(i, arrayList));
        ao aoVar = zb8Var.a;
        int iD = zb8Var.d(i);
        CharSequence charSequence = aoVar.e;
        if (iD < 0 || iD >= charSequence.length()) {
            StringBuilder sbM = qz3.m(iD, "offset(", ") is out of bounds [0,");
            sbM.append(charSequence.length());
            sbM.append(')');
            hu5.a(sbM.toString());
        }
        hkb hkbVar = aoVar.d;
        int iG = hkbVar.g(iD);
        float fH = hkbVar.h(iG);
        float fE = hkbVar.e(iG);
        Layout layout = hkbVar.f;
        boolean z = layout.getParagraphDirection(iG) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fI = hkbVar.j(iD, false);
                fI2 = hkbVar.j(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fI = hkbVar.i(iD, false);
                fI2 = hkbVar.i(iD + 1, true);
            } else {
                fJ = hkbVar.j(iD, false);
                fJ2 = hkbVar.j(iD + 1, true);
            }
            float f = fI;
            fJ = fI2;
            fJ2 = f;
        } else {
            fJ = hkbVar.i(iD, false);
            fJ2 = hkbVar.i(iD + 1, true);
        }
        RectF rectF = new RectF(fJ, fH, fJ2, fE);
        return zb8Var.a(new q69(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final q69 c(int i) {
        zo7 zo7Var = this.b;
        zo7Var.k(i);
        int length = ((ou) zo7Var.a.b).b.length();
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(i == length ? arrayList.size() - 1 : rxe.b(i, arrayList));
        ao aoVar = zb8Var.a;
        int iD = zb8Var.d(i);
        CharSequence charSequence = aoVar.e;
        hkb hkbVar = aoVar.d;
        if (iD < 0 || iD > charSequence.length()) {
            StringBuilder sbM = qz3.m(iD, "offset(", ") is out of bounds [0,");
            sbM.append(charSequence.length());
            sbM.append(']');
            hu5.a(sbM.toString());
        }
        float fI = hkbVar.i(iD, false);
        int iG = hkbVar.g(iD);
        return zb8Var.a(new q69(fI, hkbVar.h(iG), fI, hkbVar.e(iG)));
    }

    public final boolean d() {
        zo7 zo7Var = this.b;
        return zo7Var.c || ((float) ((int) (this.c & 4294967295L))) < zo7Var.e;
    }

    public final boolean e() {
        return ((float) ((int) (this.c >> 32))) < this.b.d || d();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jkb) {
            jkb jkbVar = (jkb) obj;
            if (x16.d(this.a, jkbVar.a) && this.b == jkbVar.b && qw5.a(this.c, jkbVar.c) && this.d == jkbVar.d && this.e == jkbVar.e && this.f.equals(jkbVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i) {
        zo7 zo7Var = this.b;
        zo7Var.l(i);
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(i, arrayList));
        ao aoVar = zb8Var.a;
        int i2 = i - zb8Var.d;
        hkb hkbVar = aoVar.d;
        return hkbVar.f.getLineLeft(i2) + (i2 == hkbVar.g + (-1) ? hkbVar.j : 0.0f);
    }

    public final float g(int i) {
        zo7 zo7Var = this.b;
        zo7Var.l(i);
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(i, arrayList));
        ao aoVar = zb8Var.a;
        int i2 = i - zb8Var.d;
        hkb hkbVar = aoVar.d;
        return hkbVar.f.getLineRight(i2) + (i2 == hkbVar.g + (-1) ? hkbVar.k : 0.0f);
    }

    public final int h(int i) {
        zo7 zo7Var = this.b;
        zo7Var.l(i);
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(i, arrayList));
        ao aoVar = zb8Var.a;
        return aoVar.d.f.getLineStart(i - zb8Var.d) + zb8Var.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + x7b.f(x7b.f(je3.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31), this.e, 31);
    }

    public final cd9 i(int i) {
        zo7 zo7Var = this.b;
        zo7Var.k(i);
        int length = ((ou) zo7Var.a.b).b.length();
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(i == length ? arrayList.size() - 1 : rxe.b(i, arrayList));
        ao aoVar = zb8Var.a;
        int iD = zb8Var.d(i);
        hkb hkbVar = aoVar.d;
        return hkbVar.f.getParagraphDirection(hkbVar.g(iD)) == 1 ? cd9.a : cd9.b;
    }

    public final go j(int i, int i2) {
        zo7 zo7Var = this.b;
        ou ouVar = (ou) zo7Var.a.b;
        if (i < 0 || i > i2 || i2 > ouVar.b.length()) {
            StringBuilder sbN = ig0.n("Start(", i, ") or End(", i2, ") is out of range [0..");
            sbN.append(ouVar.b.length());
            sbN.append("), or start > end!");
            hu5.a(sbN.toString());
        }
        if (i == i2) {
            return ko.a();
        }
        go goVarA = ko.a();
        rxe.e(zo7Var.h, wme.a(i, i2), new rc2(goVarA, i, i2, 2));
        return goVarA;
    }

    public final long k(int i) {
        int iT;
        int iE;
        int iE2;
        zo7 zo7Var = this.b;
        zo7Var.k(i);
        int length = ((ou) zo7Var.a.b).b.length();
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(i == length ? arrayList.size() - 1 : rxe.b(i, arrayList));
        ao aoVar = zb8Var.a;
        int iD = zb8Var.d(i);
        w0 w0VarK = aoVar.d.k();
        if (w0VarK.B(w0VarK.T(iD))) {
            w0VarK.k(iD);
            iT = iD;
            while (iT != -1 && (!w0VarK.B(iT) || w0VarK.x(iT))) {
                iT = w0VarK.T(iT);
            }
        } else {
            w0VarK.k(iD);
            if (w0VarK.A(iD)) {
                iT = (!w0VarK.y(iD) || w0VarK.w(iD)) ? w0VarK.T(iD) : iD;
            } else {
                iT = w0VarK.w(iD) ? w0VarK.T(iD) : -1;
            }
        }
        if (iT == -1) {
            iT = iD;
        }
        if (w0VarK.x(w0VarK.E(iD))) {
            w0VarK.k(iD);
            iE = iD;
            while (iE != -1 && (w0VarK.B(iE) || !w0VarK.x(iE))) {
                iE = w0VarK.E(iE);
            }
        } else {
            w0VarK.k(iD);
            if (w0VarK.w(iD)) {
                if (!w0VarK.y(iD) || w0VarK.A(iD)) {
                    iE2 = w0VarK.E(iD);
                    iE = iE2;
                } else {
                    iE = iD;
                }
            } else if (w0VarK.A(iD)) {
                iE2 = w0VarK.E(iD);
                iE = iE2;
            } else {
                iE = -1;
            }
        }
        if (iE != -1) {
            iD = iE;
        }
        return zb8Var.b(wme.a(iT, iD), false);
    }

    public final boolean l(int i) {
        zo7 zo7Var = this.b;
        zo7Var.l(i);
        ArrayList arrayList = zo7Var.h;
        Layout layout = ((zb8) arrayList.get(rxe.c(i, arrayList))).a.d.f;
        ThreadLocal threadLocal = lkb.a;
        return layout.getEllipsisCount(i) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) qw5.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
