package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class a65 implements AutoCloseable, qb9 {
    public final u2b a;
    public final v55 b;
    public final p88 c = new p88(s88.b);
    public final LinkedHashMap d;
    public final Set e;

    public a65(u2b u2bVar, v55 v55Var) {
        this.a = u2bVar;
        this.b = v55Var;
        y87 y87Var = u2bVar.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(y87Var.Y));
        Iterator it = y87Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            int i = ((v2b) entry.getKey()).a;
            if (u2bVar.a(i) == null) {
                in3.j("Required value was null.");
                throw null;
            }
            u2bVar.c(i).getClass();
            throw null;
        }
        this.d = linkedHashMap;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(at2.e(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            og1 og1VarA = this.a.a(((v2b) it2.next()).a);
            if (og1VarA == null) {
                in3.j("Required value was null.");
                throw null;
            }
            arrayList.add(og1VarA);
        }
        this.e = zs2.t0(arrayList);
    }

    @Override // defpackage.qb9
    public final void B(kc9 kc9Var, long j, ec9 ec9Var) {
        this.c.c(new w88(10), j);
        if (ec9Var.z()) {
            return;
        }
        for (v2b v2bVar : kc9Var.D().keySet()) {
            int i = v2bVar.a;
            Map map = (Map) this.d.get(v2bVar);
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((p88) it.next()).a(j);
                }
            }
        }
    }

    @Override // defpackage.qb9
    public final void C(kc9 kc9Var, long j, vm vmVar) {
        this.c.c(vmVar, j);
    }

    @Override // defpackage.qb9
    public final void D(sb9 sb9Var) {
        sb9Var.getClass();
        this.b.a(sb9Var);
    }

    @Override // defpackage.qb9
    public final void c(kc9 kc9Var, long j, int i, int i2) {
        Map map = (Map) this.d.get(new v2b(i));
        if (map == null) {
            return;
        }
        if (this.a.c(i) == null) {
            in3.j("Required value was null.");
        } else {
            if (!map.containsKey(new q88(i2))) {
                in3.j("Check failed.");
                return;
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((p88) it.next()).a(j);
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
        this.c.close();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).values().iterator();
            while (it2.hasNext()) {
                ((p88) it2.next()).close();
            }
        }
    }

    @Override // defpackage.qb9
    public final void p(kc9 kc9Var, long j, long j2) throws Throwable {
        kc9Var.getClass();
        i65 i65Var = new i65(kc9Var, j, j2, this.e);
        this.c.f(j, j2, j, i65Var.d);
        fq6 fq6Var = i65Var.e;
        int iA = fq6Var.a();
        for (int i = 0; i < iA; i++) {
            g65 g65Var = (g65) fq6Var.get(i);
            Object obj = this.d.get(new v2b(g65Var.c));
            if (obj == null) {
                in3.j("Required value was null.");
                return;
            }
            Object obj2 = ((Map) obj).get(new q88(g65Var.d));
            if (obj2 == null) {
                in3.j("Required value was null.");
                return;
            }
            p88 p88Var = (p88) obj2;
            p88Var.f(j, j2, j2, g65Var);
            if (!kc9Var.D().keySet().contains(new v2b(g65Var.c))) {
                p88Var.a(i65Var.a);
            }
        }
        b65 b65Var = new b65(i65Var);
        if (!kc9Var.N()) {
            this.b.a(kc9Var.a());
        }
        b65Var.a();
    }
}
