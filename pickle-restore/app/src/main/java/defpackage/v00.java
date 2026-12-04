package defpackage;

import com.pickle.client.app.auth.m;
import com.pickle.client.platform.location.b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class v00 extends h9b implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ o10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v00(o10 o10Var, kotlin.coroutines.Continuation<Object> lc3Var, int i) {
        super(1, lc3Var);
        this.a = i;
        this.c = o10Var;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<Object> create(kotlin.coroutines.Continuation<Object> lc3Var) {
        int i = this.a;
        o10 o10Var = this.c;
        switch (i) {
            case 0:
                return new v00(o10Var, lc3Var, 0);
            case 1:
                return new v00(o10Var, lc3Var, 1);
            case 2:
                return new v00(o10Var, lc3Var, 2);
            case 3:
                return new v00(o10Var, lc3Var, 3);
            case 4:
                return new v00(o10Var, lc3Var, 4);
            case 5:
                return new v00(o10Var, lc3Var, 5);
            case 6:
                return new v00(o10Var, lc3Var, 6);
            default:
                return new v00(o10Var, lc3Var, 7);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        kotlin.coroutines.Continuation<Object> lc3Var = (kotlin.coroutines.Continuation<Object>) obj;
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
            case 5:
                break;
            case 6:
                break;
        }
        return ((v00) create(lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        kxb kxbVar = kxb.a;
        o10 o10Var = this.c;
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
                p87 p87Var = o10Var.v;
                this.b = 1;
                Object objD = p87Var.D(this);
                return objD == af3Var ? af3Var : objD;
            case 1:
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
                jva jvaVar = o10Var.B0;
                this.b = 1;
                Object objV = jvaVar.V(this);
                return objV == af3Var ? af3Var : objV;
            case 2:
                b bVar = o10Var.A;
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                bVar.n();
                this.b = 1;
                Object objD2 = bVar.d(this);
                return objD2 == af3Var ? af3Var : objD2;
            case 3:
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                b bVar2 = o10Var.A;
                this.b = 1;
                Object objJ = bVar2.j(this);
                return objJ == af3Var ? af3Var : objJ;
            case 4:
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    fg1 fg1Var = o10Var.u;
                    this.b = 1;
                    return fg1Var.a(this) == af3Var ? af3Var : kxbVar;
                }
                if (i6 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    m mVar = o10Var.r;
                    this.b = 1;
                    return mVar.a(this) == af3Var ? af3Var : kxbVar;
                }
                if (i7 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                int i8 = this.b;
                if (i8 == 0) {
                    ac5.d(obj);
                    fg1 fg1Var2 = o10Var.u;
                    this.b = 1;
                    return fg1Var2.a(this) == af3Var ? af3Var : kxbVar;
                }
                if (i8 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i9 = this.b;
                if (i9 == 0) {
                    ac5.d(obj);
                    fg1 fg1Var3 = o10Var.u;
                    gh8 gh8Var = gh8.f;
                    this.b = 1;
                    obj = fg1Var3.j(gh8Var, this);
                    if (obj == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i9 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return Boolean.valueOf(((kh8) obj).a);
        }
    }
}
