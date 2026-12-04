package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class tc6 {
    public final sc6 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public tc6(sc6 sc6Var, String str, String str2, String str3, String str4, String str5) {
        this.a = sc6Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc6)) {
            return false;
        }
        tc6 tc6Var = (tc6) obj;
        return this.a == tc6Var.a && this.b.equals(tc6Var.b) && this.c.equals(tc6Var.c) && this.d.equals(tc6Var.d) && this.e.equals(tc6Var.e) && x16.d(this.f, tc6Var.f);
    }

    public final int hashCode() {
        int iH = x7b.h(x7b.h(x7b.h(x7b.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        String str = this.f;
        return iH + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transfer(role=");
        sb.append(this.a);
        sb.append(", phase=");
        sb.append(this.b);
        sb.append(", requestId=");
        xf6.o(sb, this.c, ", deviceModel=", this.d, ", approverModel=");
        return xf6.j(sb, this.e, ", failure=", this.f, ")");
    }
}
