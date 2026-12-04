package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ck8 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ cv5 c;
    public final /* synthetic */ HashMap d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck8(cv5 cv5Var, HashMap map, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = cv5Var;
        this.d = map;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        HashMap map = this.d;
        cv5 cv5Var = this.c;
        switch (i) {
            case 0:
                return new ck8(cv5Var, map, lc3Var, 0);
            default:
                return new ck8(cv5Var, map, lc3Var, 1);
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
        }
        return ((ck8) create(ye3Var, lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        HashMap map = this.d;
        cv5 cv5Var = this.c;
        af3 af3Var = af3.a;
        kotlin.coroutines.Continuation lc3Var = null;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    if (cv5Var.r(map, this) == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i2 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kotlin.Unit.INSTANCE;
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
                ck8 ck8Var = new ck8(cv5Var, map, lc3Var, 0);
                this.b = 1;
                Object objG = doe.g(18000L, ck8Var, this);
                return objG == af3Var ? af3Var : objG;
        }
    }
}
