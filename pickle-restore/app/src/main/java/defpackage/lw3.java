package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lw3 {
    public final kw3 a;
    public final Map b;

    public lw3(kw3 kw3Var, Map map) {
        map.getClass();
        this.a = kw3Var;
        this.b = map;
    }

    public static lw3 a(lw3 lw3Var, kw3 kw3Var, Map map, int i) {
        if ((i & 1) != 0) {
            kw3Var = lw3Var.a;
        }
        if ((i & 2) != 0) {
            map = lw3Var.b;
        }
        lw3Var.getClass();
        map.getClass();
        return new lw3(kw3Var, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lw3)) {
            return false;
        }
        lw3 lw3Var = (lw3) obj;
        return x16.d(this.a, lw3Var.a) && x16.d(this.b, lw3Var.b);
    }

    public final int hashCode() {
        kw3 kw3Var = this.a;
        return this.b.hashCode() + ((kw3Var == null ? 0 : kw3Var.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchHealth(launch=" + this.a + ", discarded=" + this.b + ")";
    }

    public /* synthetic */ lw3() {
        this(null, wj4.a);
    }
}
