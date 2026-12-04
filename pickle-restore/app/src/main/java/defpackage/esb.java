package defpackage;

import androidx.compose.runtime.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class esb {
    public final ztb a;
    public final androidx.compose.runtime.MutableState<Object> b = j.f(null);
    public final /* synthetic */ isb c;

    public esb(isb isbVar, ztb ztbVar, String str) {
        this.c = isbVar;
        this.a = ztbVar;
    }

    public final dsb a(Function1 function1, Function1 function2) {
        androidx.compose.runtime.MutableState<Object> lr7Var = this.b;
        dsb dsbVar = (dsb) ((jra) lr7Var).getValue();
        isb isbVar = this.c;
        if (dsbVar == null) {
            Object objInvoke = function2.invoke(isbVar.a.u());
            Object objInvoke2 = function2.invoke(isbVar.a.u());
            ztb ztbVar = this.a;
            iu iuVar = (iu) ztbVar.a.invoke(objInvoke2);
            iuVar.d();
            hsb hsbVar = new hsb(isbVar, objInvoke, iuVar, ztbVar);
            dsbVar = new dsb(this, hsbVar, function1, function2);
            ((jra) lr7Var).setValue(dsbVar);
            isbVar.i.add(hsbVar);
        }
        dsbVar.c = function2;
        dsbVar.b = function1;
        dsbVar.c(isbVar.f());
        return dsbVar;
    }
}
