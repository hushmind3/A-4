package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class d6 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ double c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6(int i, kotlin.coroutines.Continuation<Object> lc3Var, int i2) {
        super(i, lc3Var);
        this.a = i2;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<Object> create(Object obj, kotlin.coroutines.Continuation<Object> lc3Var) {
        switch (this.a) {
            case 0:
                d6 d6Var = new d6(2, lc3Var, 0);
                d6Var.c = ((Number) obj).doubleValue();
                return d6Var;
            case 1:
                d6 d6Var2 = new d6(2, lc3Var, 1);
                d6Var2.c = ((Number) obj).doubleValue();
                return d6Var2;
            case 2:
                d6 d6Var3 = new d6(2, lc3Var, 2);
                d6Var3.c = ((Number) obj).doubleValue();
                return d6Var3;
            case 3:
                d6 d6Var4 = new d6(2, lc3Var, 3);
                d6Var4.c = ((Number) obj).doubleValue();
                return d6Var4;
            case 4:
                d6 d6Var5 = new d6(2, lc3Var, 4);
                d6Var5.c = ((Number) obj).doubleValue();
                return d6Var5;
            case 5:
                d6 d6Var6 = new d6(2, lc3Var, 5);
                d6Var6.c = ((Number) obj).doubleValue();
                return d6Var6;
            case 6:
                d6 d6Var7 = new d6(2, lc3Var, 6);
                d6Var7.c = ((Number) obj).doubleValue();
                return d6Var7;
            case 7:
                d6 d6Var8 = new d6(2, lc3Var, 7);
                d6Var8.c = ((Number) obj).doubleValue();
                return d6Var8;
            case 8:
                d6 d6Var9 = new d6(2, lc3Var, 8);
                d6Var9.c = ((Number) obj).doubleValue();
                return d6Var9;
            default:
                d6 d6Var10 = new d6(2, lc3Var, 9);
                d6Var10.c = ((Number) obj).doubleValue();
                return d6Var10;
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        double dDoubleValue = ((Number) obj).doubleValue();
        kotlin.coroutines.Continuation<Object> lc3Var = (kotlin.coroutines.Continuation<Object>) obj2;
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
            case 7:
                break;
            case 8:
                break;
        }
        return ((d6) create(Double.valueOf(dDoubleValue), lc3Var)).invokeSuspend(kxbVar);
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        af3 af3Var = af3.a;
        double d = this.c;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax, this) == af3Var ? af3Var : kxbVar;
            case 1:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax2 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax2, this) == af3Var ? af3Var : kxbVar;
            case 2:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax3 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax3, this) == af3Var ? af3Var : kxbVar;
            case 3:
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax4 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax4, this) == af3Var ? af3Var : kxbVar;
            case 4:
                int i6 = this.b;
                if (i6 != 0) {
                    if (i6 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax5 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax5, this) == af3Var ? af3Var : kxbVar;
            case 5:
                int i7 = this.b;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax6 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax6, this) == af3Var ? af3Var : kxbVar;
            case 6:
                int i8 = this.b;
                if (i8 != 0) {
                    if (i8 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax7 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax7, this) == af3Var ? af3Var : kxbVar;
            case 7:
                int i9 = this.b;
                if (i9 != 0) {
                    if (i9 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax8 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax8, this) == af3Var ? af3Var : kxbVar;
            case 8:
                int i10 = this.b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax9 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax9, this) == af3Var ? af3Var : kxbVar;
            default:
                int i11 = this.b;
                if (i11 != 0) {
                    if (i11 == 1) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                long jMax10 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return k1f.c(jMax10, this) == af3Var ? af3Var : kxbVar;
        }
    }
}
