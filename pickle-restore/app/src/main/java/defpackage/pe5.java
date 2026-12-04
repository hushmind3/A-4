package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class pe5 {
    public final rd1 a;
    public final ld1 b;
    public final oe5 c;
    public final List d;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> e;

    public pe5(jmb jmbVar, rd1 rd1Var, ld1 ld1Var, hr6 hr6Var, List list, ab1 ab1Var) {
        jmbVar.getClass();
        hr6Var.getClass();
        list.getClass();
        ab1Var.getClass();
        this.a = rd1Var;
        this.b = ld1Var;
        this.d = ld1Var.k;
        Map map = ld1Var.i;
        Map map2 = ld1Var.l;
        mi7 mi7Var = we1.c;
        Object obj = map.get(mi7Var);
        Boolean bool = Boolean.TRUE;
        if (x16.d(obj, bool) || x16.d(map2.get(mi7Var), bool)) {
            Log.i("CXCP", mi7Var + " is set to true, ignoring GraphState3A parameters.");
        }
        nd1 nd1Var = ld1Var.n;
        ab1Var.b.getClass();
        zc0 zc0Var = nd1Var.b;
        Set set = (Set) ab1.c.get(Build.MANUFACTURER);
        int iMax = Math.max((set == null || !set.contains(Build.DEVICE) || Build.VERSION.SDK_INT >= 34) ? 0 : Math.max(0, 10), zc0Var.b);
        gi1 gi1Var = iMax != 0 ? new gi1(iMax) : null;
        oe5 oe5Var = new oe5(rd1Var, map, map2, zs2.X(list, at2.l(gi1Var)), g40.A(new Object[]{hr6Var, gi1Var}), jmbVar.a, jmbVar.f);
        this.c = oe5Var;
        if (gi1Var != null) {
            if (gi1Var.c != null) {
                in3.j("GraphLoop has already been set!");
                throw null;
            }
            gi1Var.c = oe5Var;
            oe5Var.u(false);
            Log.w("CXCP", "Capture processing has been disabled for " + oe5Var + " until " + gi1Var.a + " frames have been completed.");
        }
        this.e = m1f.a(ve5.b);
    }

    public final void a(te5 te5Var) {
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar;
        Object value;
        ye5 ye5Var;
        Log.d("CXCP", this + " onGraphError(" + te5Var + ')');
        do {
            v0bVar = this.e;
            value = v0bVar.getValue();
            ye5Var = (ye5) value;
        } while (!v0bVar.a(value, ((ye5Var instanceof we5) || (ye5Var instanceof ve5)) ? ve5.b : te5Var));
        for (ze5 ze5Var : this.d) {
            ze5Var.getClass();
            ze5Var.a.b(ze5Var.a(), te5Var);
        }
    }

    public final void b(uqb uqbVar) {
        Log.d("CXCP", this + " onGraphStarted");
        ue5 ue5Var = ue5.b;
        this.e.setValue(ue5Var);
        this.c.z(uqbVar);
        for (ze5 ze5Var : this.d) {
            ze5Var.a.b(ze5Var.a(), ue5Var);
        }
    }

    public final void c() {
        Log.d("CXCP", this + " onGraphStopped");
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.e;
        ve5 ve5Var = ve5.b;
        v0bVar.setValue(ve5Var);
        this.c.z(null);
        for (ze5 ze5Var : this.d) {
            ze5Var.a.b(ze5Var.a(), ve5Var);
        }
    }

    public final void d(sb9 sb9Var) {
        oe5 oe5Var = this.c;
        synchronized (oe5Var.X) {
            try {
                sb9 sb9Var2 = oe5Var.y1;
                oe5Var.y1 = sb9Var;
                if (sb9Var2 != null || sb9Var != null) {
                    v7 v7Var = oe5Var.g;
                    if (sb9Var != null) {
                        v7Var.T(new fe5(sb9Var));
                    } else {
                        v7Var.T(be5.d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sb9Var == null) {
            int size = oe5Var.d.size();
            for (int i = 0; i < size; i++) {
                ((ke5) oe5Var.d.get(i)).d();
            }
        }
    }

    public final boolean e(Map map) {
        map.getClass();
        oe5 oe5Var = this.c;
        if (oe5Var.f() != null) {
            return oe5Var.g.T(new he5(map));
        }
        in3.j("Cannot submit parameters without an active repeating request!");
        return false;
    }

    public final void f(LinkedHashMap linkedHashMap) {
        oe5 oe5Var = this.c;
        synchronized (oe5Var.X) {
            oe5Var.g.T(new ee5(oe5Var.z1, linkedHashMap));
        }
    }

    public final String toString() {
        return "GraphProcessor(cameraGraph: " + this.a + ')';
    }
}
