package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class sqb {
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int e = Integer.MAX_VALUE;
    public int f = Integer.MAX_VALUE;
    public boolean g = true;
    public boolean h = true;
    public tr5 i;
    public tr5 j;
    public tr5 k;
    public tr5 l;
    public tr5 m;
    public int n;
    public int o;
    public tr5 p;
    public rqb q;
    public tr5 r;
    public boolean s;
    public tr5 t;
    public int u;
    public boolean v;
    public HashMap w;
    public HashSet x;

    public sqb() {
        u05 u05Var = tr5.b;
        f99 f99Var = f99.e;
        this.i = f99Var;
        this.j = f99Var;
        this.k = f99Var;
        this.l = f99Var;
        this.m = f99Var;
        this.n = Integer.MAX_VALUE;
        this.o = Integer.MAX_VALUE;
        this.p = f99Var;
        this.q = rqb.a;
        this.r = f99Var;
        this.s = true;
        this.t = f99Var;
        this.u = 0;
        this.v = false;
        this.w = new HashMap();
        this.x = new HashSet();
    }

    public tqb a() {
        return new tqb(this);
    }

    public sqb b(int i) {
        Iterator it = this.w.values().iterator();
        while (it.hasNext()) {
            if (((qqb) it.next()).a.c == i) {
                it.remove();
            }
        }
        return this;
    }

    public final void c(tqb tqbVar) {
        this.a = tqbVar.a;
        this.b = tqbVar.b;
        this.c = tqbVar.c;
        this.d = tqbVar.d;
        this.e = tqbVar.e;
        this.f = tqbVar.f;
        this.g = tqbVar.g;
        this.h = tqbVar.h;
        this.j = tqbVar.j;
        this.i = tqbVar.i;
        this.k = tqbVar.k;
        this.l = tqbVar.l;
        this.m = tqbVar.m;
        this.n = tqbVar.n;
        this.o = tqbVar.o;
        this.p = tqbVar.p;
        this.q = tqbVar.q;
        this.r = tqbVar.r;
        this.s = tqbVar.t;
        this.t = tqbVar.s;
        this.u = tqbVar.u;
        this.v = tqbVar.v;
        this.x = new HashSet(tqbVar.x);
        this.w = new HashMap(tqbVar.w);
    }

    public sqb d() {
        this.u = -3;
        return this;
    }

    public sqb e(qqb qqbVar) {
        iqb iqbVar = qqbVar.a;
        b(iqbVar.c);
        this.w.put(iqbVar, qqbVar);
        return this;
    }

    public sqb f() {
        return g(new String[0]);
    }

    public sqb g(String... strArr) {
        pr5 pr5VarO = tr5.o();
        for (String str : strArr) {
            str.getClass();
            pr5VarO.b(m1c.J(str));
        }
        this.r = pr5VarO.g();
        this.s = false;
        return this;
    }

    public sqb h() {
        this.s = false;
        return this;
    }

    public sqb i(int i, boolean z) {
        HashSet hashSet = this.x;
        if (z) {
            hashSet.add(Integer.valueOf(i));
            return this;
        }
        hashSet.remove(Integer.valueOf(i));
        return this;
    }
}
