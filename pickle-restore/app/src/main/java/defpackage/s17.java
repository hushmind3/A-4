package defpackage;

import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class s17 {
    public final double a;
    public final double b;
    public final double c;
    public final boolean d;
    public final Instant e;

    public s17(double d, double d2, double d3, boolean z, Instant instant) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = z;
        this.e = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s17)) {
            return false;
        }
        s17 s17Var = (s17) obj;
        return Double.compare(this.a, s17Var.a) == 0 && Double.compare(this.b, s17Var.b) == 0 && Double.compare(this.c, s17Var.c) == 0 && this.d == s17Var.d && this.e.equals(s17Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + x7b.i(x7b.g(x7b.g(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbQ = je3.q("LocationFix(latitude=", this.a, ", longitude=");
        sbQ.append(this.b);
        je3.z(sbQ, ", accuracyM=", this.c, ", precise=");
        sbQ.append(this.d);
        sbQ.append(", takenAt=");
        sbQ.append(this.e);
        sbQ.append(")");
        return sbQ.toString();
    }
}
