package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm7 {
    public static final androidx.compose.animation.core.CubicBezierEasing a = new androidx.compose.animation.core.CubicBezierEasing(0.42f, 0.0f, 1.0f, 1.0f);
    public static final androidx.compose.animation.core.CubicBezierEasing b = new androidx.compose.animation.core.CubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f);
    public static final androidx.compose.animation.core.CubicBezierEasing c = new androidx.compose.animation.core.CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f);

    public static androidx.compose.animation.core.FiniteAnimationSpec<Float> a(jn7 jn7Var, Double d, Double d2) {
        jn7Var.getClass();
        int iH = ic7.h(((d2 == null && (d2 = jn7Var.b) == null) ? 0.0d : d2.doubleValue()) * 1000.0d);
        if (iH < 0) {
            iH = 0;
        }
        aue aueVar = jn7Var.a;
        if (aueVar instanceof in7) {
            int iH2 = ic7.h((d != null ? d.doubleValue() : ((in7) aueVar).g) * 1000.0d);
            if (iH2 <= 0) {
                return new qqa(iH);
            }
            in7 in7Var = (in7) aueVar;
            return new ytb(iH2, iH, new androidx.compose.animation.core.CubicBezierEasing((float) in7Var.c, (float) in7Var.d, (float) in7Var.e, (float) in7Var.f));
        }
        if (aueVar instanceof fn7) {
            int iH3 = ic7.h((d != null ? d.doubleValue() : ((fn7) aueVar).d) * 1000.0d);
            return iH3 <= 0 ? new qqa(iH) : new ytb(iH3, iH, f(((fn7) aueVar).c));
        }
        if (aueVar instanceof hn7) {
            hn7 hn7Var = (hn7) aueVar;
            double d3 = 6.283185307179586d / hn7Var.c;
            return new di3(apc.g((float) hn7Var.d, (float) (d3 * d3), null, 4), iH, 0.0f);
        }
        if (!(aueVar instanceof gn7)) {
            d21.g();
            return null;
        }
        gn7 gn7Var = (gn7) aueVar;
        double d4 = gn7Var.c;
        double d5 = gn7Var.d;
        double dSqrt = Math.sqrt(d5 / d4);
        return new di3(apc.g((float) (gn7Var.e / (Math.sqrt(d5 * d4) * 2.0d)), (float) (dSqrt * dSqrt), null, 4), iH, (float) gn7Var.f);
    }

    public static /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<Float> b(jn7 jn7Var, Double d, int i) {
        if ((i & 2) != 0) {
            d = null;
        }
        return a(jn7Var, null, d);
    }

    public static cm7 c(en7 en7Var, zc9 zc9Var, eo4 eo4Var, boolean z) {
        Double d;
        String str = en7Var.h;
        Map map = en7Var.c;
        if (x16.d(str, "identity")) {
            return null;
        }
        vm7 vm7Var = en7Var.a;
        int i = vm7Var == null ? -1 : em7.a[vm7Var.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new cm7(0.0d, null, 0.0d, 0.0d, null, false, 63);
                }
                Double d2 = (Double) map.get("enter_offset");
                return new cm7(0.0d, null, 0.0d, d2 != null ? d2.doubleValue() : 0.0d, null, false, 55);
            }
            Double d3 = (Double) map.get("from_scale");
            double dDoubleValue = d3 != null ? d3.doubleValue() : 1.0d;
            a28 a28VarN = n(zc9Var, en7Var, eo4Var);
            Double d4 = (Double) map.get("enter_offset");
            return new cm7(dDoubleValue, a28VarN, 0.0d, d4 != null ? d4.doubleValue() : 0.0d, null, false, 52);
        }
        Double d5 = (Double) map.get("enter_offset");
        double dDoubleValue2 = d5 != null ? d5.doubleValue() : 0.0d;
        if (z && (d = (Double) map.get("exit_offset")) != null) {
            dDoubleValue2 = d.doubleValue();
        }
        double d6 = dDoubleValue2;
        Double d7 = (Double) map.get("from_scale");
        double dDoubleValue3 = d7 != null ? d7.doubleValue() : 1.0d;
        a28 a28VarN2 = n(zc9Var, en7Var, eo4Var);
        Double d8 = (Double) map.get("blur_radius");
        return new cm7(dDoubleValue3, a28VarN2, d8 != null ? d8.doubleValue() : 0.0d, d6, null, false, 48);
    }

    public static androidx.compose.animation.core.FiniteAnimationSpec<Float> d(jn7 jn7Var) {
        return b(jn7Var, null, 3);
    }

    public static gya e() {
        return apc.g(1.0f, 1500.0f, null, 4);
    }

    public static he4 f(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1102672091) {
            if (iHashCode != 3365) {
                if (iHashCode == 110414 && str.equals("out")) {
                    return b;
                }
            } else if (str.equals("in")) {
                return a;
            }
        } else if (str.equals("linear")) {
            return ie4.b;
        }
        return c;
    }

    public static jn7 g(zc9 zc9Var, Boolean bool) {
        jn7 jn7Var;
        zc9Var.getClass();
        en7 en7Var = zc9Var.a;
        if (bool != null) {
            jn7Var = (jn7) en7Var.b.get(bool.booleanValue() ? "enter" : "exit");
        } else {
            jn7Var = null;
        }
        jn7 jn7Var2 = zc9Var.b;
        if (jn7Var2 != null) {
            return jn7Var2;
        }
        if (jn7Var != null) {
            return jn7Var;
        }
        Map map = en7Var.b;
        Map map2 = en7Var.b;
        jn7 jn7Var3 = (jn7) map.get("main");
        if (jn7Var3 != null || (jn7Var3 = (jn7) map2.get("enter")) != null) {
            return jn7Var3;
        }
        if (map2.size() == 1) {
            return (jn7) zs2.G(map2.values());
        }
        return null;
    }

    public static androidx.compose.animation.core.FiniteAnimationSpec<Float> h(zc9 zc9Var, eo4 eo4Var, Boolean bool, String str, int i) {
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        zc9Var.getClass();
        eo4Var.getClass();
        jn7 jn7VarG = str != null ? (jn7) zc9Var.a.b.get(str) : g(zc9Var, bool);
        if (jn7VarG == null) {
            return null;
        }
        xre xreVar = zc9Var.c;
        Double dC = xreVar != null ? xreVar.c(eo4Var) : null;
        xre xreVar2 = zc9Var.d;
        return a(jn7VarG, dC, xreVar2 != null ? xreVar2.c(eo4Var) : null);
    }

    public static float i(en7 en7Var, String str) {
        double dDoubleValue;
        Map map = en7Var.c;
        Double d = (Double) map.get(str);
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            Double d2 = (Double) map.get("scale");
            dDoubleValue = d2 != null ? d2.doubleValue() : 1.0d;
        }
        return (float) dDoubleValue;
    }

    public static androidx.compose.animation.core.FiniteAnimationSpec<Float> j(en7 en7Var) {
        Map map = en7Var.b;
        jn7 jn7Var = (jn7) map.get("enter");
        if (jn7Var == null) {
            jn7Var = (jn7) map.get("main");
        }
        return jn7Var != null ? b(jn7Var, null, 3) : apc.f();
    }

    public static Float k(en7 en7Var) {
        Double d = (Double) en7Var.c.get("fill_opacity");
        if (d != null) {
            if (d.doubleValue() <= 0.0d) {
                d = null;
            }
            if (d != null) {
                return Float.valueOf((float) d.doubleValue());
            }
        }
        return null;
    }

    public static double l(en7 en7Var) {
        en7Var.getClass();
        Double d = (Double) en7Var.c.get("min_hold");
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public static androidx.compose.animation.core.FiniteAnimationSpec<Float> m(androidx.compose.animation.core.FiniteAnimationSpec<Float> uw4Var) {
        uw4Var.getClass();
        if (uw4Var instanceof ytb) {
            ytb ytbVar = (ytb) uw4Var;
            return new ytb(ytbVar.a, ytbVar.b, ytbVar.c);
        }
        if (uw4Var instanceof gya) {
            gya gyaVar = (gya) uw4Var;
            return apc.g(gyaVar.a, gyaVar.b, null, 4);
        }
        if (!(uw4Var instanceof di3)) {
            return uw4Var instanceof qqa ? new qqa(((qqa) uw4Var).a) : apc.f();
        }
        di3 di3Var = (di3) uw4Var;
        gya gyaVar2 = di3Var.a;
        return new di3(apc.g(gyaVar2.a, gyaVar2.b, null, 4), di3Var.b, di3Var.c);
    }

    public static a28 n(zc9 zc9Var, en7 en7Var, eo4 eo4Var) {
        a28 a28Var;
        String strF;
        a28 a28Var2;
        zc9Var.getClass();
        en7Var.getClass();
        eo4Var.getClass();
        qw2 qw2Var = zc9Var.k;
        if (qw2Var != null && (strF = iz5.f(pr4.b(qw2Var, eo4Var))) != null && (a28Var2 = (a28) en7.i.get(strF)) != null) {
            return a28Var2;
        }
        String str = en7Var.g;
        return (str == null || (a28Var = (a28) en7.i.get(str)) == null) ? new a28(0.5d, 0.5d) : a28Var;
    }

    public static dm7 o(yw2 yw2Var, eo4 eo4Var) {
        qw2 qw2Var;
        qw2 qw2Var2;
        yw2Var.getClass();
        eo4Var.getClass();
        zc9 zc9Var = yw2Var.j;
        if (zc9Var == null) {
            return new dm7(null, null);
        }
        en7 en7Var = zc9Var.h;
        if (en7Var == null) {
            en7Var = zc9Var.a;
        }
        dn7 dn7Var = zc9Var.g;
        cm7 cm7Var = dn7Var != null ? new cm7(0.0d, null, 0.0d, 0.0d, dn7Var.a(), !dn7Var.a.equals("move_bottom"), 15) : null;
        cm7 cm7VarC = cm7Var == null ? c(en7Var, zc9Var, eo4Var, false) : cm7Var;
        if (cm7Var == null) {
            cm7Var = c(en7Var, zc9Var, eo4Var, true);
        }
        yc9 yc9Var = zc9Var.j;
        if (yc9Var != null && ((qw2Var2 = yc9Var.a) == null || pr4.e(pr4.b(qw2Var2, eo4Var)))) {
            cm7VarC = c(yc9Var.b, zc9Var, eo4Var, false);
        }
        yc9 yc9Var2 = zc9Var.i;
        if (yc9Var2 != null && ((qw2Var = yc9Var2.a) == null || pr4.e(pr4.b(qw2Var, eo4Var)))) {
            cm7Var = c(yc9Var2.b, zc9Var, eo4Var, true);
        }
        return new dm7(cm7VarC, cm7Var);
    }
}
