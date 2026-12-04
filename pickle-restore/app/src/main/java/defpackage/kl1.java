package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kl1 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ kl1(nb8 nb8Var, int i) {
        this.a = i;
        this.b = nb8Var;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        int iC;
        int i = this.a;
        nb8 nb8Var = this.b;
        switch (i) {
            case 0:
                return Float.valueOf(nb8Var.k() + nb8Var.d.c());
            case 1:
                return Integer.valueOf(nb8Var.m());
            case 2:
                return Integer.valueOf(nb8Var.m());
            case 3:
                return Integer.valueOf(nb8Var.k.a() ? ((era) nb8Var.r).k() : nb8Var.d.c());
            case 4:
                dq7 dq7Var = nb8Var.q;
                boolean zA = nb8Var.k.a();
                e71 e71Var = nb8Var.d;
                if (!zA) {
                    iC = e71Var.c();
                } else if (((era) dq7Var).k() != -1) {
                    iC = ((era) dq7Var).k();
                } else {
                    float fAbs = Math.abs(nb8Var.k());
                    jz3 jz3Var = nb8Var.n;
                    ob8 ob8Var = pb8.a;
                    if (fAbs >= Math.abs(Math.min(jz3Var.k0(56.0f), nb8Var.n() / 2.0f) / nb8Var.n())) {
                        boolean zBooleanValue = ((Boolean) ((jra) nb8Var.F).getValue()).booleanValue();
                        int i2 = nb8Var.e;
                        iC = zBooleanValue ? i2 + 1 : i2;
                    } else {
                        iC = e71Var.c();
                    }
                }
                return Integer.valueOf(nb8Var.j(iC));
            default:
                return Integer.valueOf(nb8Var.m());
        }
    }
}
