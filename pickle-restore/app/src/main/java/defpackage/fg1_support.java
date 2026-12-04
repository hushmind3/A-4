package defpackage;

public final class fg1_support {
    public static Object j(fg1 host, gh8 gh8Var, mc3 mc3Var) {
        jh8 jh8Var;
        Object obj;
        int i;
        af3 af3Var;
        gh8 gh8Var2;
        zr7 zr7Var;
        Throwable th;
        zr7 zr7Var2;
        try {
            if (mc3Var instanceof jh8) {
                jh8Var = (jh8) mc3Var;
                int i2 = jh8Var.e;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    jh8Var.e = i2 - Integer.MIN_VALUE;
                    obj = jh8Var.c;
                    i = jh8Var.e;
                    kotlin.coroutines.Continuation<Object> lc3Var = null;
                    af3Var = af3.a;
                    if (i != 0) {
                        ac5.d(obj);
                        if (g(gh8Var)) {
                            return new kh8(true, false);
                        }
                        bs7 bs7Var = (bs7) host.f;
                        jh8Var.a = gh8Var;
                        jh8Var.b = bs7Var;
                        jh8Var.e = 1;
                        if (bs7Var.f(jh8Var) != af3Var) {
                            gh8Var2 = gh8Var;
                            zr7Var = bs7Var;
                        }
                        return af3Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zr7Var2 = jh8Var.b;
                        try {
                            ac5.d(obj);
                            kh8 kh8Var = (kh8) obj;
                            ((bs7) zr7Var2).h(null);
                            return kh8Var;
                        } catch (Throwable th2) {
                            th = th2;
                            ((bs7) zr7Var2).h(null);
                            throw th;
                        }
                    }
                    zr7Var = jh8Var.b;
                    gh8Var2 = jh8Var.a;
                    ac5.d(obj);
                    as3 as3Var = j54.a;
                    mh5 mh5Var = z77.a.f;
                    em6 em6Var = new em6(this, gh8Var2, lc3Var, 17);
                    jh8Var.a = null;
                    jh8Var.b = zr7Var;
                    jh8Var.e = 2;
                    obj = qce.g(mh5Var, em6Var, jh8Var);
                    if (obj != af3Var) {
                        zr7Var2 = zr7Var;
                        kh8 kh8Var2 = (kh8) obj;
                        ((bs7) zr7Var2).h(null);
                        return kh8Var2;
                    }
                    return af3Var;
                }
            }
            as3 as3Var2 = j54.a;
            mh5 mh5Var2 = z77.a.f;
            em6 em6Var2 = new em6(this, gh8Var2, lc3Var, 17);
            jh8Var.a = null;
            jh8Var.b = zr7Var;
            jh8Var.e = 2;
            obj = qce.g(mh5Var2, em6Var2, jh8Var);
            if (obj != af3Var) {
            }
            return af3Var;
        } catch (Throwable th3) {
            zr7 zr7Var3 = zr7Var;
            th = th3;
            zr7Var2 = zr7Var3;
            ((bs7) zr7Var2).h(null);
            throw th;
        }
        jh8Var = new jh8(this, mc3Var);
        obj = jh8Var.c;
        i = jh8Var.e;
        kotlin.coroutines.Continuation<Object> lc3Var2 = null;
        af3Var = af3.a;
        if (i != 0) {
        }
    }
}
