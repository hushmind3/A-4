package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ta0 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ kotlin.jvm.functions.Function2<Object, Object, Object> c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ta0(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, String str, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = q75Var;
        this.d = str;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        switch (this.a) {
            case 0:
                return new ta0(this.c, this.d, lc3Var, 0);
            case 1:
                return new ta0(this.c, this.d, lc3Var, 1);
            default:
                return new ta0(this.c, this.d, lc3Var, 2);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) obj;
        kotlin.coroutines.Continuation lc3Var = (kotlin.coroutines.Continuation) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ta0) create(ye3Var, lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        String str = this.d;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = this.c;
        af3 af3Var = af3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    return q75Var.invoke(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i2 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.b;
                if (i3 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    return q75Var.invoke(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i3 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i4 = this.b;
                if (i4 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    return q75Var.invoke(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i4 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
