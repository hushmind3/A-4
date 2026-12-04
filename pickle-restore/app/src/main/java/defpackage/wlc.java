package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wlc {
    public static final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final kd5 a;

    public wlc(kd5 kd5Var) {
        this.a = kd5Var;
    }

    public final snc a(snc sncVar) {
        boolean z = true;
        if (!sncVar.i && !((Boolean) BasePendingResult.j.get()).booleanValue()) {
            z = false;
        }
        sncVar.i = z;
        kd5 kd5Var = this.a;
        pd5 pd5Var = kd5Var.k;
        pd5Var.getClass();
        dmc dmcVar = new dmc(new jmc(sncVar), pd5Var.Y.get(), kd5Var);
        cl7 cl7Var = pd5Var.B1;
        cl7Var.sendMessage(cl7Var.obtainMessage(4, dmcVar));
        return sncVar;
    }
}
