package defpackage;

import java.util.*;

public final class o10_support {
    public static /* synthetic */ Object s(o10 o10Var, String str, String str2, String str3, boolean z, h9b h9bVar, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = null;
        }
        return o10Var.r(str, str4, str3, true, z, h9bVar);
    }

    public static Object r(o10 host, String str, String str2, String str3, boolean z, boolean z2, mc3 mc3Var) {
        d10 d10Var;
        int i;
        boolean z3;
        boolean z4;
        try {
            if (mc3Var instanceof d10) {
                d10Var = (d10) mc3Var;
                int i2 = d10Var.e;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    d10Var.e = i2 - Integer.MIN_VALUE;
                    d10 d10Var2 = d10Var;
                    Object obj = d10Var2.c;
                    i = d10Var2.e;
                    af3 af3Var = af3.a;
                    if (i != 0) {
                        ac5.d(obj);
                        q7 q7Var = host.N;
                        d10Var2.a = z;
                        d10Var2.b = z2;
                        d10Var2.e = 1;
                        obj = q7Var.m(str, str2, str3, z, z2, d10Var2);
                        if (obj == af3Var) {
                            return af3Var;
                        }
                        z3 = z;
                        z4 = z2;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                in3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ac5.d(obj);
                            a93 a93Var = (a93) obj;
                            if (!a93Var.a) {
                                e2f e2fVar = zx5.d;
                                String str4 = a93Var.b;
                                return e2f.n(str4 != null ? str4 : "");
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String str5 = a93Var.c;
                            if (str5 != null) {
                                linkedHashMap.put("connection_id", f86.c(str5));
                            }
                            Integer num = a93Var.d;
                            if (num != null) {
                                linkedHashMap.put("reward", f86.b(new Integer(num.intValue())));
                            }
                            if (linkedHashMap.isEmpty()) {
                                return zx5.e;
                            }
                            e2f e2fVar2 = zx5.d;
                            return e2f.y(linkedHashMap);
                        }
                        z4 = d10Var2.b;
                        z3 = d10Var2.a;
                        ac5.d(obj);
                    }
                    w6 w6Var = (w6) obj;
                    String str6 = w6Var.a;
                    boolean z5 = w6Var.b;
                    d10Var2.a = z3;
                    d10Var2.b = z4;
                    d10Var2.e = 2;
                    obj = host.I0.n(d10Var2, str6, z5);
                }
            }
            if (i != 0) {
            }
            w6 w6Var2 = (w6) obj;
            String str62 = w6Var2.a;
            boolean z52 = w6Var2.b;
            d10Var2.a = z3;
            d10Var2.b = z4;
            d10Var2.e = 2;
            obj = host.I0.n(d10Var2, str62, z52);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            e2f e2fVar3 = zx5.d;
            return e2f.n("");
        }
        d10Var = new d10(this, mc3Var);
        d10 d10Var22 = d10Var;
        Object obj2 = d10Var22.c;
        i = d10Var22.e;
        af3 af3Var2 = af3.a;
    }

    public static Object t(o10 host, String str, mc3 mc3Var) {
        e10 e10Var;
        int i;
        String str2;
        qwa qwaVar;
        kh8 kh8Var;
        boolean z;
        kh8 kh8Var2;
        String str3 = str;
        if (mc3Var instanceof e10) {
            e10Var = (e10) mc3Var;
            int i2 = e10Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e10Var.e = i2 - Integer.MIN_VALUE;
                Object obj = e10Var.c;
                i = e10Var.e;
                qwa qwaVar2 = qwa.AVAILABLE;
                qwa qwaVar3 = qwa.NEEDS_PERMISSION;
                ut7 ut7Var = host.x;
                fg1 fg1Var = host.u;
                af3 af3Var = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    if (x16.d(str3, "location")) {
                        gh8 gh8Var = gh8.d;
                        e10Var.a = str3;
                        e10Var.e = 2;
                        obj = fg1Var.j(gh8Var, e10Var);
                    } else {
                        e04 e04Var = host.w;
                        e04Var.getClass();
                        str3.getClass();
                        pwa pwaVar = (pwa) e04Var.a.get(str3);
                        if (pwaVar == null) {
                            str2 = str3;
                            ut7Var.a(str2, qwaVar3);
                            e2f e2fVar = zx5.d;
                            return e2f.x(qwaVar3 == qwaVar2);
                        }
                        e10Var.a = str3;
                        e10Var.e = 1;
                        obj = pwaVar.c(e10Var);
                        if (obj != af3Var) {
                            str2 = str3;
                            qwaVar = (qwa) obj;
                            if (qwaVar != null) {
                            }
                            ut7Var.a(str2, qwaVar3);
                            e2f e2fVar2 = zx5.d;
                            return e2f.x(qwaVar3 == qwaVar2);
                        }
                    }
                    return af3Var;
                }
                if (i == 1) {
                    str2 = e10Var.a;
                    ac5.d(obj);
                    qwaVar = (qwa) obj;
                    if (qwaVar != null) {
                        qwaVar3 = qwaVar;
                    }
                    ut7Var.a(str2, qwaVar3);
                    e2f e2fVar22 = zx5.d;
                    return e2f.x(qwaVar3 == qwaVar2);
                }
                if (i != 2) {
                    if (i != 3) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kh8Var2 = e10Var.b;
                    ac5.d(obj);
                    z = ((Boolean) obj).booleanValue();
                    kh8Var = kh8Var2;
                    return new zx5(z ? "" : "location", bb7.j(new vb8("prompted", f86.a(Boolean.valueOf(kh8Var.b))), new vb8("level", f86.c(fg1Var.h())), new vb8("precise", f86.a(Boolean.valueOf(nd0.a((Application) fg1Var.a, "android.permission.ACCESS_FINE_LOCATION") == 0)))), z);
                }
                str3 = e10Var.a;
                ac5.d(obj);
                kh8Var = (kh8) obj;
                boolean g = fg1Var.g(gh8.d);
                if (!g) {
                    qwaVar2 = qwaVar3;
                }
                ut7Var.a(str3, qwaVar2);
                if (!g) {
                    z = false;
                    return new zx5(z ? "" : "location", bb7.j(new vb8("prompted", f86.a(Boolean.valueOf(kh8Var.b))), new vb8("level", f86.c(fg1Var.h())), new vb8("precise", f86.a(Boolean.valueOf(nd0.a((Application) fg1Var.a, "android.permission.ACCESS_FINE_LOCATION") == 0)))), z);
                }
                b bVar = host.A;
                bVar.n();
                e10Var.a = null;
                e10Var.b = kh8Var;
                e10Var.e = 3;
                Object d = bVar.d(e10Var);
                if (d != af3Var) {
                    obj = d;
                    kh8Var2 = kh8Var;
                    z = ((Boolean) obj).booleanValue();
                    kh8Var = kh8Var2;
                    return new zx5(z ? "" : "location", bb7.j(new vb8("prompted", f86.a(Boolean.valueOf(kh8Var.b))), new vb8("level", f86.c(fg1Var.h())), new vb8("precise", f86.a(Boolean.valueOf(nd0.a((Application) fg1Var.a, "android.permission.ACCESS_FINE_LOCATION") == 0)))), z);
                }
                return af3Var;
            }
        }
        e10Var = new e10(this, mc3Var);
        Object obj2 = e10Var.c;
        i = e10Var.e;
        qwa qwaVar22 = qwa.AVAILABLE;
        qwa qwaVar32 = qwa.NEEDS_PERMISSION;
        ut7 ut7Var2 = host.x;
        fg1 fg1Var2 = host.u;
        af3 af3Var2 = af3.a;
        if (i != 0) {
        }
    }

    public static void u(o10 host, String str) {
        dl2 i;
        str.getClass();
        if (str.length() == 0 || (i = host.N0.i(str)) == null) {
            return;
        }
        gz1 gz1Var = i.b;
        a82 a82Var = host.r0;
        q92 q92Var = a82Var.d;
        if (q92Var == null) {
            return;
        }
        a82Var.f(str);
        ui2 d = host.O0.d(str);
        j72 j72Var = d != null ? d.a : null;
        if (x16.d(gz1Var.g().b, str)) {
            j72 j72Var2 = j72Var;
            if (j72Var2 != null) {
                gz1Var.t(j72Var2);
                return;
            }
            return;
        }
        String h = a82Var.h();
        gz1Var.s();
        gz1Var.j = q92Var;
        int i2 = 0;
        gz1Var.p(dz1.a(gz1Var.g(), null, str, j72Var, h, null, false, false, null, 0, 0, 0, null, false, false, null, false, null, null, null, null, false, null, 4194289));
        gz1Var.l = 200;
        e72 e72Var = e72.a;
        gz1Var.q(e72Var);
        gz1Var.n();
        gz1Var.m(a82Var.q);
        fm2 fm2Var = (fm2) a82Var.w.get(str);
        gz1Var.l(str, fm2Var != null ? fm2Var.h : false);
        g02 g02Var = i.c;
        wn2 wn2Var = (wn2) a82Var.v.get(str);
        g02Var.i();
        g02Var.c = q92Var;
        g02Var.d = wn2Var;
        g02Var.a.k(null, a02.a(g02Var.e(), 0, false, null, null, str, 15));
        if (wn2Var != null) {
            wn2Var.l = new b1(g02Var, 25);
        }
        g02Var.e = q92Var.t(new zk7((String) null, rdb.a), e72Var, new ty(str, 21), new yz1(g02Var, i2));
        g02Var.f = q92Var.t(new zk7(str, g40.T(new String[]{"messages", "profiles"})), e72Var, new c82(q92Var, str, 3), new yz1(g02Var, 1));
        if (g02Var.i) {
            g02Var.h();
        }
        by8.q((era) i.f, 1);
    }

    public static Object y(o10 host, String str, Map map, mc3 mc3Var) {
        k10 k10Var;
        int i;
        Object f;
        m7a m7aVar;
        if (mc3Var instanceof k10) {
            k10Var = (k10) mc3Var;
            int i2 = k10Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k10Var.c = i2 - Integer.MIN_VALUE;
                Object obj = k10Var.a;
                i = k10Var.c;
                if (i != 0) {
                    ac5.d(obj);
                    k10Var.c = 1;
                    c7a c7aVar = host.q0;
                    c7aVar.getClass();
                    if (c7a.v.contains(str)) {
                        Log.e("SecureExecutor", "secure_run " + str + " refused: native_only");
                        f = new k7a("native_only", "procedure is native-only");
                    } else {
                        f = c7aVar.f(str, map, k10Var);
                    }
                    obj = f;
                    af3 af3Var = af3.a;
                    if (obj == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                m7aVar = (m7a) obj;
                if (!(m7aVar instanceof l7a)) {
                    e2f e2fVar = zx5.d;
                    return e2f.y(((l7a) m7aVar).a);
                }
                if (m7aVar instanceof k7a) {
                    e2f e2fVar2 = zx5.d;
                    return e2f.n(((k7a) m7aVar).a);
                }
                d21.g();
                return null;
            }
        }
        k10Var = new k10(this, mc3Var);
        Object obj2 = k10Var.a;
        i = k10Var.c;
        if (i != 0) {
        }
        m7aVar = (m7a) obj2;
        if (!(m7aVar instanceof l7a)) {
        }
    }
}
