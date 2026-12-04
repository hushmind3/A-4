package defpackage;

import androidx.media3.transformer.ExportException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jr4 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final jt2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final int o;
    public final ExportException p;
    public final tr5 q;

    public jr4(f99 f99Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, jt2 jt2Var, int i5, int i6, int i7, String str3, String str4, int i8, ExportException exportException) {
        this.q = f99Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = jt2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = exportException;
        a(str2, i8, f99Var, 1);
        a(str4, i8, f99Var, 2);
    }

    public static void a(String str, int i, f99 f99Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        u05 u05VarListIterator = f99Var.listIterator(0);
        while (u05VarListIterator.hasNext()) {
            ir4 ir4Var = (ir4) u05VarListIterator.next();
            if ((i2 == 1 ? ir4Var.d : ir4Var.e) == null) {
                if (c == 1) {
                    return;
                } else {
                    c = 2;
                }
            } else if (c == 2) {
                return;
            } else {
                c = 1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jr4)) {
            return false;
        }
        jr4 jr4Var = (jr4) obj;
        return Objects.equals(this.q, jr4Var.q) && this.a == jr4Var.a && this.b == jr4Var.b && this.c == jr4Var.c && this.d == jr4Var.d && this.e == jr4Var.e && Objects.equals(this.f, jr4Var.f) && Objects.equals(this.g, jr4Var.g) && this.h == jr4Var.h && Objects.equals(this.i, jr4Var.i) && this.j == jr4Var.j && this.k == jr4Var.k && this.l == jr4Var.l && Objects.equals(this.m, jr4Var.m) && Objects.equals(this.n, jr4Var.n) && this.o == jr4Var.o && this.p == jr4Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
