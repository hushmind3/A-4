package defpackage;

import com.pickle.client.app.PickleApplication;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ak8 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ PickleApplication c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak8(PickleApplication pickleApplication, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = pickleApplication;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        PickleApplication pickleApplication = this.c;
        switch (i) {
            case 0:
                return new ak8(pickleApplication, lc3Var, 0);
            default:
                return new ak8(pickleApplication, lc3Var, 1);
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
        return ((ak8) create(ye3Var, lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        PickleApplication pickleApplication = this.c;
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
                int i3 = b20.i;
                this.b = 1;
                as3 as3Var = j54.a;
                Object objG = qce.g(pq3.c, new db(pickleApplication, (kotlin.coroutines.Continuation) null, 4), this);
                return objG == af3Var ? af3Var : objG;
            default:
                int i4 = this.b;
                if (i4 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    obj = pickleApplication.b(this);
                    if (obj == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i4 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                o10 o10Var = ((o10) obj).T1.a;
                String strG = o10Var.g();
                if (strG != null) {
                    qce.f(o10Var.c, null, null, new s1(o10Var, strG, System.currentTimeMillis(), (kotlin.coroutines.Continuation) null, 2), 3);
                }
                return kotlin.Unit.INSTANCE;
        }
    }
}
