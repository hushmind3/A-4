package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mi7 {
    public static final HashMap c = new HashMap();
    public final String a;
    public final dq2 b;

    public mi7(dq2 dq2Var, String str) {
        this.a = str;
        this.b = dq2Var;
    }

    public final String toString() {
        return qz3.l(new StringBuilder("Metadata.Key("), this.a, ')');
    }
}
