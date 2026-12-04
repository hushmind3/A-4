package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class gz9 extends h9b implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ aia c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz9(aia aiaVar, String str, kotlin.coroutines.Continuation lc3Var, int i) {
        super(1, lc3Var);
        this.a = i;
        this.c = aiaVar;
        this.d = str;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        String str = this.d;
        aia aiaVar = this.c;
        switch (i) {
            case 0:
                return new gz9(aiaVar, str, lc3Var, 0);
            default:
                return new gz9(aiaVar, str, lc3Var, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        kotlin.coroutines.Continuation lc3Var = (kotlin.coroutines.Continuation) obj;
        switch (i) {
            case 0:
                break;
        }
        return ((gz9) create(lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        String str = this.d;
        aia aiaVar = this.c;
        af3 af3Var = af3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                gua guaVar = aiaVar.a.S;
                this.b = 1;
                guaVar.getClass();
                Object objI = guaVar.I(this, "DELETE", "api/contacts/".concat(str), null);
                return objI == af3Var ? af3Var : objI;
            default:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                gua guaVar2 = aiaVar.a.S;
                this.b = 1;
                guaVar2.getClass();
                Object objI2 = guaVar2.I(this, "DELETE", "api/contact-groups/".concat(str), null);
                return objI2 == af3Var ? af3Var : objI2;
        }
    }
}
