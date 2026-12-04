package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nx5 {
    public final String a;
    public final long b;
    public final long c;
    public final String d;

    public nx5(String str, long j, long j2, String str2) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nx5.class != obj.getClass()) {
            return false;
        }
        nx5 nx5Var = (nx5) obj;
        if (this.b == nx5Var.b && this.c == nx5Var.c && this.a.equals(nx5Var.a)) {
            return this.d.equals(nx5Var.d);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return this.d.hashCode() + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InternalAccessToken{accessToken='#####', expiresInMillis=");
        sb.append(this.b);
        sb.append(", issuedClientTimeMillis=");
        return x7b.n(this.c, ", refreshToken='#####'}", sb);
    }
}
