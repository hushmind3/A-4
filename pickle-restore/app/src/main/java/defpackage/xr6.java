package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xr6 {
    public static final Object k = new Object();
    public final Object a;
    public final ir9 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final i6 j;

    public xr6() {
        this.a = new Object();
        this.b = new ir9();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new i6(this, 18);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (e30.f().g()) {
            return;
        }
        in3.j(by8.m("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(wr6 wr6Var) {
        if (wr6Var.b) {
            if (!wr6Var.d()) {
                wr6Var.a(false);
                return;
            }
            int i = wr6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            wr6Var.c = i2;
            wr6Var.a.b(this.e);
        }
    }

    public final void c(wr6 wr6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (wr6Var != null) {
                b(wr6Var);
                wr6Var = null;
            } else {
                ir9 ir9Var = this.b;
                gr9 gr9Var = new gr9(ir9Var);
                ir9Var.c.put(gr9Var, Boolean.FALSE);
                while (gr9Var.hasNext()) {
                    b((wr6) ((Map.Entry) gr9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final Object d() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(rn6 rn6Var, v18 v18Var) {
        Object obj;
        a("observe");
        if (((tn6) rn6Var.getLifecycle()).d == ym6.a) {
            return;
        }
        vr6 vr6Var = new vr6(this, rn6Var, v18Var);
        ir9 ir9Var = this.b;
        fr9 fr9VarA = ir9Var.a(v18Var);
        if (fr9VarA != null) {
            obj = fr9VarA.b;
        } else {
            fr9 fr9Var = new fr9(v18Var, vr6Var);
            ir9Var.d++;
            fr9 fr9Var2 = ir9Var.b;
            if (fr9Var2 == null) {
                ir9Var.a = fr9Var;
                ir9Var.b = fr9Var;
            } else {
                fr9Var2.c = fr9Var;
                fr9Var.d = fr9Var2;
                ir9Var.b = fr9Var;
            }
            obj = null;
        }
        wr6 wr6Var = (wr6) obj;
        if (wr6Var != null && !wr6Var.c(rn6Var)) {
            in3.n("Cannot add the same observer with different lifecycles");
        } else {
            if (wr6Var != null) {
                return;
            }
            rn6Var.getLifecycle().a(vr6Var);
        }
    }

    public final void f(v18 v18Var) {
        Object obj;
        a("observeForever");
        ur6 ur6Var = new ur6(this, v18Var);
        ir9 ir9Var = this.b;
        fr9 fr9VarA = ir9Var.a(v18Var);
        if (fr9VarA != null) {
            obj = fr9VarA.b;
        } else {
            fr9 fr9Var = new fr9(v18Var, ur6Var);
            ir9Var.d++;
            fr9 fr9Var2 = ir9Var.b;
            if (fr9Var2 == null) {
                ir9Var.a = fr9Var;
                ir9Var.b = fr9Var;
            } else {
                fr9Var2.c = fr9Var;
                fr9Var.d = fr9Var2;
                ir9Var.b = fr9Var;
            }
            obj = null;
        }
        wr6 wr6Var = (wr6) obj;
        if (wr6Var instanceof vr6) {
            in3.n("Cannot add the same observer with different lifecycles");
        } else {
            if (wr6Var != null) {
                return;
            }
            ur6Var.a(true);
        }
    }

    public void i(v18 v18Var) {
        a("removeObserver");
        wr6 wr6Var = (wr6) this.b.c(v18Var);
        if (wr6Var == null) {
            return;
        }
        wr6Var.b();
        wr6Var.a(false);
    }

    public abstract void j(Object obj);

    public void g() {
    }

    public void h() {
    }

    public xr6(Object obj) {
        this.a = new Object();
        this.b = new ir9();
        this.c = 0;
        this.f = k;
        this.j = new i6(this, 18);
        this.e = obj;
        this.g = 0;
    }
}
