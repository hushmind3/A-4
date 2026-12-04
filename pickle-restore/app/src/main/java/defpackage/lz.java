package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class lz extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ o10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lz(o10 o10Var, kotlin.coroutines.Continuation<?> continuationVar, int i) {
        super(2, continuationVar);
        this.a = i;
        this.c = o10Var;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> continuationVar) {
        int i = this.a;
        o10 o10Var = this.c;
        switch (i) {
            case 0:
                return new lz(o10Var, continuationVar, 0);
            case 1:
                return new lz(o10Var, continuationVar, 1);
            case 2:
                return new lz(o10Var, continuationVar, 2);
            case 3:
                return new lz(o10Var, continuationVar, 3);
            case 4:
                return new lz(o10Var, continuationVar, 4);
            case 5:
                return new lz(o10Var, continuationVar, 5);
            case 6:
                return new lz(o10Var, continuationVar, 6);
            case 7:
                return new lz(o10Var, continuationVar, 7);
            default:
                return new lz(o10Var, continuationVar, 8);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        af3 af3Var = af3.a;
        kxb kxbVar = kxb.a;
        kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) obj;
        kotlin.coroutines.Continuation<?> continuationVar = (kotlin.coroutines.Continuation<?>) obj2;
        switch (i) {
            case 0:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 1:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 2:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 3:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 4:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 5:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 6:
                ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 7:
                ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            default:
                return ((lz) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
        }
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        lv3 lv3Var = null;
        switch (this.a) {
            case 0:
                af3 af3Var = af3.a;
                int i4 = this.b;
                if (i4 == 0) {
                    ac5.d(obj);
                    fo5 fo5Var = this.c.i.a;
                    this.b = 1;
                    if (fo5Var.P(67108864L, this) == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i4 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 1:
                af3 af3Var2 = af3.a;
                int i5 = this.b;
                if (i5 == 0) {
                    ac5.d(obj);
                    en8 en8Var = this.c.M0;
                    this.b = 1;
                    if (en8Var.g(this) == af3Var2) {
                        return af3Var2;
                    }
                } else {
                    if (i5 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 2:
                o10 o10Var = this.c;
                af3 af3Var3 = af3.a;
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    kotlinx.coroutines.flow.StateFlow<Object> i59Var = o10Var.x.b;
                    yk3 yk3Var = o10Var.y;
                    co1 co1VarA = d05.a(i59Var, (kotlinx.coroutines.flow.StateFlow<Object>) yk3Var.j, (kotlinx.coroutines.flow.StateFlow<Object>) yk3Var.k, o10Var.A.i);
                    a00 a00Var = new a00(o10Var, i2);
                    this.b = 1;
                    if (co1VarA.collect(a00Var, this) == af3Var3) {
                        return af3Var3;
                    }
                } else {
                    if (i6 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 3:
                af3 af3Var4 = af3.a;
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    t10 t10Var = this.c.B;
                    String str = qq2.a;
                    String str2 = qq2.b;
                    this.b = 1;
                    if (t10Var.T(str2, this) == af3Var4) {
                        return af3Var4;
                    }
                } else {
                    if (i7 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 4:
                af3 af3Var5 = af3.a;
                int i8 = this.b;
                if (i8 == 0) {
                    ac5.d(obj);
                    nx3 nx3Var = this.c.m0;
                    this.b = 1;
                    if (nx3Var.e(this) == af3Var5) {
                        return af3Var5;
                    }
                } else {
                    if (i8 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 5:
                af3 af3Var6 = af3.a;
                int i9 = this.b;
                if (i9 == 0) {
                    ac5.d(obj);
                    nx3 nx3Var2 = this.c.m0;
                    this.b = 1;
                    if (nx3Var2.e(this) == af3Var6) {
                        return af3Var6;
                    }
                } else {
                    if (i9 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 6:
                af3 af3Var7 = af3.a;
                int i10 = this.b;
                if (i10 == 0) {
                    ac5.d(obj);
                    o10 o10Var2 = this.c;
                    kotlinx.coroutines.flow.StateFlow<Object> i59Var2 = o10Var2.P1;
                    a00 a00Var2 = new a00(o10Var2, i3);
                    this.b = 1;
                    if (i59Var2.a.collect(a00Var2, this) == af3Var7) {
                        return af3Var7;
                    }
                } else {
                    if (i10 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                lo3.c();
                return null;
            case 7:
                af3 af3Var8 = af3.a;
                int i11 = this.b;
                if (i11 == 0) {
                    ac5.d(obj);
                    o10 o10Var3 = this.c;
                    kotlinx.coroutines.flow.StateFlow<Object> i59Var3 = o10Var3.R1;
                    a00 a00Var3 = new a00(o10Var3, i);
                    this.b = 1;
                    if (i59Var3.a.collect(a00Var3, this) == af3Var8) {
                        return af3Var8;
                    }
                } else {
                    if (i11 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                lo3.c();
                return null;
            default:
                af3 af3Var9 = af3.a;
                int i12 = this.b;
                if (i12 == 0) {
                    ac5.d(obj);
                    kl8 kl8Var = new kl8(13);
                    this.b = 1;
                    if (tre.d(getContext()).a(kl8Var, this) == af3Var9) {
                        return af3Var9;
                    }
                } else {
                    if (i12 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                o10 o10Var4 = this.c;
                iw3 iw3Var = o10Var4.l0;
                iw3Var.K = false;
                if (!iw3Var.X) {
                    iw3Var.X = true;
                    iw3Var.x();
                    lv3 lv3Var2 = iw3Var.V;
                    iw3Var.V = null;
                    lv3Var = lv3Var2;
                }
                if (lv3Var != null) {
                    if (!o10Var4.a1) {
                        nx3 nx3Var3 = o10Var4.m0;
                        nx3Var3.getClass();
                        nx3Var3.f.l("ui_definitions_load", bb7.j(new vb8("source", f86.c(lv3Var.a.a)), new vb8("tier", f86.c(lv3Var.b.a)), new vb8("entries_compiled", f86.b(Double.valueOf(lv3Var.c))), new vb8("elapsed_ms", f86.b(Double.valueOf(lv3Var.d)))));
                    }
                    o10Var4.n();
                }
                return kxb.a;
        }
    }
}
