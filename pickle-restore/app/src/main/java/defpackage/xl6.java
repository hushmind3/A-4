package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class xl6 implements zdc {
    public kotlin.jvm.functions.Function0<Object> a;
    public androidx.compose.runtime.MutableState<Object> b;
    public final androidx.compose.runtime.MutableState<Object> c = j.f(Boolean.FALSE);

    public final long a() {
        vz3 vz3Var;
        androidx.compose.runtime.MutableState<Object> lr7VarF = this.b;
        if (lr7VarF == null) {
            kotlin.jvm.functions.Function0<Object> b75Var = this.a;
            if (b75Var == null || (vz3Var = (vz3) b75Var.invoke()) == null) {
                vz3Var = vz3.c;
            }
            lr7VarF = j.f(vz3Var);
            this.b = lr7VarF;
            this.a = null;
        }
        return ((vz3) ((jra) lr7VarF).getValue()).a;
    }

    public final boolean b() {
        return ((Boolean) ((jra) this.c).getValue()).booleanValue();
    }
}
