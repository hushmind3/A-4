package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m7e {
    public static final androidx.compose.runtime.internal.ComposableLambda a = new androidx.compose.runtime.internal.ComposableLambdaImpl(-1754425679, false, new s03(3));
    public static final androidx.compose.runtime.internal.ComposableLambda b = new androidx.compose.runtime.internal.ComposableLambdaImpl(606335218, false, new s03(4));
    public static final androidx.compose.runtime.internal.ComposableLambda c = new androidx.compose.runtime.internal.ComposableLambdaImpl(-1327871181, false, new s03(5));
    public static final androidx.compose.runtime.internal.ComposableLambda d = new androidx.compose.runtime.internal.ComposableLambdaImpl(1032889716, false, new s03(6));
    public static final androidx.compose.runtime.internal.ComposableLambda e = new androidx.compose.runtime.internal.ComposableLambdaImpl(-901316683, false, new s03(7));
    public static final androidx.compose.runtime.internal.ComposableLambda f = new androidx.compose.runtime.internal.ComposableLambdaImpl(1459444214, false, new s03(8));
    public static final androidx.compose.runtime.internal.ComposableLambda g = new androidx.compose.runtime.internal.ComposableLambdaImpl(-474762185, false, new s03(9));
    public static final androidx.compose.runtime.internal.ComposableLambda h = new androidx.compose.runtime.internal.ComposableLambdaImpl(1885998712, false, new s03(10));

    public static final void a(mu muVar, String str, String str2) {
        if (str2.length() <= 0) {
            ju5.a("alternateText can't be an empty string.");
        }
        muVar.i("androidx.compose.foundation.text.inlineContent", str);
        muVar.e(str2);
        muVar.f();
    }

    public static final q69 b(fl7 fl7Var, boolean z, boolean z2) {
        if (!fl7Var.a.B1) {
            return q69.e;
        }
        if (z) {
            return m1f.g(fl7Var, 8).x1();
        }
        kz7 kz7VarG = m1f.g(fl7Var, 8);
        return bge.f(kz7VarG).M(kz7VarG, z2);
    }

    public static final void d(iba ibaVar) {
        m1f.i(ibaVar).G();
    }

    public abstract jz4 c();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(mc3 mc3Var) {
        np0 np0Var;
        z79 z79Var;
        if (mc3Var instanceof np0) {
            np0Var = (np0) mc3Var;
            int i = np0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                np0Var.d = i - Integer.MIN_VALUE;
            } else {
                np0Var = new np0(this, mc3Var);
            }
        } else {
            np0Var = new np0(this, mc3Var);
        }
        Object obj = np0Var.b;
        int i2 = np0Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            jz4 jz4VarC = c();
            ArrayList arrayList = new ArrayList();
            z79 z79Var2 = new z79();
            z79Var2.a = arrayList;
            mp0 mp0Var = new mp0(z79Var2, 0);
            np0Var.a = z79Var2;
            np0Var.d = 1;
            Object objCollect = jz4VarC.collect(mp0Var, np0Var);
            af3 af3Var = af3.a;
            if (objCollect == af3Var) {
                return af3Var;
            }
            z79Var = z79Var2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z79Var = np0Var.a;
            ac5.d(obj);
        }
        return z79Var.a;
    }
}
