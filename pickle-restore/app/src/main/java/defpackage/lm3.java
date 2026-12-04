package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lm3 {
    public final /* synthetic */ zr7 a;
    public final /* synthetic */ u79 b;
    public final /* synthetic */ z79 c;
    public final /* synthetic */ an3 d;

    public lm3(zr7 zr7Var, u79 u79Var, z79 z79Var, an3 an3Var) {
        this.a = zr7Var;
        this.b = u79Var;
        this.c = z79Var;
        this.d = an3Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00aa, B:37:0x00b2), top: B:53:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(vr vrVar, mc3 mc3Var) throws Throwable {
        km3 km3Var;
        u79 u79Var;
        z79 z79Var;
        an3 an3Var;
        bs7 bs7Var;
        zr7 zr7Var;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var;
        zr7 zr7Var2;
        zr7 zr7Var3;
        z79 z79Var2;
        Object obj;
        zr7 zr7Var4;
        if (mc3Var instanceof km3) {
            km3Var = (km3) mc3Var;
            int i = km3Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                km3Var.X = i - Integer.MIN_VALUE;
            } else {
                km3Var = new km3(this, mc3Var);
            }
        } else {
            km3Var = new km3(this, mc3Var);
        }
        Object obj2 = km3Var.f;
        int i2 = km3Var.X;
        af3 af3Var = af3.a;
        try {
            if (i2 == 0) {
                ac5.d(obj2);
                km3Var.a = vrVar;
                zr7 zr7Var5 = this.a;
                km3Var.b = zr7Var5;
                u79Var = this.b;
                km3Var.c = u79Var;
                z79Var = this.c;
                km3Var.d = z79Var;
                an3Var = this.d;
                km3Var.e = an3Var;
                km3Var.X = 1;
                bs7Var = (bs7) zr7Var5;
                if (bs7Var.f(km3Var) != af3Var) {
                }
                q75Var = vrVar;
                zr7Var = bs7Var;
                return af3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = km3Var.c;
                    z79Var2 = (z79) km3Var.b;
                    zr7Var2 = (zr7) km3Var.a;
                    try {
                        ac5.d(obj2);
                        zr7Var4 = zr7Var2;
                        z79Var2.a = obj;
                        zr7Var2 = zr7Var4;
                        Object obj3 = z79Var2.a;
                        ((bs7) zr7Var2).h(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        ((bs7) zr7Var2).h(null);
                        throw th;
                    }
                }
                an3Var = (an3) km3Var.c;
                z79Var2 = (z79) km3Var.b;
                zr7Var3 = (zr7) km3Var.a;
                try {
                    ac5.d(obj2);
                    zr7Var3 = zr7Var3;
                    if (!x16.d(obj2, z79Var2.a)) {
                        km3Var.a = zr7Var3;
                        km3Var.b = z79Var2;
                        km3Var.c = obj2;
                        km3Var.X = 3;
                        if (an3Var.h(obj2, false, km3Var) != af3Var) {
                            obj = obj2;
                            zr7Var4 = zr7Var3;
                            z79Var2.a = obj;
                            zr7Var2 = zr7Var4;
                        }
                        q75Var = vrVar;
                        zr7Var = bs7Var;
                        return af3Var;
                    }
                    zr7Var2 = zr7Var3;
                    Object obj4 = z79Var2.a;
                    ((bs7) zr7Var2).h(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    zr7Var2 = zr7Var3;
                    ((bs7) zr7Var2).h(null);
                    throw th;
                }
            }
            an3Var = km3Var.e;
            z79 z79Var3 = km3Var.d;
            u79Var = (u79) km3Var.c;
            zr7 zr7Var6 = (zr7) km3Var.b;
            kotlin.jvm.functions.Function2<Object, Object, Object> q75Var2 = (kotlin.jvm.functions.Function2<Object, Object, Object>) km3Var.a;
            ac5.d(obj2);
            z79Var = z79Var3;
            q75Var = q75Var2;
            zr7Var = zr7Var6;
            q75Var = vrVar;
            zr7Var = bs7Var;
            if (u79Var.a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = z79Var.a;
            km3Var.a = zr7Var;
            km3Var.b = z79Var;
            km3Var.c = an3Var;
            km3Var.d = null;
            km3Var.e = null;
            km3Var.X = 2;
            Object objInvoke = q75Var.invoke(obj5, km3Var);
            if (objInvoke != af3Var) {
                zr7Var3 = zr7Var;
                obj2 = objInvoke;
                z79Var2 = z79Var;
                if (!x16.d(obj2, z79Var2.a)) {
                    km3Var.a = zr7Var3;
                    km3Var.b = z79Var2;
                    km3Var.c = obj2;
                    km3Var.X = 3;
                    if (an3Var.h(obj2, false, km3Var) != af3Var) {
                        obj = obj2;
                        zr7Var4 = zr7Var3;
                        z79Var2.a = obj;
                        zr7Var2 = zr7Var4;
                    }
                } else {
                    zr7Var2 = zr7Var3;
                }
                Object obj6 = z79Var2.a;
                ((bs7) zr7Var2).h(null);
                return obj6;
            }
            q75Var = vrVar;
            zr7Var = bs7Var;
            return af3Var;
        } catch (Throwable th3) {
            th = th3;
            zr7Var2 = zr7Var;
            ((bs7) zr7Var2).h(null);
            throw th;
        }
    }
}
