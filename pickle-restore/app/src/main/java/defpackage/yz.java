package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class yz extends h9b implements Function3 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ String c;
    public /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz(Object obj, kotlin.coroutines.Continuation<Object> lc3Var, int i) {
        super(3, lc3Var);
        this.a = i;
        this.e = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        Object obj4 = this.e;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.coroutines.Continuation<Object> lc3Var = (kotlin.coroutines.Continuation<Object>) obj3;
        switch (i) {
            case 0:
                yz yzVar = new yz((o10) obj4, lc3Var, 0);
                yzVar.c = str;
                yzVar.d = zBooleanValue;
                return yzVar.invokeSuspend(kxbVar);
            default:
                yz yzVar2 = new yz((c53) obj4, lc3Var, 1);
                yzVar2.c = str;
                yzVar2.d = zBooleanValue;
                return yzVar2.invokeSuspend(kxbVar);
        }
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        Object obj2 = this.e;
        af3 af3Var = af3.a;
        switch (i) {
            case 0:
                String str = this.c;
                boolean z = this.d;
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
                as3 as3Var = j54.a;
                mh5 mh5Var = z77.a;
                xz xzVar = new xz((o10) obj2, str, z, null);
                this.c = null;
                this.d = z;
                this.b = 1;
                Object objG = qce.g(mh5Var, xzVar, this);
                return objG == af3Var ? af3Var : objG;
            default:
                String str2 = this.c;
                boolean z2 = this.d;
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
                c53 c53Var = (c53) obj2;
                ru3 ru3VarA = qce.a(c53Var.a.c, null, null, new qi1(c53Var, z2, str2, (kotlin.coroutines.Continuation<Object>) null, 6), 3);
                this.c = null;
                this.d = z2;
                this.b = 1;
                Object objW = ru3VarA.w(this);
                return objW == af3Var ? af3Var : objW;
        }
    }
}
