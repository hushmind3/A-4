package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ge0 {
    public final kotlinx.coroutines.CoroutineScope a;
    public final wnc b;
    public final Object c;
    public final LinkedHashMap d;
    public final CopyOnWriteArrayList e;

    public ge0(jmb jmbVar, af1 af1Var, s66 s66Var) {
        jmbVar.getClass();
        af1Var.getClass();
        s66Var.getClass();
        this.a = zye.a(nye.C(new k7b(s66Var), nye.C(jmbVar.f, new ue3("CXCP-AudioRestrictionControllerImpl"))));
        this.b = new wnc(16);
        this.c = new Object();
        this.d = new LinkedHashMap();
        this.e = new CopyOnWriteArrayList();
        af1Var.a(ye1.b, new b2(this, 8));
    }

    public final he0 a() {
        LinkedHashMap linkedHashMap = this.d;
        if (linkedHashMap.containsValue(new he0(3))) {
            return new he0(3);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new he0(1))) {
            return new he0(1);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new he0(0))) {
            return new he0(0);
        }
        synchronized (this.c) {
        }
        return null;
    }
}
