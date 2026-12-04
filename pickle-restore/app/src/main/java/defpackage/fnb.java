package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fnb {
    public static final Object o = new Object();
    public static final pe7 p;
    public Object a = o;
    public pe7 b = p;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public le7 h;
    public boolean i;
    public long j;
    public long k;
    public int l;
    public int m;
    public long n;

    static {
        he7 he7Var = new he7();
        new ys6();
        List list = Collections.EMPTY_LIST;
        u05 u05Var = tr5.b;
        f99 f99Var = f99.e;
        ke7 ke7Var = new ke7();
        ne7 ne7Var = ne7.a;
        Uri uri = Uri.EMPTY;
        p = new pe7("androidx.media3.common.Timeline", new je7(he7Var), uri != null ? new me7(uri, null, null, list, f99Var, -9223372036854775807L) : null, new le7(ke7Var), se7.C, ne7Var);
        je3.t(1, 2, 3, 4, 5);
        je3.t(6, 7, 8, 9, 10);
        m1c.C(11);
        m1c.C(12);
        m1c.C(13);
        m1c.C(14);
    }

    public final boolean a() {
        return this.h != null;
    }

    public final void b(pe7 pe7Var, boolean z, boolean z2, le7 le7Var, long j, long j2) {
        this.a = o;
        this.b = pe7Var != null ? pe7Var : p;
        if (pe7Var != null) {
            me7 me7Var = pe7Var.b;
        }
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = z;
        this.g = z2;
        this.h = le7Var;
        this.j = j;
        this.k = j2;
        this.l = 0;
        this.m = 0;
        this.n = 0L;
        this.i = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !fnb.class.equals(obj.getClass())) {
            return false;
        }
        fnb fnbVar = (fnb) obj;
        return Objects.equals(this.a, fnbVar.a) && Objects.equals(this.b, fnbVar.b) && Objects.equals(this.h, fnbVar.h) && this.c == fnbVar.c && this.d == fnbVar.d && this.e == fnbVar.e && this.f == fnbVar.f && this.g == fnbVar.g && this.i == fnbVar.i && this.j == fnbVar.j && this.k == fnbVar.k && this.l == fnbVar.l && this.m == fnbVar.m && this.n == fnbVar.n;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 961;
        le7 le7Var = this.h;
        int iHashCode2 = le7Var == null ? 0 : le7Var.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31;
        long j4 = this.j;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.k;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.l) * 31) + this.m) * 31;
        long j6 = this.n;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
