package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qa9 {
    public final HashMap a;

    public qa9(Set set) {
        this.a = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            pa9 pa9Var = (pa9) it.next();
            HashMap map = this.a;
            pa9Var.getClass();
            map.put(qi3.class, pa9Var.a);
        }
    }

    public qa9(int i) {
        switch (i) {
            case 2:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }
}
