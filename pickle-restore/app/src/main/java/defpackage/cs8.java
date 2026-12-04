package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class cs8 {
    public final fq7 a = new fq7();
    public zr8 b;

    public final void a() {
        zr8 zr8Var = this.b;
        if (zr8Var == null) {
            return;
        }
        this.b = null;
        this.a.b(new yr8(zr8Var));
    }

    public final void b(long j) {
        if (this.b != null) {
            return;
        }
        zr8 zr8Var = new zr8(j);
        this.b = zr8Var;
        this.a.b(zr8Var);
    }

    public final void c() {
        zr8 zr8Var = this.b;
        if (zr8Var == null) {
            return;
        }
        this.b = null;
        this.a.b(new as8(zr8Var));
    }
}
