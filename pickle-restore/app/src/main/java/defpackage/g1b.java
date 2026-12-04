package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1b implements f1b {
    public final p80 a = new p80(0);

    public final boolean g(int i) {
        return (this.a.get() & i) != 0;
    }

    public final void j(int i) {
        p80 p80Var;
        int i2;
        do {
            p80Var = this.a;
            i2 = p80Var.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!p80Var.compareAndSet(i2, i2 | i));
    }
}
