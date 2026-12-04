package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.math.BigInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e6f {
    public static final void a(ez4 ez4Var, long j, Composer composer, int i) {
        Object obj;
        f95 f95Var = (f95) composer;
        f95Var.g0(-1353562852);
        int i2 = 16;
        int i3 = (f95Var.g(ez4Var) ? 4 : 2) | i | (f95Var.f(j) ? 32 : 16);
        if (f95Var.V(i3 & 1, (i3 & 19) != 18)) {
            Object objS = f95Var.S();
            aj5 aj5Var = h23.a;
            if (objS == aj5Var) {
                obj = objS;
                go goVarA = ko.a();
                goVarA.m(1);
                f95Var.o0(goVarA);
                obj = goVarA;
            }
            obj = objS;
            go goVar = (go) obj;
            Object objS2 = f95Var.S();
            if (objS2 == aj5Var) {
                objS2 = lra.b(new g06(ez4Var, 15));
                f95Var.o0(objS2);
            }
            r0b r0bVarB = wr.b(((Number) ((r0b) objS2).getValue()).floatValue(), zre.c(bn7.c, f95Var), null, f95Var, 0, 28);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objS3 = f95Var.S();
            if (z || objS3 == aj5Var) {
                objS3 = new im7(ez4Var, i2);
                f95Var.o0(objS3);
            }
            Modifier modifierL = doa.l(hba.a(dl7.b, (Function1) objS3), 16.0f);
            boolean zG = f95Var.g(r0bVarB) | (i4 == 4) | ((i3 & 112) == 32) | f95Var.i(goVar);
            Object objS4 = f95Var.S();
            if (zG || objS4 == aj5Var) {
                lw0 lw0Var = new lw0(ez4Var, r0bVarB, j, goVar, 2);
                f95Var.o0(lw0Var);
                objS4 = lw0Var;
            }
            tge.a(modifierL, (Function1) objS4, f95Var, 0);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new vo2(ez4Var, j, i);
        }
    }

    public static final void b(boolean z, kotlin.jvm.functions.Function0<Object> b75Var, Modifier modifier, m09 m09Var, zh zhVar, Function3 function3, p03 p03Var, Composer composer, int i) {
        Function3 function4;
        p03 p03Var2;
        zh zhVar2;
        zh zhVar3;
        f95 f95Var = (f95) composer;
        f95Var.g0(-532332839);
        int i2 = i | (f95Var.h(z) ? 4 : 2) | (f95Var.i(b75Var) ? 32 : 16) | (f95Var.g(m09Var) ? 2048 : 1024) | 24576;
        if (f95Var.V(i2 & 1, (599187 & i2) != 599186)) {
            f95Var.a0();
            if ((i & 1) == 0 || f95Var.D()) {
                zhVar3 = aj5.b;
            } else {
                f95Var.Y();
                zhVar3 = zhVar;
            }
            f95Var.r();
            Modifier modifierE = modifier.e(new f09(z, b75Var, m09Var, e09.c));
            bd7 bd7VarC = sx0.c(zhVar3, false);
            int iF = gxe.f(f95Var);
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
            gre.f(a23.f, f95Var, bd7VarC);
            gre.f(a23.e, f95Var, qh8VarM);
            jr jrVar = a23.g;
            if (f95Var.S || !x16.d(f95Var.S(), Integer.valueOf(iF))) {
                je3.v(iF, f95Var, iF, jrVar);
            }
            gre.f(a23.d, f95Var, modifierF);
            dy0 dy0Var = dy0.a;
            p03Var2 = p03Var;
            p03Var2.invoke(dy0Var, f95Var, 54);
            function4 = function3;
            function4.invoke(dy0Var, f95Var, 54);
            f95Var.q(true);
            zhVar2 = zhVar3;
        } else {
            function4 = function3;
            p03Var2 = p03Var;
            f95Var.Y();
            zhVar2 = zhVar;
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new oj2(z, b75Var, modifier, m09Var, zhVar2, function4, p03Var2, i);
        }
    }

    public static final void f(i94 i94Var, go goVar, q69 q69Var, long j, float f, j40 j40Var) {
        goVar.l();
        goVar.j(0.0f, 0.0f);
        float fK0 = i94Var.k0(10.0f);
        float f2 = j40Var.b;
        goVar.i((fK0 * f2) / 2.0f, i94Var.k0(5.0f) * f2);
        goVar.i(i94Var.k0(10.0f) * f2, 0.0f);
        float fMin = Math.min(q69Var.c - q69Var.a, q69Var.d - q69Var.b) / 2.0f;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (q69Var.d() >> 32)) + fMin) - ((i94Var.k0(10.0f) * f2) / 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (q69Var.d() & 4294967295L)) - i94Var.k0(2.5f);
        goVar.n((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
        float fK1 = j40Var.a - i94Var.k0(2.5f);
        long jB0 = i94Var.B0();
        t10 t10VarP0 = i94Var.p0();
        long jL = t10VarP0.L();
        t10VarP0.B().i();
        try {
            ((zl3) t10VarP0.a).E(fK1, jB0);
            i94.N0(i94Var, goVar, j, f, new l4b(i94Var.k0(2.5f), 0.0f, 0, 0, null, 30), 48);
        } finally {
            ig0.u(t10VarP0, jL);
        }
    }

    public static int i(jd4 jd4Var) {
        BigInteger bigInteger = jd4Var.d;
        return bigInteger == null ? jd4Var.l() + 1 : bigInteger.bitLength();
    }

    public static String l(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(m(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String m(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strL = je3.l(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strL), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb = new StringBuilder(strL.length() + 8 + name2.length() + 1);
            xf6.o(sb, "<", strL, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    public abstract boolean c(s2 s2Var, j2 j2Var, j2 j2Var2);

    public abstract boolean d(s2 s2Var, Object obj, Object obj2);

    public abstract boolean e(s2 s2Var, r2 r2Var, r2 r2Var2);

    public abstract j2 g(s2 s2Var);

    public abstract r2 h(s2 s2Var);

    public abstract void j(r2 r2Var, r2 r2Var2);

    public abstract void k(r2 r2Var, Thread thread);
}
