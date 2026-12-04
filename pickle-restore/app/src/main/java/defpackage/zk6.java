package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zk6 implements cd7 {
    public final al6 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final cd7 e;
    public final float f;
    public final boolean g;
    public final kotlinx.coroutines.CoroutineScope h;
    public final jz3 i;
    public final long j;
    public final List k;
    public final int l;
    public final int m;
    public final int n;
    public final boolean o;
    public final n78 p;
    public final int q;
    public final int r;

    public zk6(al6 al6Var, int i, boolean z, float f, cd7 cd7Var, float f2, boolean z2, kotlinx.coroutines.CoroutineScope ye3Var, jz3 jz3Var, long j, List list, int i2, int i3, int i4, boolean z3, n78 n78Var, int i5, int i6) {
        this.a = al6Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = cd7Var;
        this.f = f2;
        this.g = z2;
        this.h = ye3Var;
        this.i = jz3Var;
        this.j = j;
        this.k = list;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        this.o = z3;
        this.p = n78Var;
        this.q = i5;
        this.r = i6;
    }

    @Override // defpackage.cd7
    public final Map a() {
        return this.e.a();
    }

    @Override // defpackage.cd7
    public final void b() {
        this.e.b();
    }

    @Override // defpackage.cd7
    public final Function1 c() {
        return this.e.c();
    }

    public final zk6 d(int i, boolean z) {
        al6 al6Var;
        int i2;
        int i3;
        if (this.g) {
            return null;
        }
        List list = this.k;
        if (list.isEmpty() || (al6Var = this.a) == null) {
            return null;
        }
        int i4 = al6Var.r;
        int i5 = this.b - i;
        if (i5 < 0 || i5 >= i4) {
            return null;
        }
        al6 al6Var2 = (al6) zs2.H(list);
        al6 al6Var3 = (al6) zs2.Q(list);
        if (al6Var2.t || al6Var3.t) {
            return null;
        }
        int i6 = al6Var2.p;
        int i7 = this.m;
        int i8 = this.l;
        if (i < 0) {
            if (Math.min((i6 + al6Var2.r) - i8, (al6Var3.p + al6Var3.r) - i7) <= (-i)) {
                return null;
            }
        } else if (Math.min(i8 - i6, i7 - al6Var3.p) <= i) {
            return null;
        }
        int size = list.size();
        int i9 = 0;
        while (i9 < size) {
            al6 al6Var4 = (al6) list.get(i9);
            boolean z2 = al6Var4.c;
            int[] iArr = al6Var4.x;
            if (!al6Var4.t) {
                al6Var4.p += i;
                int length = iArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 & 1;
                    if ((z2 && i11 != 0) || (!z2 && i11 == 0)) {
                        iArr[i10] = iArr[i10] + i;
                    }
                }
                if (z) {
                    int size2 = al6Var4.b.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        pj6 pj6VarA = al6Var4.n.a(i12, al6Var4.l);
                        if (pj6VarA != null) {
                            long j = pj6VarA.k;
                            if (z2) {
                                i2 = (int) (j >> 32);
                                i3 = ((int) (j & 4294967295L)) + i;
                            } else {
                                i2 = ((int) (j >> 32)) + i;
                                i3 = (int) (j & 4294967295L);
                            }
                            pj6VarA.k = (((long) i3) & 4294967295L) | (((long) i2) << 32);
                        } else {
                            i9 = i9;
                        }
                        i12++;
                        i9 = i9;
                    }
                }
            }
            i9++;
        }
        return new zk6(this.a, i5, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, list, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    public final long e() {
        cd7 cd7Var = this.e;
        return (((long) cd7Var.getWidth()) << 32) | (((long) cd7Var.getHeight()) & 4294967295L);
    }

    @Override // defpackage.cd7
    public final int getHeight() {
        return this.e.getHeight();
    }

    @Override // defpackage.cd7
    public final int getWidth() {
        return this.e.getWidth();
    }
}
