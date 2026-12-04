package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class e8b {
    public static final j3b e = j3b.DEFAULT;
    public static final b8b[] f = {b8b.S720P_16_9, b8b.S1080P_4_3, b8b.S1080P_16_9, b8b.S1440P_16_9, b8b.UHD, b8b.X_VGA};
    public static final Map g;
    public static final LinkedHashMap h;
    public final d8b a;
    public final b8b b;
    public final j3b c;
    public final int d;

    static {
        Map mapJ = bb7.j(new vb8(d8b.b, 35), new vb8(d8b.c, 256), new vb8(d8b.d, 4101), new vb8(d8b.e, 32), new vb8(d8b.a, 34));
        g = mapJ;
        Set<Map.Entry> setEntrySet = mapJ.entrySet();
        int iD = cb7.d(at2.e(setEntrySet, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (d8b) entry.getKey());
        }
        h = linkedHashMap;
    }

    public e8b(d8b d8bVar, b8b b8bVar, j3b j3bVar) {
        b8bVar.getClass();
        j3bVar.getClass();
        this.a = d8bVar;
        this.b = b8bVar;
        this.c = j3bVar;
        Integer num = (Integer) g.get(d8bVar);
        this.d = num != null ? num.intValue() : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8b)) {
            return false;
        }
        e8b e8bVar = (e8b) obj;
        return this.a == e8bVar.a && this.b == e8bVar.b && this.c == e8bVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.a + ", configSize=" + this.b + ", streamUseCase=" + this.c + ')';
    }
}
