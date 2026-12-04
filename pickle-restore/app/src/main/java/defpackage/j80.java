package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class j80 {
    public final double a;
    public final double b;
    public final boolean c;
    public final boolean d;

    public j80(double d, double d2, boolean z, boolean z2) {
        this.a = d;
        this.b = d2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j80)) {
            return false;
        }
        j80 j80Var = (j80) obj;
        return Double.compare(this.a, j80Var.a) == 0 && Double.compare(this.b, j80Var.b) == 0 && this.c == j80Var.c && this.d == j80Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + x7b.i(x7b.g(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbQ = je3.q("AtomRenderEnvironment(scale=", this.a, ", textScale=");
        sbQ.append(this.b);
        sbQ.append(", loading=");
        sbQ.append(this.c);
        sbQ.append(", tailBone=");
        sbQ.append(this.d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
