package defpackage;

import android.os.Trace;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jk6 {
    public final Function1 a;
    public v20 c;
    public int f;
    public final aq5 b = new aq5(22);
    public int d = -1;
    public int e = -1;

    public jk6(Function1 function1) {
        this.a = function1;
    }

    public final ik6 a(int i, long j, boolean z, Function1 function1) {
        v20 v20Var = this.c;
        if (v20Var == null) {
            return rb4.a;
        }
        kr8 kr8Var = (kr8) v20Var.e;
        boolean z2 = kr8Var instanceof zo;
        jr8 jr8Var = new jr8(v20Var, i, this.b, function1);
        jr8Var.d = new fa3(j);
        if (!z2) {
            kr8Var.a(jr8Var);
        } else if (z) {
            zo zoVar = (zo) kr8Var;
            zoVar.b.add(new zt8(1, jr8Var));
            if (!zoVar.c) {
                zoVar.c = true;
                zoVar.a.post(zoVar);
            }
        } else {
            zo zoVar2 = (zo) kr8Var;
            zoVar2.b.add(new zt8(0, jr8Var));
            if (!zoVar2.c) {
                zoVar2.c = true;
                zoVar2.a.post(zoVar2);
            }
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i);
        return jr8Var;
    }
}
