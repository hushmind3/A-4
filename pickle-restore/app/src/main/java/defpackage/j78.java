package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class j78 implements h43 {
    public static final yo b;
    public static final j78 c;
    public final TreeMap a;

    static {
        yo yoVar = new yo(17);
        b = yoVar;
        c = new j78(new TreeMap(yoVar));
    }

    public j78(TreeMap treeMap) {
        this.a = treeMap;
    }

    public static j78 b(h43 h43Var) {
        if (j78.class.equals(h43Var.getClass())) {
            return (j78) h43Var;
        }
        TreeMap treeMap = new TreeMap(b);
        for (gh0 gh0Var : h43Var.c()) {
            Set<g43> setF = h43Var.f(gh0Var);
            ArrayMap arrayMap = new ArrayMap();
            for (g43 g43Var : setF) {
                arrayMap.put(g43Var, h43Var.h(gh0Var, g43Var));
            }
            treeMap.put(gh0Var, arrayMap);
        }
        return new j78(treeMap);
    }

    @Override // defpackage.h43
    public final Object a(gh0 gh0Var, Object obj) {
        Map map = (Map) this.a.get(gh0Var);
        return map == null ? obj : map.get((g43) Collections.min(map.keySet()));
    }

    @Override // defpackage.h43
    public final Set c() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // defpackage.h43
    public final Object e(gh0 gh0Var) {
        Map map = (Map) this.a.get(gh0Var);
        if (map != null) {
            return map.get((g43) Collections.min(map.keySet()));
        }
        cp4.m(gh0Var, "Option does not exist: ");
        return null;
    }

    @Override // defpackage.h43
    public final Set f(gh0 gh0Var) {
        Map map = (Map) this.a.get(gh0Var);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.h43
    public final void g(l00 l00Var) {
        for (Map.Entry entry : this.a.tailMap(new gh0("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((gh0) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            gh0 gh0Var = (gh0) entry.getKey();
            xa1 xa1Var = (xa1) l00Var.b;
            h43 h43Var = (h43) l00Var.c;
            gh0Var.getClass();
            xa1Var.b.l(gh0Var, h43Var.j(gh0Var), h43Var.e(gh0Var));
        }
    }

    @Override // defpackage.h43
    public final Object h(gh0 gh0Var, g43 g43Var) {
        Map map = (Map) this.a.get(gh0Var);
        if (map == null) {
            cp4.m(gh0Var, "Option does not exist: ");
            return null;
        }
        if (map.containsKey(g43Var)) {
            return map.get(g43Var);
        }
        o1c.j("Option does not exist: ", gh0Var, " with priority=", g43Var);
        return null;
    }

    @Override // defpackage.h43
    public final boolean i(gh0 gh0Var) {
        return this.a.containsKey(gh0Var);
    }

    @Override // defpackage.h43
    public final g43 j(gh0 gh0Var) {
        Map map = (Map) this.a.get(gh0Var);
        if (map != null) {
            return (g43) Collections.min(map.keySet());
        }
        cp4.m(gh0Var, "Option does not exist: ");
        return null;
    }
}
