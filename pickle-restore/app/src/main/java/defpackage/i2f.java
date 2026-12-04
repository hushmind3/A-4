package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i2f {
    public static final cib a = new cib(18);

    public static final void a(Modifier modifier, float f, long j, Composer composer, final int i, final int i2) {
        int i3;
        long jC;
        final float f2;
        final Modifier modifier2;
        final long j2;
        float f3;
        f95 f95Var = (f95) composer;
        f95Var.g0(75144485);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (f95Var.g(modifier) ? 4 : 2) | i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= f95Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            jC = j;
            i3 |= ((i2 & 4) == 0 && f95Var.f(jC)) ? 256 : 128;
        } else {
            jC = j;
        }
        boolean z = true;
        if (f95Var.V(i3 & 1, (i3 & 147) != 146)) {
            f95Var.a0();
            if ((i & 1) == 0 || f95Var.D()) {
                if (i4 != 0) {
                    modifier = dl7.b;
                }
                f3 = i5 != 0 ? e64.a : f;
                if ((i2 & 4) != 0) {
                    float f4 = e64.a;
                    i3 &= -897;
                    jC = qt2.c(tce.a, f95Var);
                }
            } else {
                f95Var.Y();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                f3 = f;
            }
            f95Var.r();
            Modifier modifierF = doa.f(doa.d(modifier, 1.0f), f3);
            boolean z2 = (i3 & 112) == 32;
            if ((((i3 & 896) ^ 384) <= 256 || !f95Var.f(jC)) && (i3 & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objS = f95Var.S();
            if (z3 || objS == h23.a) {
                objS = new by1(f3, jC);
                f95Var.o0(objS);
            }
            tge.a(modifierF, (Function1) objS, f95Var, 0);
            f2 = f3;
            j2 = jC;
            modifier2 = modifier;
        } else {
            f95Var.Y();
            f2 = f;
            modifier2 = modifier;
            j2 = jC;
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new q75() { // from class: f64
                @Override // defpackage.q75
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i2f.a(modifier2, f2, j2, (Composer) obj, j6f.c(i | 1), i2);
                    return kxb.a;
                }
            };
        }
    }

    public static final void b(isb isbVar, hsb hsbVar, Object obj, Object obj2, uw4 uw4Var, Composer composer, int i) {
        int i2;
        f95 f95Var = (f95) composer;
        f95Var.g0(867041821);
        if ((i & 6) == 0) {
            i2 = (f95Var.g(isbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= f95Var.g(hsbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? f95Var.g(obj) : f95Var.i(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? f95Var.g(obj2) : f95Var.i(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? f95Var.g(uw4Var) : f95Var.i(uw4Var) ? 16384 : 8192;
        }
        if (!f95Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            f95Var.Y();
        } else if (isbVar.g()) {
            hsbVar.i(obj, obj2, uw4Var);
        } else {
            hsbVar.j(obj2, uw4Var);
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ru0(isbVar, hsbVar, obj, obj2, uw4Var, i, 9);
        }
    }

    public static final esb d(isb isbVar, ztb ztbVar, String str, Composer composer, int i, int i2) {
        dsb dsbVar;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zG = ((f95) composer).g(isbVar);
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        aj5 aj5Var = h23.a;
        if (zG || objS == aj5Var) {
            objS = new esb(isbVar, ztbVar, str);
            f95Var.o0(objS);
        }
        esb esbVar = (esb) objS;
        boolean zG2 = f95Var.g(isbVar) | f95Var.i(esbVar);
        Object objS2 = f95Var.S();
        if (zG2 || objS2 == aj5Var) {
            objS2 = new v4b(22, isbVar, esbVar);
            f95Var.o0(objS2);
        }
        jee.c(esbVar, (Function1) objS2, f95Var);
        if (isbVar.g() && (dsbVar = (dsb) ((jra) esbVar.b).getValue()) != null) {
            isb isbVar2 = esbVar.c;
            dsbVar.a.i(dsbVar.c.invoke(isbVar2.f().a()), dsbVar.c.invoke(isbVar2.f().c()), (uw4) dsbVar.b.invoke(isbVar2.f()));
        }
        return esbVar;
    }

    public static final hsb e(isb isbVar, Object obj, Object obj2, uw4 uw4Var, ztb ztbVar, Composer composer, int i) {
        boolean zG = ((f95) composer).g(isbVar);
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        aj5 aj5Var = h23.a;
        if (zG || objS == aj5Var) {
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            try {
                iu iuVar = (iu) ztbVar.a.invoke(obj2);
                iuVar.d();
                hsb hsbVar = new hsb(isbVar, obj, iuVar, ztbVar);
                mce.h(rqaVarD, rqaVarF, function1E);
                f95Var.o0(hsbVar);
                objS = hsbVar;
            } catch (Throwable th) {
                mce.h(rqaVarD, rqaVarF, function1E);
                throw th;
            }
        }
        hsb hsbVar2 = (hsb) objS;
        b(isbVar, hsbVar2, obj, obj2, uw4Var, f95Var, 0);
        boolean zG2 = f95Var.g(isbVar) | f95Var.g(hsbVar2);
        Object objS2 = f95Var.S();
        if (zG2 || objS2 == aj5Var) {
            objS2 = new v4b(24, isbVar, hsbVar2);
            f95Var.o0(objS2);
        }
        jee.c(hsbVar2, (Function1) objS2, f95Var);
        return hsbVar2;
    }

    public static final isb f(gp0 gp0Var, String str, Composer composer, int i) {
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        int i3 = 0;
        boolean z2 = (i2 > 4 && ((f95) composer).g(gp0Var)) || (i & 6) == 4;
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        Object obj = h23.a;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (z2 || objS == obj) {
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            try {
                Object isbVar = new isb(gp0Var, null, str);
                mce.h(rqaVarD, rqaVarF, function1E);
                f95Var.o0(isbVar);
                objS = isbVar;
            } catch (Throwable th) {
                mce.h(rqaVarD, rqaVarF, function1E);
                throw th;
            }
        }
        isb isbVar2 = (isb) objS;
        if (gp0Var instanceof o8a) {
            f95Var.e0(-1357590553);
            Object objS2 = f95Var.S();
            if (objS2 == obj) {
                objS2 = jee.k(f95Var);
                f95Var.o0(objS2);
            }
            Object obj2 = (kotlinx.coroutines.CoroutineScope) objS2;
            boolean zI = f95Var.i(obj2) | ((i2 > 4 && f95Var.g(gp0Var)) || (i & 6) == 4);
            Object objS3 = f95Var.S();
            if (zI || objS3 == obj) {
                objS3 = new v4b(20, gp0Var, obj2);
                f95Var.o0(objS3);
            }
            jee.c(obj2, (Function1) objS3, f95Var);
            o8a o8aVar = (o8a) gp0Var;
            Object value = ((jra) o8aVar.c).getValue();
            Object value2 = ((jra) o8aVar.b).getValue();
            if ((i2 <= 4 || !f95Var.g(gp0Var)) && (i & 6) != 4) {
                z = false;
            }
            Object objS4 = f95Var.S();
            if (z || objS4 == obj) {
                objS4 = new v09(gp0Var, lc3Var, 22);
                f95Var.o0(objS4);
            }
            jee.f(value, value2, (kotlin.jvm.functions.Function2<Object, Object, Object>) objS4, f95Var);
            f95Var.q(false);
        } else {
            f95Var.e0(-1356604288);
            isbVar2.a(gp0Var.D(), f95Var, 0);
            f95Var.q(false);
        }
        boolean zG = f95Var.g(isbVar2);
        Object objS5 = f95Var.S();
        if (zG || objS5 == obj) {
            objS5 = new osb(isbVar2, i3);
            f95Var.o0(objS5);
        }
        jee.c(isbVar2, (Function1) objS5, f95Var);
        return isbVar2;
    }

    public static final isb g(Object obj, String str, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        aj5 aj5Var = h23.a;
        if (objS == aj5Var) {
            objS = new isb(new pr7(obj), null, str);
            f95Var.o0(objS);
        }
        isb isbVar = (isb) objS;
        isbVar.a(obj, f95Var, (i & 8) | 48 | (i & 14));
        Object objS2 = f95Var.S();
        if (objS2 == aj5Var) {
            objS2 = new osb(isbVar, 1);
            f95Var.o0(objS2);
        }
        jee.c(isbVar, (Function1) objS2, f95Var);
        return isbVar;
    }

    public static int h(int i, int i2) {
        if (i2 < 0) {
            in3.n("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            int iHighestOneBit = Integer.highestOneBit(i2 - 1);
            i3 = iHighestOneBit + iHighestOneBit;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    public abstract void c(vb9 vb9Var, Object obj);
}
