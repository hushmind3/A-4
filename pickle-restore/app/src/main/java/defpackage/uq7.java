package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class uq7 extends j78 {
    public static uq7 d() {
        return new uq7(new TreeMap(j78.b));
    }

    public static uq7 k(h43 h43Var) {
        TreeMap treeMap = new TreeMap(j78.b);
        for (gh0 gh0Var : h43Var.c()) {
            Set<g43> setF = h43Var.f(gh0Var);
            ArrayMap arrayMap = new ArrayMap();
            for (g43 g43Var : setF) {
                arrayMap.put(g43Var, h43Var.h(gh0Var, g43Var));
            }
            treeMap.put(gh0Var, arrayMap);
        }
        return new uq7(treeMap);
    }

    public final void l(gh0 gh0Var, g43 g43Var, Object obj) {
        g43 g43Var2;
        TreeMap treeMap = this.a;
        Map map = (Map) treeMap.get(gh0Var);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(gh0Var, arrayMap);
            arrayMap.put(g43Var, obj);
            return;
        }
        g43 g43Var3 = (g43) Collections.min(map.keySet());
        if (Objects.equals(map.get(g43Var3), obj) || g43Var3 != (g43Var2 = g43.c) || g43Var != g43Var2) {
            map.put(g43Var, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(gh0Var.a);
        sb.append(", existing value (");
        sb.append(g43Var3);
        Object obj2 = map.get(g43Var3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(g43Var);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void m(gh0 gh0Var, Object obj) {
        l(gh0Var, g43.d, obj);
    }

    public final void n(gh0 gh0Var) {
        this.a.remove(gh0Var);
    }
}
