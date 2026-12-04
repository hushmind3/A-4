package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class a54 implements AutoCloseable {
    public final z44 a;
    public boolean b;
    public final /* synthetic */ d54 c;

    public a54(d54 d54Var, z44 z44Var) {
        this.c = d54Var;
        this.a = z44Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        d54 d54Var = this.c;
        synchronized (d54Var.X) {
            z44 z44Var = this.a;
            int i = z44Var.h - 1;
            z44Var.h = i;
            if (i == 0 && z44Var.f) {
                d54Var.u(z44Var);
            }
        }
    }
}
