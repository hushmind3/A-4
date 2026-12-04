package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class t9a {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final jkb f;

    public t9a(long j, int i, int i2, int i3, int i4, jkb jkbVar) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = jkbVar;
    }

    public final z9a a(int i) {
        return new z9a(kfd.A(this.f, i), i, this.a);
    }

    public final wg3 b() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return wg3.b;
        }
        return i > i2 ? wg3.a : wg3.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.a);
        sb.append(", range=(");
        int i = this.c;
        sb.append(i);
        sb.append('-');
        jkb jkbVar = this.f;
        sb.append(kfd.A(jkbVar, i));
        sb.append(',');
        int i2 = this.d;
        sb.append(i2);
        sb.append('-');
        sb.append(kfd.A(jkbVar, i2));
        sb.append("), prevOffset=");
        return by8.n(sb, this.e, ')');
    }
}
