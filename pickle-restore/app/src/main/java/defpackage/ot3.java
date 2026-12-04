package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ot3 {
    public static final m78 k = new gv2(new yo(4));
    public ar4 a;
    public xo3 b;
    public final Context c;
    public final e2f d;
    public jt3 e;
    public jt3 f;
    public volatile Thread g;
    public v20 h;
    public hc0 i;
    public Boolean j;

    public ot3(Context context) {
        e2f e2fVar = new e2f(12);
        jt3 jt3Var = jt3.H;
        this.c = context != null ? context.getApplicationContext() : null;
        this.d = e2fVar;
        if (jt3Var == null) {
            jt3Var.getClass();
            it3 it3Var = new it3(jt3Var);
            it3Var.c(jt3Var);
            jt3Var = new jt3(it3Var);
        }
        this.e = jt3Var;
        this.f = jt3Var;
        this.i = hc0.d;
        if (jt3Var.C && context == null) {
            sme.m("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(ya7 ya7Var, jt3 jt3Var, br4[] br4VarArr) {
        int i = ya7Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            jqb jqbVar = ya7Var.c[i2];
            Map map = (Map) jt3Var.F.get(i2);
            if (map != null && map.containsKey(jqbVar)) {
                Map map2 = (Map) jt3Var.F.get(i2);
                if (map2 != null && map2.get(jqbVar) != null) {
                    aw7.a();
                    return;
                }
                br4VarArr[i2] = null;
            }
        }
    }

    public static void b(ya7 ya7Var, jt3 jt3Var, br4[] br4VarArr) {
        for (int i = 0; i < ya7Var.a; i++) {
            int i2 = ya7Var.b[i];
            if (jt3Var.G.get(i) || jt3Var.x.contains(Integer.valueOf(i2))) {
                br4VarArr[i] = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    public static void c(ya7 ya7Var, jt3 jt3Var, br4[] br4VarArr) {
        br4 br4Var;
        int i = ya7Var.a;
        jqb[] jqbVarArr = ya7Var.c;
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(jqbVarArr[i2], jt3Var, map);
        }
        d(ya7Var.f, jt3Var, map);
        for (int i3 = 0; i3 < i; i3++) {
            qqb qqbVar = (qqb) map.get(Integer.valueOf(ya7Var.b[i3]));
            if (qqbVar != null) {
                iqb iqbVar = qqbVar.a;
                tr5 tr5Var = qqbVar.b;
                if (tr5Var.isEmpty()) {
                    br4Var = null;
                } else {
                    int iIndexOf = jqbVarArr[i3].b.indexOf(iqbVar);
                    if (iIndexOf < 0) {
                        iIndexOf = -1;
                    }
                    if (iIndexOf != -1) {
                        br4Var = new br4(iqbVar, kae.k(tr5Var));
                    } else {
                        br4Var = null;
                    }
                }
                br4VarArr[i3] = br4Var;
            }
        }
    }

    public static void d(jqb jqbVar, tqb tqbVar, HashMap map) {
        for (int i = 0; i < jqbVar.a; i++) {
            qqb qqbVar = (qqb) tqbVar.w.get(jqbVar.a(i));
            if (qqbVar != null) {
                int i2 = qqbVar.a.c;
                qqb qqbVar2 = (qqb) map.get(Integer.valueOf(i2));
                if (qqbVar2 == null || (qqbVar2.b.isEmpty() && !qqbVar.b.isEmpty())) {
                    map.put(Integer.valueOf(i2), qqbVar);
                }
            }
        }
    }

    public static Pair e(br4[] br4VarArr, int i) {
        for (int i2 = 0; i2 < br4VarArr.length; i2++) {
            br4 br4Var = br4VarArr[i2];
            if (br4Var != null && br4Var.a.c == i) {
                return Pair.create(br4Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(tr5 tr5Var, b bVar) {
        for (int i = 0; i < tr5Var.size(); i++) {
            for (int i2 = 0; i2 < bVar.c.size(); i2++) {
                if (((uf6) bVar.c.get(i2)).b.equals(tr5Var.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(b bVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(bVar.d)) {
            return 4;
        }
        String strH = h(str);
        String strH2 = h(bVar.d);
        if (strH2 == null || strH == null) {
            return (z && strH2 == null) ? 1 : 0;
        }
        if (strH2.startsWith(strH) || strH.startsWith(strH2)) {
            return 3;
        }
        String str2 = m1c.a;
        return strH2.split("-", 2)[0].equals(strH.split("-", 2)[0]) ? 2 : 0;
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    public static br4 j(jqb jqbVar, int[][] iArr, jt3 jt3Var) {
        jt3Var.q.getClass();
        iqb iqbVar = null;
        ht3 ht3Var = null;
        int i = 0;
        for (int i2 = 0; i2 < jqbVar.a; i2++) {
            iqb iqbVarA = jqbVar.a(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < iqbVarA.a; i3++) {
                if (jp0.k(iArr2[i3], jt3Var.D)) {
                    ht3 ht3Var2 = new ht3(iArr2[i3], iqbVarA.d[i3]);
                    if (ht3Var != null) {
                        if (kv2.a.e(ht3Var2.b, ht3Var.b).e(ht3Var2.a, ht3Var.a).g() > 0) {
                            iqbVar = iqbVarA;
                            i = i3;
                            ht3Var = ht3Var2;
                        }
                    } else {
                        iqbVar = iqbVarA;
                        i = i3;
                        ht3Var = ht3Var2;
                    }
                }
            }
        }
        if (iqbVar == null) {
            return null;
        }
        return new br4(iqbVar, i);
    }

    public static Pair k(int i, ya7 ya7Var, int[][][] iArr, lt3 lt3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccessU;
        ya7 ya7Var2 = ya7Var;
        ArrayList arrayList = new ArrayList();
        int i3 = ya7Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ya7Var2.b[i4]) {
                jqb jqbVar = ya7Var2.c[i4];
                for (int i5 = 0; i5 < jqbVar.a; i5++) {
                    iqb iqbVarA = jqbVar.a(i5);
                    f99 f99VarA = lt3Var.a(i4, iqbVarA, iArr[i4][i5]);
                    int i6 = iqbVarA.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        mt3 mt3Var = (mt3) f99VarA.get(i7);
                        int iA = mt3Var.a();
                        if (zArr[i7] || iA == 0) {
                            i2 = i3;
                        } else {
                            if (iA == 1) {
                                randomAccessU = tr5.u(mt3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(mt3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    mt3 mt3Var2 = (mt3) f99VarA.get(i8);
                                    int i9 = i3;
                                    if (mt3Var2.a() == 2 && mt3Var.b(mt3Var2)) {
                                        arrayList2.add(mt3Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccessU = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccessU);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            ya7Var2 = ya7Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((mt3) list.get(i10)).c;
        }
        mt3 mt3Var3 = (mt3) list.get(0);
        return Pair.create(new br4(mt3Var3.b, iArr2), Integer.valueOf(mt3Var3.a));
    }

    public final void i(tqb tqbVar) {
        if (tqbVar == null) {
            return;
        }
        if (tqbVar instanceof jt3) {
            this.f = (jt3) tqbVar;
            return;
        }
        it3 it3Var = new it3(this.f);
        it3Var.c(tqbVar);
        this.f = new jt3(it3Var);
    }

    public final void l(tqb tqbVar) {
        if (tqbVar instanceof jt3) {
            m((jt3) tqbVar);
        }
        it3 it3Var = new it3(this.e);
        it3Var.c(tqbVar);
        m(new jt3(it3Var));
    }

    public final void m(jt3 jt3Var) {
        boolean zEquals = this.e.equals(jt3Var);
        this.e = jt3Var;
        if (zEquals) {
            return;
        }
        if (jt3Var.C && this.c == null) {
            sme.m("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        ar4 ar4Var = this.a;
        if (ar4Var != null) {
            ar4Var.g.d(10, jt3Var).b();
        }
    }
}
