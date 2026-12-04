package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class sua extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sua(String str, int i, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = i;
        this.d = str;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        String str = this.d;
        switch (i) {
            case 0:
                sua suaVar = new sua(str, 0, lc3Var);
                suaVar.c = obj;
                return suaVar;
            case 1:
                sua suaVar2 = new sua(str, 1, lc3Var);
                suaVar2.c = obj;
                return suaVar2;
            case 2:
                sua suaVar3 = new sua(str, 2, lc3Var);
                suaVar3.c = obj;
                return suaVar3;
            case 3:
                sua suaVar4 = new sua(str, 3, lc3Var);
                suaVar4.c = obj;
                return suaVar4;
            case 4:
                sua suaVar5 = new sua(str, 4, lc3Var);
                suaVar5.c = obj;
                return suaVar5;
            default:
                sua suaVar6 = new sua(str, 5, lc3Var);
                suaVar6.c = obj;
                return suaVar6;
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        gua guaVar = (gua) obj;
        kotlin.coroutines.Continuation lc3Var = (kotlin.coroutines.Continuation) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((sua) create(guaVar, lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        String str = this.d;
        af3 af3Var = af3.a;
        switch (i) {
            case 0:
                gua guaVar = (gua) this.c;
                int i2 = this.b;
                if (i2 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    return guaVar.b(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i2 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                gua guaVar2 = (gua) this.c;
                int i3 = this.b;
                if (i3 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    return guaVar2.f(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i3 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                gua guaVar3 = (gua) this.c;
                int i4 = this.b;
                if (i4 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    return guaVar3.k(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i4 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                gua guaVar4 = (gua) this.c;
                int i5 = this.b;
                if (i5 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    return guaVar4.s(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i5 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                gua guaVar5 = (gua) this.c;
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    return guaVar5.z(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i6 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                gua guaVar6 = (gua) this.c;
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    return guaVar6.E(str, this) == af3Var ? af3Var : kxbVar;
                }
                if (i7 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
