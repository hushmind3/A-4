package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class zz1 {
    public final o96 a;
    public final o96 b;

    public zz1(o96 o96Var, o96 o96Var2) {
        this.a = o96Var;
        this.b = o96Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz1)) {
            return false;
        }
        zz1 zz1Var = (zz1) obj;
        return this.a.equals(zz1Var.a) && this.b.equals(zz1Var.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Sections(files=" + this.a + ", media=" + this.b + ")";
    }
}
