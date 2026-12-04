package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o72 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ a82 b;
    public final /* synthetic */ String c;

    public /* synthetic */ o72(a82 a82Var, String str, int i) {
        this.a = i;
        this.b = a82Var;
        this.c = str;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        a82 a82Var = this.b;
        switch (i) {
            case 0:
                a82Var.a(str);
                break;
            case 1:
                vy vyVar = a82Var.o;
                if (vyVar != null) {
                    vyVar.invoke(str);
                }
                break;
            default:
                String str2 = this.c;
                a82Var.l(str2);
                kotlin.coroutines.Continuation lc3Var = null;
                qce.f(a82Var.c, null, null, new uq1((Object) a82Var.d, lc3Var, false, (Object) str2, 10), 3);
                a82Var.p(false, false);
                break;
        }
        return kxbVar;
    }
}
