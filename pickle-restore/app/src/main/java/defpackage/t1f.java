package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t1f {
    public static final j5b a = new j5b(21);

    public static final void a(i80 i80Var, Composer composer, int i) {
        int i2;
        androidx.compose.animation.core.FiniteAnimationSpec uw4VarF;
        yw2 yw2Var = i80Var.a;
        f95 f95Var = (f95) composer;
        f95Var.g0(1504298731);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? f95Var.g(i80Var) : f95Var.i(i80Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (f95Var.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = yw2Var.b;
            tv2 tv2VarC = ((hy2) bb7.h("active_color", linkedHashMap)).c();
            tv2VarC.getClass();
            double dB = je3.b((hy2) bb7.h("count", linkedHashMap));
            double dB2 = je3.b((hy2) bb7.h("dot_size", linkedHashMap));
            tv2 tv2VarC2 = ((hy2) bb7.h("inactive_color", linkedHashMap)).c();
            tv2VarC2.getClass();
            xre xreVarE = ((hy2) bb7.h("index", linkedHashMap)).e();
            xreVarE.getClass();
            double dB3 = je3.b((hy2) bb7.h("spacing", linkedHashMap));
            eo4 eo4Var = i80Var.c;
            double d = dB2;
            long j = ((gt2) f95Var.k(zb5.a)).a;
            int iMax = Math.max(0, (int) dB);
            Double dC = xreVarE.c(eo4Var);
            int iDoubleValue = dC != null ? (int) dC.doubleValue() : 0;
            long jA = zb5.a(tv2VarC.a, j);
            long jA2 = zb5.a(tv2VarC2.a, j);
            zc9 zc9Var = yw2Var.j;
            androidx.compose.animation.core.FiniteAnimationSpec uw4VarH = null;
            if (zc9Var != null) {
                androidx.compose.animation.core.CubicBezierEasing mh3Var = fm7.a;
                uw4VarH = fm7.h(zc9Var, eo4Var, null, null, 12);
            }
            androidx.compose.animation.core.FiniteAnimationSpec uw4Var = uw4VarH;
            double d2 = d / 2.0d;
            bja bjaVarA = new ek5(d2, d2, d2, d2).a();
            Modifier modifier = i80Var.f;
            en7 en7Var = t4b.a;
            bja bjaVar = bjaVarA;
            int i3 = iDoubleValue;
            Modifier modifierE = modifier.e(t4b.d(i80Var.b, eo4Var, i80Var.d.c, null, null, null, null, null, f95Var, 805306368, 504));
            sk9 sk9VarA = rk9.a(new i30((float) dB3, true, new in3(14)), aj5.y1, f95Var, 0);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF = sxe.f(f95Var, modifierE);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(a23.f, f95Var, sk9VarA);
            gre.f(a23.e, f95Var, qh8VarM);
            gre.f(a23.g, f95Var, Integer.valueOf(iHashCode));
            gre.e(f95Var, a23.h);
            gre.f(a23.d, f95Var, modifierF);
            f95Var.e0(37404521);
            int i4 = 0;
            while (i4 < iMax) {
                int i5 = i3;
                long j2 = i4 == i5 ? jA : jA2;
                if (uw4Var != null) {
                    uw4VarF = uw4Var;
                } else {
                    androidx.compose.animation.core.CubicBezierEasing mh3Var2 = fm7.a;
                    uw4VarF = apc.f();
                }
                r0b r0bVarG = pm7.g(j2, uw4VarF, "page_dot", f95Var);
                double d3 = d;
                Modifier modifierL = doa.l(dl7.b, (float) d3);
                bja bjaVar2 = bjaVar;
                boolean zG = f95Var.g(bjaVar2) | f95Var.g(r0bVarG);
                Object objS = f95Var.S();
                if (zG || objS == h23.a) {
                    objS = new mi6(21, bjaVar2, r0bVarG);
                    f95Var.o0(objS);
                }
                sx0.a(kde.d(modifierL, (Function1) objS), f95Var, 0);
                i4++;
                d = d3;
                bjaVar = bjaVar2;
                i3 = i5;
            }
            f95Var.q(false);
            f95Var.q(true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new bd5(i80Var, i, 11);
        }
    }

    public static String b(String str, String str2) {
        List listK = at2.k(d4b.p0(str).toString(), d4b.p0(str2).toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return zs2.P(arrayList, " ", null, null, null, 62);
    }

    public static void c(int i, int i2) {
        String strF;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strF = x1f.f("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    in3.n(by8.j(i2, "negative size: "));
                    return;
                }
                strF = x1f.f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void d(int i, int i2) {
        if (i < 0 || i > i2) {
            lo3.g(f(i, i2, "index"));
        }
    }

    public static void e(int i, int i2, int i3) {
        String strF;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strF = f(i, i3, "start index");
            } else {
                strF = (i2 < 0 || i2 > i3) ? f(i2, i3, "end index") : x1f.f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static String f(int i, int i2, String str) {
        if (i < 0) {
            return x1f.f("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return x1f.f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        in3.n(by8.j(i2, "negative size: "));
        return null;
    }
}
