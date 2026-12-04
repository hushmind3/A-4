package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p72 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ fm2 b;

    public /* synthetic */ p72(fm2 fm2Var, int i) {
        this.a = i;
        this.b = fm2Var;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        fm2 fm2Var = this.b;
        switch (i) {
            case 0:
                fm2Var.g();
                break;
            default:
                if (!fm2Var.g) {
                    fm2Var.l(true);
                }
                break;
        }
        return kxbVar;
    }
}
