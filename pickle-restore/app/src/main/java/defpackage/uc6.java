package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class uc6 {
    public final tc6 a;
    public final String b;
    public final boolean c;
    public final String d;

    public uc6(tc6 tc6Var, String str, boolean z, String str2) {
        this.a = tc6Var;
        this.b = str;
        this.c = z;
        this.d = str2;
    }

    public static uc6 a(uc6 uc6Var, String str, boolean z, String str2, int i) {
        tc6 tc6Var = uc6Var.a;
        if ((i & 2) != 0) {
            str = uc6Var.b;
        }
        if ((i & 4) != 0) {
            z = uc6Var.c;
        }
        if ((i & 8) != 0) {
            str2 = uc6Var.d;
        }
        uc6Var.getClass();
        return new uc6(tc6Var, str, z, str2);
    }

    public final boolean b() {
        return this.a != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc6)) {
            return false;
        }
        uc6 uc6Var = (uc6) obj;
        return x16.d(this.a, uc6Var.a) && x16.d(this.b, uc6Var.b) && this.c == uc6Var.c && x16.d(this.d, uc6Var.d);
    }

    public final int hashCode() {
        tc6 tc6Var = this.a;
        int iHashCode = (tc6Var == null ? 0 : tc6Var.hashCode()) * 31;
        String str = this.b;
        int i = x7b.i((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "KeyTransferCoverState(transfer=" + this.a + ", code=" + this.b + ", busy=" + this.c + ", error=" + this.d + ")";
    }

    public /* synthetic */ uc6() {
        this(null, null, false, null);
    }
}
