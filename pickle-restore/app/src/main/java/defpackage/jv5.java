package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jv5 {
    public static final jv5 e = new jv5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public jv5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static jv5 a(jv5 jv5Var, jv5 jv5Var2) {
        return c(Math.max(jv5Var.a, jv5Var2.a), Math.max(jv5Var.b, jv5Var2.b), Math.max(jv5Var.c, jv5Var2.c), Math.max(jv5Var.d, jv5Var2.d));
    }

    public static jv5 b(jv5 jv5Var, jv5 jv5Var2) {
        return c(Math.min(jv5Var.a, jv5Var2.a), Math.min(jv5Var.b, jv5Var2.b), Math.min(jv5Var.c, jv5Var2.c), Math.min(jv5Var.d, jv5Var2.d));
    }

    public static jv5 c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new jv5(i, i2, i3, i4);
    }

    public static jv5 d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return Insets.of(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jv5.class != obj.getClass()) {
            return false;
        }
        jv5 jv5Var = (jv5) obj;
        return this.d == jv5Var.d && this.a == jv5Var.a && this.c == jv5Var.c && this.b == jv5Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return by8.n(sb, this.d, '}');
    }
}
