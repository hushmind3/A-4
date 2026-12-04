package defpackage;

public final class v7_support {
    public static Enum F(v7 host, long j, boolean z, mc3 mc3Var) {
        f2b f2bVar;
        int i;
        u79 u79Var;
        e2b e2bVar;
        uy uyVar = (uy) host.e;
        t8 t8Var = (t8) host.c;
        if (mc3Var instanceof f2b) {
            f2bVar = (f2b) mc3Var;
            int i2 = f2bVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f2bVar.e = i2 - Integer.MIN_VALUE;
                Object obj = f2bVar.c;
                i = f2bVar.e;
                if (i != 0) {
                    ac5.d(obj);
                    u79 u79Var2 = new u79();
                    try {
                        if (!z) {
                            e2bVar = e2b.a;
                            t8Var.f("store_review.handled_call_at", String.valueOf(j));
                            uyVar.invoke();
                            return e2bVar;
                        }
                        uha uhaVar = new uha(2, u79Var2, this);
                        f2bVar.b = u79Var2;
                        f2bVar.a = j;
                        f2bVar.e = 1;
                        Object H = H(uhaVar, f2bVar);
                        af3 af3Var = af3.a;
                        if (H == af3Var) {
                            return af3Var;
                        }
                        obj = H;
                        u79Var = u79Var2;
                    } catch (CancellationException e) {
                        e = e;
                        u79Var = u79Var2;
                        if (u79Var.a) {
                            t8Var.f("store_review.handled_call_at", String.valueOf(j));
                            uyVar.invoke();
                        }
                        throw e;
                    }
                } else {
                    if (i != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = f2bVar.a;
                    u79Var = f2bVar.b;
                    try {
                        ac5.d(obj);
                    } catch (CancellationException e2) {
                        e = e2;
                        if (u79Var.a) {
                        }
                        throw e;
                    }
                }
                e2bVar = (e2b) obj;
                t8Var.f("store_review.handled_call_at", String.valueOf(j));
                uyVar.invoke();
                return e2bVar;
            }
        }
        f2bVar = new f2b(this, mc3Var);
        Object obj2 = f2bVar.c;
        i = f2bVar.e;
        if (i != 0) {
        }
        e2bVar = (e2b) obj2;
        t8Var.f("store_review.handled_call_at", String.valueOf(j));
        uyVar.invoke();
        return e2bVar;
    }
}
