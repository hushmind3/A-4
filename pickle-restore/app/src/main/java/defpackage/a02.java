package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class a02 {
    public final int a;
    public final boolean b;
    public final List c;
    public final List d;
    public final String e;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a02(int i, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        vj4 vj4Var = vj4.a;
        this(i, false, vj4Var, vj4Var, null);
    }

    public static a02 a(a02 a02Var, int i, boolean z, List list, List list2, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = a02Var.a;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            z = a02Var.b;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            list = a02Var.c;
        }
        List list3 = list;
        if ((i2 & 8) != 0) {
            list2 = a02Var.d;
        }
        List list4 = list2;
        if ((i2 & 16) != 0) {
            str = a02Var.e;
        }
        a02Var.getClass();
        list3.getClass();
        list4.getClass();
        return new a02(i3, z2, list3, list4, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a02)) {
            return false;
        }
        a02 a02Var = (a02) obj;
        return this.a == a02Var.a && this.b == a02Var.b && x16.d(this.c, a02Var.c) && x16.d(this.d, a02Var.d) && x16.d(this.e, a02Var.e);
    }

    public final int hashCode() {
        int iB = ig0.b(ig0.b(x7b.i(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(revision=");
        sb.append(this.a);
        sb.append(", backfillComplete=");
        sb.append(this.b);
        sb.append(", photos=");
        sb.append(this.c);
        sb.append(", items=");
        sb.append(this.d);
        sb.append(", roomId=");
        return ig0.l(sb, this.e, ")");
    }

    public a02(int i, boolean z, List list, List list2, String str) {
        this.a = i;
        this.b = z;
        this.c = list;
        this.d = list2;
        this.e = str;
    }
}
