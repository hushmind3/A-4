package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i6f {
    public static final void a(i80 i80Var, Composer composer, int i) {
        int i2;
        gi0 gi0Var = i80Var.d.c;
        f95 f95Var = (f95) composer;
        f95Var.g0(-181589429);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? f95Var.g(i80Var) : f95Var.i(i80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (f95Var.V(i2 & 1, (i2 & 3) != 2)) {
            hy2 hy2Var = (hy2) i80Var.a.b.get("spacing");
            Double dH = hy2Var != null ? hy2Var.h() : null;
            float fDoubleValue = (float) (dH != null ? dH.doubleValue() : 0.0d);
            Modifier modifier = i80Var.f;
            en7 en7Var = t4b.a;
            b5b.a(i80Var.b, gi0Var, i5e.g(1448908807, new kz4(fDoubleValue, modifier.e(t4b.d(i80Var.b, i80Var.c, gi0Var, null, null, null, null, null, f95Var, 805306368, 504)), i80Var), f95Var), f95Var, 384);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new fg(i80Var, i, 29);
        }
    }

    public static final void b(float f, int i, p03 p03Var, Composer composer, Modifier modifier) {
        f95 f95Var = (f95) composer;
        f95Var.g0(-211547335);
        int i2 = (f95Var.d(f) ? 4 : 2) | i | (f95Var.g(modifier) ? 32 : 16);
        int i3 = 1;
        if (f95Var.V(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 14) == 4;
            Object objS = f95Var.S();
            if (z || objS == h23.a) {
                objS = new ip2(i3, f);
                f95Var.o0(objS);
            }
            bd7 bd7Var = (bd7) objS;
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF = sxe.f(f95Var, modifier);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(a23.f, f95Var, bd7Var);
            gre.f(a23.e, f95Var, qh8VarM);
            gre.f(a23.g, f95Var, Integer.valueOf(iHashCode));
            gre.e(f95Var, a23.h);
            gre.f(a23.d, f95Var, modifierF);
            je3.u(6, p03Var, f95Var, true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new kz4(f, modifier, p03Var, i);
        }
    }

    public static void c(rpa rpaVar, List list, q33 q33Var) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iC = rpaVar.c((b95) list.get(i));
            int iM = rpaVar.M(rpaVar.b, rpaVar.q(iC));
            Object obj = iM < rpaVar.f(rpaVar.b, rpaVar.q(iC + 1)) ? rpaVar.c[rpaVar.g(iM)] : h23.a;
            c69 c69Var = obj instanceof c69 ? (c69) obj : null;
            if (c69Var != null) {
                c69Var.a = q33Var;
            }
        }
    }

    public abstract boolean d(g4 g4Var, c4 c4Var, c4 c4Var2);

    public abstract boolean e(g4 g4Var, Object obj, Object obj2);

    public abstract boolean f(g4 g4Var, f4 f4Var, f4 f4Var2);

    public abstract void g(f4 f4Var, f4 f4Var2);

    public abstract void h(f4 f4Var, Thread thread);
}
