package defpackage;

import android.content.res.Configuration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class dk8 {
    public static final dk8 a = new dk8();
    public static final androidx.compose.runtime.MutableState<Object> b = j.f("en");
    public static final List c = at2.k(new vb8(m35.b, 400), new vb8(m35.c, 500), new vb8(m35.d, 500), new vb8(m35.e, 700));
    public static final LinkedHashMap d;
    public static final int e;

    static {
        List listK = at2.k(Integer.valueOf(R.font.noto_sans_kr_variable), Integer.valueOf(R.font.noto_sans_jp_variable));
        int iD = cb7.d(at2.e(listK, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        for (Object obj : listK) {
            int iIntValue = ((Number) obj).intValue();
            List<vb8> list = c;
            ArrayList arrayList = new ArrayList(at2.e(list, 10));
            for (vb8 vb8Var : list) {
                m35 m35Var = (m35) vb8Var.a;
                int iIntValue2 = ((Number) vb8Var.b).intValue();
                if (1 > iIntValue2 || iIntValue2 >= 1001) {
                    hu5.a("'wght' value must be in [1, 1000]. Actual: " + iIntValue2);
                }
                arrayList.add(new md9(iIntValue, m35Var, new l35(new k35(iIntValue2))));
            }
            linkedHashMap.put(obj, new p25(arrayList));
        }
        d = linkedHashMap;
        e = 131329;
    }

    public static long a(double d2, Composer composer) {
        return pne.g(d2 / ((double) ((jz3) ((f95) composer).k(w33.h)).d0()));
    }

    public static l25 b() {
        return (l25) bb7.h(Integer.valueOf(c()), d);
    }

    public static int c() {
        return x16.d((String) ((androidx.compose.runtime.MutableState<Object>) b).getValue(), "ja") ? R.font.noto_sans_jp_variable : R.font.noto_sans_kr_variable;
    }

    public static bp6 d(double d2, double d3) {
        yo6.a(0.15f);
        return new bp6(d3 < d2 * 1.448d ? 17 : 0, 0.15f, 2);
    }

    public static mlb e(bd9 bd9Var, long j, double d2, String str, Double d3, int i, Double d4, Composer composer, int i2, int i3) {
        double dDoubleValue;
        int i4;
        int i5;
        bd9Var.getClass();
        if ((i3 & 4) != 0) {
            Double d5 = bd9Var.G;
            dDoubleValue = d5 != null ? d5.doubleValue() : 16.0d;
        } else {
            dDoubleValue = d2;
        }
        String str2 = (i3 & 8) != 0 ? bd9Var.H : str;
        Double d6 = (i3 & 16) != 0 ? bd9Var.I : d3;
        if ((i3 & 32) != 0) {
            String str3 = bd9Var.L;
            if (x16.d(str3, "center")) {
                i5 = 3;
            } else {
                i5 = x16.d(str3, "trailing") ? 6 : 5;
            }
            i4 = i5;
        } else {
            i4 = i;
        }
        Double d7 = (i3 & 64) != 0 ? bd9Var.K : d4;
        double dDoubleValue2 = (d7 == null || d7.doubleValue() <= dDoubleValue * 1.2d) ? dDoubleValue * 1.2d : d7.doubleValue();
        long jA = a(dDoubleValue, composer);
        m35 m35VarF = f(str2, d6);
        l25 l25VarB = b();
        long jH = pne.h(0);
        long jA2 = a(dDoubleValue2, composer);
        bm8 bm8Var = new bm8();
        bp6 bp6VarD = d(dDoubleValue, dDoubleValue2);
        Locale locale = ((Configuration) ((f95) composer).k(AndroidCompositionLocals_androidKt.a)).getLocales().get(0);
        return new mlb(j, jA, m35VarF, l25VarB, bd9Var.M ? "tnum" : null, jH, i4, jA2, bm8Var, bp6VarD, x16.d(locale != null ? locale.getLanguage() : null, "ko") ? e : 0, 12943128);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r4.equals("semibold") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r4.equals("medium") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        return defpackage.m35.c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.m35 f(java.lang.String r4, java.lang.Double r5) {
        /*
            if (r5 == 0) goto L25
            double r0 = r5.doubleValue()
            r2 = 4646624099911598080(0x407c200000000000, double:450.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L12
            m35 r4 = defpackage.m35.b
            return r4
        L12:
            double r4 = r5.doubleValue()
            r0 = 4648928676283416576(0x4084500000000000, double:650.0)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 >= 0) goto L22
            m35 r4 = defpackage.m35.c
            return r4
        L22:
            m35 r4 = defpackage.m35.e
            return r4
        L25:
            if (r4 == 0) goto L5c
            int r5 = r4.hashCode()
            r0 = -1078030475(0xffffffffbfbe8f75, float:-1.488753)
            if (r5 == r0) goto L50
            r0 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r5 == r0) goto L44
            r0 = 1223860979(0x48f2a2f3, float:496919.6)
            if (r5 == r0) goto L3b
            goto L5c
        L3b:
            java.lang.String r5 = "semibold"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L59
            goto L5c
        L44:
            java.lang.String r5 = "bold"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4d
            goto L5c
        L4d:
            m35 r4 = defpackage.m35.e
            return r4
        L50:
            java.lang.String r5 = "medium"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L59
            goto L5c
        L59:
            m35 r4 = defpackage.m35.c
            return r4
        L5c:
            m35 r4 = defpackage.m35.b
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk8.f(java.lang.String, java.lang.Double):m35");
    }
}
