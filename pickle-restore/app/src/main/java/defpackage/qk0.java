package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qk0 extends fl7 {
    public kmb C1;
    public final /* synthetic */ rk0 D1;

    public qk0(rk0 rk0Var) {
        this.D1 = rk0Var;
    }

    @Override // defpackage.fl7
    public final void S0() {
        rk0 rk0Var = this.D1;
        rk0Var.b = this;
        if (rk0Var.c != null) {
            this.C1 = s0f.e(this, new o1(8, this, rk0Var));
        }
    }

    @Override // defpackage.fl7
    public final void T0() {
        rk0 rk0Var = this.D1;
        if (rk0Var.b == this) {
            rk0Var.b = null;
        }
        kmb kmbVar = this.C1;
        if (kmbVar != null) {
            kmbVar.b();
        }
        this.C1 = null;
    }
}
