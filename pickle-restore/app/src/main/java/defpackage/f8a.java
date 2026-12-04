package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class f8a {
    public static final f8a c;
    public static final f8a d;
    public final long a;
    public final long b;

    static {
        f8a f8aVar = new f8a(0L, 0L);
        new f8a(Long.MAX_VALUE, Long.MAX_VALUE);
        c = new f8a(Long.MAX_VALUE, 0L);
        new f8a(0L, Long.MAX_VALUE);
        d = f8aVar;
    }

    public f8a(long j, long j2) {
        q4f.f(j >= 0);
        q4f.f(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f8a.class == obj.getClass()) {
            f8a f8aVar = (f8a) obj;
            if (this.a == f8aVar.a && this.b == f8aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
