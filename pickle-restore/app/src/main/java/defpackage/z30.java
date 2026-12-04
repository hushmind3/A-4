package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class z30 extends kma implements Map {
    public u30 d;
    public w30 e;
    public y30 f;

    @Override // java.util.Map
    public final Set entrySet() {
        u30 u30Var = this.d;
        if (u30Var != null) {
            return u30Var;
        }
        u30 u30Var2 = new u30(0, this);
        this.d = u30Var2;
        return u30Var2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        w30 w30Var = this.e;
        if (w30Var != null) {
            return w30Var;
        }
        w30 w30Var2 = new w30(this);
        this.e = w30Var2;
        return w30Var2;
    }

    public final boolean l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean m(Collection collection) {
        int i = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        y30 y30Var = this.f;
        if (y30Var != null) {
            return y30Var;
        }
        y30 y30Var2 = new y30(this);
        this.f = y30Var2;
        return y30Var2;
    }
}
