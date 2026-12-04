package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tf3 {
    public final LinkedHashMap a = new LinkedHashMap();

    public abstract Object a(sf3 sf3Var);

    public final boolean equals(Object obj) {
        if (obj instanceof tf3) {
            return this.a.equals(((tf3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.a + ')';
    }
}
