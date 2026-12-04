package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hz7 extends wf6 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ kz7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hz7(kz7 kz7Var, int i) {
        super(0);
        this.a = i;
        this.b = kz7Var;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        int i = this.a;
        kxb kxbVar = kxb.a;
        kz7 kz7Var = this.b;
        switch (i) {
            case 0:
                vh1 vh1Var = kz7Var.V1;
                vh1Var.getClass();
                kz7Var.V0(vh1Var, kz7Var.U1);
                break;
            default:
                kz7 kz7Var2 = kz7Var.E1;
                if (kz7Var2 != null) {
                    kz7Var2.i1();
                }
                break;
        }
        return kxbVar;
    }
}
