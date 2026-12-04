package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fb8 implements cd7 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final n78 e;
    public final int f;
    public final int g;
    public final int h;
    public final id7 i;
    public final id7 j;
    public final float k;
    public final int l;
    public final boolean m;
    public final iue n;
    public final cd7 o;
    public final boolean p;
    public final List q;
    public final List r;
    public final kotlinx.coroutines.CoroutineScope s;
    public final jz3 t;
    public final long u;

    public fb8(List list, int i, int i2, int i3, n78 n78Var, int i4, int i5, int i6, id7 id7Var, id7 id7Var2, float f, int i7, boolean z, iue iueVar, cd7 cd7Var, boolean z2, List list2, List list3, kotlinx.coroutines.CoroutineScope ye3Var, jz3 jz3Var, long j) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = n78Var;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = id7Var;
        this.j = id7Var2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = iueVar;
        this.o = cd7Var;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = ye3Var;
        this.t = jz3Var;
        this.u = j;
    }

    @Override // defpackage.cd7
    public final Map a() {
        return this.o.a();
    }

    @Override // defpackage.cd7
    public final void b() {
        this.o.b();
    }

    @Override // defpackage.cd7
    public final Function1 c() {
        return this.o.c();
    }

    public final fb8 d(int i) {
        int i2;
        int i3 = this.b + this.c;
        if (this.p) {
            return null;
        }
        List list = this.a;
        if (list.isEmpty() || this.i == null || (i2 = this.l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        id7 id7Var = (id7) zs2.H(list);
        id7 id7Var2 = (id7) zs2.Q(list);
        int i4 = this.g;
        int i5 = this.f;
        if (i < 0) {
            if (Math.min((id7Var.j + i3) - i5, (id7Var2.j + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - id7Var.j, i4 - id7Var2.j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((id7) list.get(i6)).a(i);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((id7) list2.get(i7)).a(i);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((id7) list3.get(i8)).a(i);
        }
        return new fb8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f, i2, this.m || i > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long e() {
        cd7 cd7Var = this.o;
        return (((long) cd7Var.getWidth()) << 32) | (((long) cd7Var.getHeight()) & 4294967295L);
    }

    @Override // defpackage.cd7
    public final int getHeight() {
        return this.o.getHeight();
    }

    @Override // defpackage.cd7
    public final int getWidth() {
        return this.o.getWidth();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ fb8(int i, int i2, int i3, int i4, int i5, int i6, iue iueVar, cd7 cd7Var, kotlinx.coroutines.CoroutineScope ye3Var, jz3 jz3Var, long j) {
        vj4 vj4Var = vj4.a;
        this(vj4Var, i, i2, i3, n78.b, i4, i5, i6, null, null, 0.0f, 0, false, iueVar, cd7Var, false, vj4Var, vj4Var, ye3Var, jz3Var, j);
    }
}
