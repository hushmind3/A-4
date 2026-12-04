package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class v43 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ c53 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v43(c53 c53Var, kotlin.coroutines.Continuation<?> continuationVar, int i) {
        super(2, continuationVar);
        this.a = i;
        this.c = c53Var;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> continuationVar) {
        int i = this.a;
        c53 c53Var = this.c;
        switch (i) {
            case 0:
                return new v43(c53Var, continuationVar, 0);
            case 1:
                return new v43(c53Var, continuationVar, 1);
            case 2:
                return new v43(c53Var, continuationVar, 2);
            case 3:
                return new v43(c53Var, continuationVar, 3);
            case 4:
                return new v43(c53Var, continuationVar, 4);
            case 5:
                return new v43(c53Var, continuationVar, 5);
            case 6:
                return new v43(c53Var, continuationVar, 6);
            case 7:
                return new v43(c53Var, continuationVar, 7);
            case 8:
                return new v43(c53Var, continuationVar, 8);
            case 9:
                return new v43(c53Var, continuationVar, 9);
            case 10:
                return new v43(c53Var, continuationVar, 10);
            case 11:
                return new v43(c53Var, continuationVar, 11);
            case 12:
                return new v43(c53Var, continuationVar, 12);
            case 13:
                return new v43(c53Var, continuationVar, 13);
            case 14:
                return new v43(c53Var, continuationVar, 14);
            case 15:
                return new v43(c53Var, continuationVar, 15);
            case 16:
                return new v43(c53Var, continuationVar, 16);
            case 17:
                return new v43(c53Var, continuationVar, 17);
            case 18:
                return new v43(c53Var, continuationVar, 18);
            case 19:
                return new v43(c53Var, continuationVar, 19);
            default:
                return new v43(c53Var, continuationVar, 20);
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
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 1:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 2:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 3:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 4:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 5:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 6:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 7:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 8:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 9:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 10:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 11:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 12:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 13:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            case 14:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 15:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 16:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 17:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 18:
                ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
                return af3Var;
            case 19:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
            default:
                return ((v43) create(ye3Var, continuationVar)).invokeSuspend(kxbVar);
        }
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        Object objK;
        int i = this.a;
        int i2 = 2;
        int i3 = 3;
        int i4 = 4;
        kxb kxbVar = kxb.a;
        c53 c53Var = this.c;
        af3 af3Var = af3.a;
        switch (i) {
            case 0:
                int i5 = this.b;
                if (i5 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    if (k1f.c(600L, this) == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i5 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                xg9 xg9Var = c53Var.a.X;
                if (!xg9Var.C) {
                    return kxbVar;
                }
                xg9Var.C = false;
                xg9Var.a();
                return kxbVar;
            case 1:
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    en8 en8Var = c53Var.a.M0;
                    this.b = 1;
                    return en8Var.q(this) == af3Var ? af3Var : kxbVar;
                }
                if (i6 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    xg9 xg9Var2 = c53Var.a.X;
                    this.b = 1;
                    return xg9Var2.c(hj7.a, this) == af3Var ? af3Var : kxbVar;
                }
                if (i7 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i8 = this.b;
                if (i8 != 0) {
                    if (i8 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var = (kotlinx.coroutines.flow.StateFlow<Object>) c53Var.a.e0.c;
                v50 v50Var = new v50(c53Var, i2);
                this.b = 1;
                if (i59Var.a.collect(v50Var, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 4:
                int i9 = this.b;
                if (i9 != 0) {
                    if (i9 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var2 = c53Var.a.j0.c;
                v50 v50Var2 = new v50(c53Var, i3);
                this.b = 1;
                if (i59Var2.a.collect(v50Var2, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 5:
                int i10 = this.b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var3 = c53Var.a.i0.e;
                v50 v50Var3 = new v50(c53Var, i4);
                this.b = 1;
                if (i59Var3.a.collect(v50Var3, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 6:
                int i11 = this.b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var4 = c53Var.a.i0.g;
                v50 v50Var4 = new v50(c53Var, 5);
                this.b = 1;
                if (i59Var4.a.collect(v50Var4, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 7:
                int i12 = this.b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var5 = c53Var.u.a.d;
                v50 v50Var5 = new v50(c53Var, 6);
                this.b = 1;
                if (i59Var5.a.collect(v50Var5, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 8:
                int i13 = this.b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var6 = c53Var.a.b0.j;
                v50 v50Var6 = new v50(c53Var, 7);
                this.b = 1;
                if (i59Var6.a.collect(v50Var6, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 9:
                int i14 = this.b;
                if (i14 != 0) {
                    if (i14 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var7 = c53Var.a.B0.e;
                v50 v50Var7 = new v50(c53Var, 9);
                this.b = 1;
                if (i59Var7.a.collect(v50Var7, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 10:
                int i15 = this.b;
                if (i15 != 0) {
                    if (i15 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var8 = c53Var.a.D;
                v50 v50Var8 = new v50(c53Var, 10);
                this.b = 1;
                if (i59Var8.a.collect(v50Var8, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 11:
                int i16 = this.b;
                if (i16 != 0) {
                    if (i16 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                jz4 jz4VarA = zfe.a(new s50(c53Var.e, 2));
                v50 v50Var9 = new v50(c53Var, 11);
                this.b = 1;
                return jz4VarA.collect(v50Var9, this) == af3Var ? af3Var : kxbVar;
            case 12:
                int i17 = this.b;
                if (i17 != 0) {
                    if (i17 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                jz4 jz4VarA2 = zfe.a(new s50(c53Var.e, 3));
                v50 v50Var10 = new v50(c53Var, 12);
                this.b = 1;
                return jz4VarA2.collect(v50Var10, this) == af3Var ? af3Var : kxbVar;
            case 13:
                int i18 = this.b;
                if (i18 != 0) {
                    if (i18 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                jz4 jz4VarA3 = zfe.a(new s50(c53Var.e, 4));
                v50 v50Var11 = new v50(c53Var, 13);
                this.b = 1;
                return jz4VarA3.collect(v50Var11, this) == af3Var ? af3Var : kxbVar;
            case 14:
                int i19 = this.b;
                if (i19 != 0) {
                    if (i19 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var9 = c53Var.e;
                v50 v50Var12 = new v50(c53Var, 14);
                this.b = 1;
                if (i59Var9.a.collect(v50Var12, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 15:
                int i20 = this.b;
                if (i20 != 0) {
                    if (i20 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var10 = c53Var.a.v0.j;
                v50 v50Var13 = new v50(c53Var, 15);
                this.b = 1;
                if (i59Var10.a.collect(v50Var13, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 16:
                int i21 = this.b;
                if (i21 != 0) {
                    if (i21 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var11 = c53Var.a.t0.p;
                v50 v50Var14 = new v50(c53Var, 16);
                this.b = 1;
                if (i59Var11.a.collect(v50Var14, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 17:
                int i22 = this.b;
                if (i22 != 0) {
                    if (i22 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var12 = c53Var.a.y0.d;
                v50 v50Var15 = new v50(c53Var, 17);
                this.b = 1;
                if (i59Var12.a.collect(v50Var15, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 18:
                int i23 = this.b;
                if (i23 != 0) {
                    if (i23 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ac5.d(obj);
                    }
                    return null;
                }
                ac5.d(obj);
                kotlinx.coroutines.flow.StateFlow<Object> i59Var13 = c53Var.e;
                v50 v50Var16 = new v50(c53Var, 18);
                this.b = 1;
                if (i59Var13.a.collect(v50Var16, this) == af3Var) {
                    return af3Var;
                }
                lo3.c();
                return null;
            case 19:
                int i24 = this.b;
                if (i24 != 0) {
                    if (i24 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                Map map = c73.a;
                a82 a82Var = c53Var.a.r0;
                this.b = 1;
                if (a82Var.t) {
                    objK = kxbVar;
                } else {
                    a82Var.t = true;
                    for (Object obj2 : a82Var.w.values()) {
                        obj2.getClass();
                        ((fm2) obj2).a();
                    }
                    objK = a82Var.k(this);
                }
                return objK == af3Var ? af3Var : kxbVar;
            default:
                int i25 = this.b;
                if (i25 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    return r83.d(c53Var, this) == af3Var ? af3Var : kxbVar;
                }
                if (i25 == 1) {
                    ac5.d(obj);
                    return kxbVar;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
