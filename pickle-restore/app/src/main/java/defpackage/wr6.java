package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wr6 {
    public final v18 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ xr6 d;

    public wr6(xr6 xr6Var, v18 v18Var) {
        this.d = xr6Var;
        this.a = v18Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        xr6 xr6Var = this.d;
        int i2 = xr6Var.c;
        xr6Var.c = i + i2;
        if (!xr6Var.d) {
            xr6Var.d = true;
            while (true) {
                try {
                    int i3 = xr6Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        xr6Var.g();
                    } else if (z3) {
                        xr6Var.h();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    xr6Var.d = false;
                    throw th;
                }
            }
            xr6Var.d = false;
        }
        if (this.b) {
            xr6Var.c(this);
        }
    }

    public boolean c(rn6 rn6Var) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
