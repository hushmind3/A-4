package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nv {
    public final int a;
    public final tu5 b;
    public final uu c;
    public final String d;

    public nv(tu5 tu5Var, uu uuVar, String str) {
        this.b = tu5Var;
        this.c = uuVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{tu5Var, uuVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nv)) {
            return false;
        }
        nv nvVar = (nv) obj;
        return f0f.b(this.b, nvVar.b) && f0f.b(this.c, nvVar.c) && f0f.b(this.d, nvVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
