package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ng1 {
    public final List a;

    public ng1(List list) {
        this.a = list;
        z88 z88Var = (z88) zs2.H(list);
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((z88) it.next()).b != z88Var.b) {
                in3.j("All outputs must have the same format!");
                throw null;
            }
        }
    }

    public final String toString() {
        return mg1.k(new StringBuilder("CameraStream.Config(outputs="), this.a, ", imageSourceConfig=null)");
    }
}
