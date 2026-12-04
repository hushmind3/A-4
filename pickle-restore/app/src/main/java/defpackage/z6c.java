package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class z6c implements a7c {
    public final int a;
    public final int b;
    public final double c;
    public final double d;
    public final int e;

    public z6c(int i, int i2, double d, double d2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = d;
        this.d = d2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6c)) {
            return false;
        }
        z6c z6cVar = (z6c) obj;
        return this.a == z6cVar.a && this.b == z6cVar.b && Double.compare(this.c, z6cVar.c) == 0 && Double.compare(this.d, z6cVar.d) == 0 && this.e == z6cVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + x7b.g(x7b.g(qz3.c(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbN = ig0.n("Transcode(width=", this.a, ", height=", this.b, ", fps=");
        sbN.append(this.c);
        je3.z(sbN, ", sourceFps=", this.d, ", videoBitrate=");
        return ig0.h(this.e, ")", sbN);
    }
}
