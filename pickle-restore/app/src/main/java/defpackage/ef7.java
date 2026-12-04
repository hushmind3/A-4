package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ef7 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public ef7(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final ef7 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new ef7(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(ef7 ef7Var) {
        if (ef7Var == null) {
            return false;
        }
        if (this == ef7Var) {
            return true;
        }
        return this.a.equals(ef7Var.a) && this.b == ef7Var.b && this.c == ef7Var.c && this.d == ef7Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef7)) {
            return false;
        }
        ef7 ef7Var = (ef7) obj;
        return b(ef7Var) && this.e == ef7Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public ef7(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public ef7(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public ef7(Object obj) {
        this(obj, -1L);
    }
}
