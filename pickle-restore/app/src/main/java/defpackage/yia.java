package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yia {
    public static final yia d = new yia(xqe.d(4278190080L), 0, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public yia(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yia)) {
            return false;
        }
        yia yiaVar = (yia) obj;
        long j = yiaVar.a;
        int i = gt2.k;
        return pvb.a(this.a, j) && b28.c(this.b, yiaVar.b) && this.c == yiaVar.c;
    }

    public final int hashCode() {
        int i = gt2.k;
        return Float.hashCode(this.c) + je3.f(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        xf6.m(this.a, ", offset=", sb);
        sb.append((Object) b28.i(this.b));
        sb.append(", blurRadius=");
        return x7b.q(sb, this.c, ')');
    }
}
