package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class kw3 {
    public final ey3 a;
    public final String b;
    public final int c;

    public kw3(ey3 ey3Var, String str, int i) {
        ey3Var.getClass();
        str.getClass();
        this.a = ey3Var;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw3)) {
            return false;
        }
        kw3 kw3Var = (kw3) obj;
        return this.a == kw3Var.a && x16.d(this.b, kw3Var.b) && this.c == kw3Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + x7b.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mark(tier=");
        sb.append(this.a);
        sb.append(", generation=");
        sb.append(this.b);
        sb.append(", unproven=");
        return ig0.h(this.c, ")", sb);
    }
}
