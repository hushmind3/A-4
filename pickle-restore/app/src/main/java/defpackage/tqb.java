package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class tqb {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final tr5 i;
    public final tr5 j;
    public final tr5 k;
    public final tr5 l;
    public final tr5 m;
    public final int n;
    public final int o;
    public final tr5 p;
    public final rqb q;
    public final tr5 r;
    public final tr5 s;
    public final boolean t;
    public final int u;
    public final boolean v;
    public final wr5 w;
    public final as5 x;

    static {
        new tqb(new sqb());
        m1c.C(1);
        m1c.C(2);
        m1c.C(3);
        m1c.C(4);
        je3.t(5, 6, 7, 8, 9);
        je3.t(10, 11, 12, 13, 14);
        je3.t(15, 16, 17, 18, 19);
        je3.t(20, 21, 22, 23, 24);
        je3.t(25, 26, 27, 28, 29);
        je3.t(30, 31, 32, 33, 34);
        m1c.C(35);
        m1c.C(36);
        m1c.C(37);
        m1c.C(38);
    }

    public tqb(sqb sqbVar) {
        this.a = sqbVar.a;
        this.b = sqbVar.b;
        this.c = sqbVar.c;
        this.d = sqbVar.d;
        this.e = sqbVar.e;
        this.f = sqbVar.f;
        this.g = sqbVar.g;
        this.h = sqbVar.h;
        this.i = sqbVar.i;
        this.j = sqbVar.j;
        this.k = sqbVar.k;
        this.l = sqbVar.l;
        this.n = sqbVar.n;
        this.m = sqbVar.m;
        this.o = sqbVar.o;
        this.p = sqbVar.p;
        this.q = sqbVar.q;
        this.r = sqbVar.r;
        this.t = sqbVar.s;
        this.s = sqbVar.t;
        this.u = sqbVar.u;
        this.v = sqbVar.v;
        this.w = wr5.b(sqbVar.w);
        this.x = as5.p(sqbVar.x);
    }

    public sqb a() {
        sqb sqbVar = new sqb();
        sqbVar.c(this);
        return sqbVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        tqb tqbVar = (tqb) obj;
        if (this.a == tqbVar.a && this.b == tqbVar.b && this.c == tqbVar.c && this.d == tqbVar.d && this.h == tqbVar.h && this.e == tqbVar.e && this.f == tqbVar.f && this.g == tqbVar.g && this.i.equals(tqbVar.i) && this.j.equals(tqbVar.j) && this.k.equals(tqbVar.k) && this.l.equals(tqbVar.l) && this.n == tqbVar.n && this.m.equals(tqbVar.m) && this.o == tqbVar.o && this.p.equals(tqbVar.p) && this.q.equals(tqbVar.q) && this.s.equals(tqbVar.s) && this.r.equals(tqbVar.r) && this.t == tqbVar.t && this.u == tqbVar.u && this.v == tqbVar.v) {
            return doe.d(tqbVar.w, this.w) && this.x.equals(tqbVar.x);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.p.hashCode() + ((((this.m.hashCode() + ((((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 28629151) + (this.h ? 1 : 0)) * 31) + this.e) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31)) * 31)) * 31)) * 961)) * 961) + this.n) * 31)) * 31) + this.o) * 31)) * 31;
        this.q.getClass();
        return this.x.hashCode() + ((this.w.hashCode() + ((((((this.s.hashCode() + ((((this.r.hashCode() + ((iHashCode + 29791) * 961)) * 961) + (this.t ? 1 : 0)) * 31)) * 31) + this.u) * 923521) + (this.v ? 1 : 0)) * 31)) * 31);
    }
}
