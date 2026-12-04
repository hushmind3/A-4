package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lp0 implements Cloneable {
    public Resources.Theme A1;
    public boolean B1;
    public boolean D1;
    public boolean X;
    public int a;
    public boolean z1;
    public u44 b = u44.d;
    public vt8 c = vt8.c;
    public boolean d = true;
    public int e = -1;
    public int f = -1;
    public cb6 g = ak4.b;
    public g78 Y = new g78();
    public m51 Z = new m51(0);
    public Class y1 = Object.class;
    public boolean C1 = true;

    public static boolean i(int i, int i2) {
        return (i & i2) != 0;
    }

    public lp0 b(lp0 lp0Var) {
        if (this.B1) {
            return clone().b(lp0Var);
        }
        int i = lp0Var.a;
        if (i(lp0Var.a, 1048576)) {
            this.D1 = lp0Var.D1;
        }
        if (i(lp0Var.a, 4)) {
            this.b = lp0Var.b;
        }
        if (i(lp0Var.a, 8)) {
            this.c = lp0Var.c;
        }
        if (i(lp0Var.a, 16)) {
            this.a &= -33;
        }
        if (i(lp0Var.a, 32)) {
            this.a &= -17;
        }
        if (i(lp0Var.a, 64)) {
            this.a &= -129;
        }
        if (i(lp0Var.a, 128)) {
            this.a &= -65;
        }
        if (i(lp0Var.a, 256)) {
            this.d = lp0Var.d;
        }
        if (i(lp0Var.a, 512)) {
            this.f = lp0Var.f;
            this.e = lp0Var.e;
        }
        if (i(lp0Var.a, 1024)) {
            this.g = lp0Var.g;
        }
        if (i(lp0Var.a, 4096)) {
            this.y1 = lp0Var.y1;
        }
        if (i(lp0Var.a, 8192)) {
            this.a &= -16385;
        }
        if (i(lp0Var.a, 16384)) {
            this.a &= -8193;
        }
        if (i(lp0Var.a, 32768)) {
            this.A1 = lp0Var.A1;
        }
        if (i(lp0Var.a, 131072)) {
            this.X = lp0Var.X;
        }
        if (i(lp0Var.a, 2048)) {
            this.Z.putAll(lp0Var.Z);
            this.C1 = lp0Var.C1;
        }
        this.a |= lp0Var.a;
        this.Y.b.g(lp0Var.Y.b);
        o();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public lp0 clone() {
        try {
            lp0 lp0Var = (lp0) super.clone();
            g78 g78Var = new g78();
            lp0Var.Y = g78Var;
            g78Var.b.g(this.Y.b);
            m51 m51Var = new m51(0);
            lp0Var.Z = m51Var;
            m51Var.putAll(this.Z);
            lp0Var.z1 = false;
            lp0Var.B1 = false;
            return lp0Var;
        } catch (CloneNotSupportedException e) {
            cp4.l(e);
            return null;
        }
    }

    public final lp0 e(Class cls) {
        if (this.B1) {
            return clone().e(cls);
        }
        this.y1 = cls;
        this.a |= 4096;
        o();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof lp0) {
            return h((lp0) obj);
        }
        return false;
    }

    public final lp0 g(u44 u44Var) {
        if (this.B1) {
            return clone().g(u44Var);
        }
        this.b = u44Var;
        this.a |= 4;
        o();
        return this;
    }

    public final boolean h(lp0 lp0Var) {
        lp0Var.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.d == lp0Var.d && this.e == lp0Var.e && this.f == lp0Var.f && this.X == lp0Var.X && this.b.equals(lp0Var.b) && this.c == lp0Var.c && this.Y.equals(lp0Var.Y) && this.Z.equals(lp0Var.Z) && this.y1.equals(lp0Var.y1) && this.g.equals(lp0Var.g) && i1c.b(this.A1, lp0Var.A1);
    }

    public int hashCode() {
        return i1c.j(i1c.j(i1c.j(i1c.j(i1c.j(i1c.j(i1c.j(i1c.i(0, i1c.i(0, i1c.i(1, i1c.i(this.X ? 1 : 0, i1c.i(this.f, i1c.i(this.e, i1c.i(this.d ? 1 : 0, i1c.j(i1c.i(0, i1c.j(i1c.i(0, i1c.j(i1c.i(0, i1c.i(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.b), this.c), this.Y), this.Z), this.y1), this.g), this.A1);
    }

    public final lp0 j(y64 y64Var, au0 au0Var) {
        if (this.B1) {
            return clone().j(y64Var, au0Var);
        }
        q(y64.g, y64Var);
        return v(au0Var, false);
    }

    public final lp0 k(int i, int i2) {
        if (this.B1) {
            return clone().k(i, i2);
        }
        this.f = i;
        this.e = i2;
        this.a |= 512;
        o();
        return this;
    }

    public final lp0 m() {
        if (this.B1) {
            return clone().m();
        }
        this.c = vt8.d;
        this.a |= 8;
        o();
        return this;
    }

    public final lp0 n(c78 c78Var) {
        if (this.B1) {
            return clone().n(c78Var);
        }
        this.Y.b.remove(c78Var);
        o();
        return this;
    }

    public final void o() {
        if (this.z1) {
            in3.j("You cannot modify locked T, consider clone()");
        }
    }

    public final lp0 q(c78 c78Var, Object obj) {
        if (this.B1) {
            return clone().q(c78Var, obj);
        }
        n4f.c(c78Var);
        this.Y.b.put(c78Var, obj);
        o();
        return this;
    }

    public final lp0 r(cb6 cb6Var) {
        if (this.B1) {
            return clone().r(cb6Var);
        }
        this.g = cb6Var;
        this.a |= 1024;
        o();
        return this;
    }

    public final lp0 s() {
        if (this.B1) {
            return clone().s();
        }
        this.d = false;
        this.a |= 256;
        o();
        return this;
    }

    public final lp0 t(Resources.Theme theme) {
        if (this.B1) {
            return clone().t(theme);
        }
        this.A1 = theme;
        int i = this.a;
        if (theme != null) {
            this.a = i | 32768;
            return q(id9.b, theme);
        }
        this.a = (-32769) & i;
        return n(id9.b);
    }

    public final lp0 u(sp2 sp2Var) {
        y64 y64Var = y64.c;
        if (this.B1) {
            return clone().u(sp2Var);
        }
        q(y64.g, y64Var);
        return v(sp2Var, true);
    }

    public final lp0 v(nrb nrbVar, boolean z) {
        if (this.B1) {
            return clone().v(nrbVar, z);
        }
        s94 s94Var = new s94(nrbVar, z);
        w(Bitmap.class, nrbVar, z);
        w(Drawable.class, s94Var, z);
        w(BitmapDrawable.class, s94Var, z);
        w(wa5.class, new ya5(nrbVar), z);
        o();
        return this;
    }

    public final lp0 w(Class cls, nrb nrbVar, boolean z) {
        if (this.B1) {
            return clone().w(cls, nrbVar, z);
        }
        this.Z.put(cls, nrbVar);
        int i = this.a;
        this.a = 67584 | i;
        this.C1 = false;
        if (z) {
            this.a = i | 198656;
            this.X = true;
        }
        o();
        return this;
    }

    public final lp0 x() {
        if (this.B1) {
            return clone().x();
        }
        this.D1 = true;
        this.a |= 1048576;
        o();
        return this;
    }
}
