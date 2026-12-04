package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y77 {
    public static final androidx.compose.runtime.ProvidableCompositionLocal<Object> a = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(new b07(8));

    public static final void a(boolean z, androidx.compose.runtime.internal.ComposableLambda p03Var, Composer composer, int i) {
        androidx.compose.runtime.internal.ComposableLambda p03Var2;
        f95 f95Var;
        f95 f95Var2;
        f95 f95Var3 = (f95) composer;
        f95Var3.g0(1662662694);
        int i2 = i | (f95Var3.h(z) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= f95Var3.i(p03Var) ? 32 : 16;
        }
        if (f95Var3.V(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = (i2 & 14) == 4;
            Object objS = f95Var3.S();
            aj5 aj5Var = h23.a;
            if (z2 || objS == aj5Var) {
                if (z) {
                    androidx.compose.runtime.ProvidableCompositionLocal<Object> hc4Var = qt2.a;
                    long j = ht2.z;
                    objS = new ot2(j, ht2.j, ht2.A, ht2.k, ht2.e, ht2.E, ht2.n, ht2.F, ht2.o, ht2.R, ht2.t, ht2.S, ht2.u, ht2.a, ht2.g, ht2.I, ht2.r, ht2.Q, ht2.s, j, ht2.f, ht2.d, ht2.b, ht2.h, ht2.c, ht2.i, ht2.x, ht2.y, ht2.D, ht2.J, ht2.P, ht2.K, ht2.L, ht2.M, ht2.N, ht2.O, ht2.B, ht2.C, ht2.l, ht2.m, ht2.G, ht2.H, ht2.p, ht2.q, ht2.T, ht2.U, ht2.v, ht2.w);
                } else {
                    objS = qt2.d();
                }
                f95Var3.o0(objS);
            }
            ot2 ot2Var = (ot2) objS;
            mlb mlbVar = (mlb) f95Var3.k(gkb.a);
            ft5 ft5Var = (ft5) f95Var3.k(ct5.a);
            alb albVar = (alb) f95Var3.k(blb.a);
            dk8 dk8Var = dk8.a;
            l25 l25VarB = dk8.b();
            boolean zG = f95Var3.g(l25VarB);
            Object objS2 = f95Var3.S();
            if (zG || objS2 == aj5Var) {
                mlb mlbVar2 = dvb.d;
                mlb mlbVar3 = dvb.e;
                mlb mlbVar4 = dvb.f;
                mlb mlbVar5 = dvb.g;
                mlb mlbVar6 = dvb.h;
                mlb mlbVar7 = dvb.i;
                mlb mlbVar8 = dvb.m;
                mlb mlbVar9 = dvb.n;
                mlb mlbVar10 = dvb.o;
                mlb mlbVar11 = dvb.a;
                mlb mlbVar12 = dvb.b;
                mlb mlbVar13 = dvb.c;
                mlb mlbVar14 = dvb.j;
                mlb mlbVar15 = dvb.k;
                mlb mlbVar16 = dvb.l;
                avb avbVar = new avb(j3f.d(mlbVar2, l25VarB), j3f.d(mlbVar3, l25VarB), j3f.d(mlbVar4, l25VarB), j3f.d(mlbVar5, l25VarB), j3f.d(mlbVar6, l25VarB), j3f.d(mlbVar7, l25VarB), j3f.d(mlbVar8, l25VarB), j3f.d(mlbVar9, l25VarB), j3f.d(mlbVar10, l25VarB), j3f.d(mlbVar11, l25VarB), j3f.d(mlbVar12, l25VarB), j3f.d(mlbVar13, l25VarB), j3f.d(mlbVar14, l25VarB), j3f.d(mlbVar15, l25VarB), j3f.d(mlbVar16, l25VarB), mlbVar2, mlbVar3, mlbVar4, mlbVar5, mlbVar6, mlbVar7, mlbVar8, mlbVar9, mlbVar10, mlbVar11, mlbVar12, mlbVar13, mlbVar14, mlbVar15, mlbVar16);
                f95Var2 = f95Var3;
                f95Var2.o0(avbVar);
                objS2 = avbVar;
            } else {
                f95Var2 = f95Var3;
            }
            p03Var2 = p03Var;
            f95 f95Var4 = f95Var2;
            gc7.b(ot2Var, null, (avb) objS2, i5e.g(197436410, new gg(mlbVar, ft5Var, albVar, p03Var, 14), f95Var2), f95Var4, 3072);
            f95Var = f95Var4;
        } else {
            p03Var2 = p03Var;
            f95Var = f95Var3;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new h04(z, (r75) p03Var2, i, 3);
        }
    }

    public static final void b(long j, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(-308920316);
        int i2 = (f95Var.f(j) ? 32 : 16) | i;
        if (f95Var.V(i2 & 1, (i2 & 19) != 18)) {
            Modifier modifierD = doa.d(dy0.a.a(dl7.b, aj5.Y), 1.0f);
            WeakHashMap weakHashMap = ifc.w;
            sx0.a(fzc.c(modifierD.e(new tz3(gze.c(f95Var).i)), wo7.p(at2.k(new gt2(gt2.c(0.0f, j)), new gt2(j)), 0.0f, 0.0f, 14)), f95Var, 0);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new gv1(j, i, 3);
        }
    }
}
