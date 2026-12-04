package defpackage;

import java.util.*;

public final class jva_support {
    public static Object J(jva host, LinkedHashSet linkedHashSet, int i, mc3 mc3Var) {
        fva fvaVar;
        int i2;
        int i3;
        gua guaVar;
        int i4;
        int i5;
        q92 q92Var;
        int i6;
        int i7;
        qva qvaVar;
        int i8;
        Set linkedHashSet2;
        qva qvaVar2;
        q92 q92Var2;
        Set set;
        Set set2;
        int i9;
        tsa tsaVar;
        Set set3;
        tsa tsaVar2;
        rva rvaVar;
        List list;
        int i10;
        Map map;
        rva rvaVar2;
        vb8 vb8Var;
        qva qvaVar3;
        Set set4;
        int i11;
        Map map2;
        Set set5;
        qva qvaVar4;
        rva rvaVar3;
        ee9 ee9Var;
        LinkedHashSet f;
        kotlinx.coroutines.Job wzaVar;
        Map map3;
        Map map4;
        LinkedHashSet linkedHashSet3 = linkedHashSet;
        try {
            try {
                if (mc3Var instanceof fva) {
                    fvaVar = (fva) mc3Var;
                    int i12 = fvaVar.Z;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        fvaVar.Z = i12 - Integer.MIN_VALUE;
                        Object obj = fvaVar.X;
                        i2 = fvaVar.Z;
                        ra6[] ra6VarArr = jva.b0;
                        int i13 = 4;
                        kxb kxbVar = kxb.a;
                        kotlin.coroutines.Continuation<Object> lc3Var = null;
                        af3 af3Var = af3.a;
                        if (i2 != 0) {
                            i3 = 3;
                            ac5.d(obj);
                            q92 q92Var3 = host.L;
                            if (q92Var3 != null && (guaVar = host.f) != null) {
                                host.S(true);
                                try {
                                    i4 = host.I;
                                    try {
                                        fvaVar.a = linkedHashSet3;
                                        fvaVar.b = q92Var3;
                                        i5 = i;
                                    } catch (CancellationException e) {
                                        throw e;
                                    } catch (Exception unused) {
                                        i5 = i;
                                    }
                                    try {
                                        fvaVar.f = i5;
                                        fvaVar.g = i4;
                                        fvaVar.Z = 1;
                                        Object e2 = zye.e(new aua(null, guaVar, linkedHashSet3), fvaVar);
                                        if (e2 != af3Var) {
                                            q92Var = q92Var3;
                                            obj = e2;
                                            i6 = i5;
                                        }
                                        return af3Var;
                                    } catch (CancellationException e3) {
                                        throw e3;
                                    } catch (Exception unused2) {
                                        i7 = host.R;
                                        if (i7 != i5) {
                                        }
                                        return kxbVar;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    i13 = i;
                                    i2 = i13;
                                    if (host.R == i2) {
                                    }
                                    throw th;
                                }
                            }
                            return kxbVar;
                        }
                        if (i2 == 1) {
                            i3 = 3;
                            int i14 = fvaVar.g;
                            i6 = fvaVar.f;
                            q92 q92Var4 = fvaVar.b;
                            Set set6 = fvaVar.a;
                            try {
                                try {
                                    ac5.d(obj);
                                    q92Var = q92Var4;
                                    i4 = i14;
                                    linkedHashSet3 = set6;
                                } catch (Exception unused3) {
                                    linkedHashSet3 = set6;
                                    i5 = i6;
                                    i7 = host.R;
                                    if (i7 != i5) {
                                    }
                                    return kxbVar;
                                }
                            } catch (CancellationException e4) {
                                throw e4;
                            }
                        } else if (i2 == 2) {
                            i9 = fvaVar.g;
                            i6 = fvaVar.f;
                            tsaVar2 = (tsa) fvaVar.e;
                            linkedHashSet2 = fvaVar.d;
                            qvaVar = fvaVar.c;
                            i3 = 3;
                            q92Var = fvaVar.b;
                            set3 = fvaVar.a;
                            ac5.d(obj);
                            Object obj2 = ((ee9) obj).a;
                            xce.h(fvaVar.getContext());
                            i10 = host.R;
                            if (i10 == i6) {
                                if (i10 == i6) {
                                    host.S(false);
                                    return kxbVar;
                                }
                                return kxbVar;
                            }
                            Map map5 = host.l;
                            tm2 tm2Var = tm2.c;
                            ArrayList arrayList = tsaVar2.a;
                            map5.getClass();
                            if (map5.isEmpty()) {
                                map = Collections.singletonMap(tm2Var, arrayList);
                                map.getClass();
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap(map5);
                                linkedHashMap.put(tm2Var, arrayList);
                                map = linkedHashMap;
                            }
                            host.P(map);
                            host.F.N(Boolean.TRUE, ra6VarArr[13]);
                            host.q.N(Boolean.valueOf(tsaVar2.c), ra6VarArr[2]);
                            host.r.N(tsaVar2.b, ra6VarArr[i3]);
                            q92 q92Var5 = q92Var;
                            set = linkedHashSet2;
                            set2 = set3;
                            qvaVar2 = qvaVar;
                            q92Var2 = q92Var5;
                            rvaVar = rva.d;
                            if (set2.contains(rvaVar)) {
                                ee9 ee9Var2 = qvaVar2.b;
                                if (ee9Var2 != null) {
                                    Object obj3 = ee9Var2.a;
                                    if (obj3 instanceof ce9) {
                                        obj3 = null;
                                    }
                                    list = (List) obj3;
                                } else {
                                    list = null;
                                }
                                if (list != null) {
                                    ea eaVar = new ea(q92Var2, list, null, 22);
                                    fvaVar.a = set2;
                                    fvaVar.b = q92Var2;
                                    fvaVar.c = qvaVar2;
                                    fvaVar.d = set;
                                    fvaVar.e = list;
                                    fvaVar.f = i6;
                                    fvaVar.g = i9;
                                    fvaVar.Z = i3;
                                    if (host.c(eaVar, fvaVar) == af3Var) {
                                        return af3Var;
                                    }
                                    xce.h(fvaVar.getContext());
                                    i11 = host.R;
                                    if (i11 != i6) {
                                    }
                                } else {
                                    set.add(rvaVar);
                                }
                            }
                            rvaVar2 = rva.g;
                            if (set2.contains(rvaVar2)) {
                            }
                            rvaVar3 = rva.e;
                            if (set2.contains(rvaVar3)) {
                            }
                            ee9Var = qvaVar2.d;
                            if (ee9Var != null) {
                            }
                            f = pia.f(pia.e(host.Q, set2), set);
                            host.Q = f;
                            if (f.isEmpty()) {
                            }
                        } else if (i2 == 3) {
                            i9 = fvaVar.g;
                            i6 = fvaVar.f;
                            list = (List) fvaVar.e;
                            set = fvaVar.d;
                            qvaVar2 = fvaVar.c;
                            q92Var2 = fvaVar.b;
                            set2 = fvaVar.a;
                            ac5.d(obj);
                            Object obj4 = ((ee9) obj).a;
                            xce.h(fvaVar.getContext());
                            i11 = host.R;
                            if (i11 != i6) {
                                Map map6 = host.l;
                                tm2 tm2Var2 = tm2.f;
                                map6.getClass();
                                if (map6.isEmpty()) {
                                    map2 = Collections.singletonMap(tm2Var2, list);
                                    map2.getClass();
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map6);
                                    linkedHashMap2.put(tm2Var2, list);
                                    map2 = linkedHashMap2;
                                }
                                host.P(map2);
                                rvaVar2 = rva.g;
                                if (set2.contains(rvaVar2)) {
                                    ee9 ee9Var3 = qvaVar2.e;
                                    if (ee9Var3 != null) {
                                        Object obj5 = ee9Var3.a;
                                        if (obj5 instanceof ce9) {
                                            obj5 = null;
                                        }
                                        vb8Var = (vb8) obj5;
                                    } else {
                                        vb8Var = null;
                                    }
                                    if (vb8Var != null) {
                                        gva gvaVar = new gva(q92Var2, vb8Var, null, 0);
                                        fvaVar.a = set2;
                                        fvaVar.b = q92Var2;
                                        fvaVar.c = qvaVar2;
                                        fvaVar.d = set;
                                        fvaVar.e = vb8Var;
                                        fvaVar.f = i6;
                                        fvaVar.g = i9;
                                        fvaVar.Z = 4;
                                        if (host.c(gvaVar, fvaVar) == af3Var) {
                                            return af3Var;
                                        }
                                        qvaVar3 = qvaVar2;
                                        set4 = set2;
                                        set5 = set;
                                        qvaVar4 = qvaVar3;
                                        gva gvaVar2 = new gva(q92Var2, vb8Var, null, 1);
                                        fvaVar.a = set4;
                                        fvaVar.b = null;
                                        fvaVar.c = qvaVar4;
                                        fvaVar.d = set5;
                                        fvaVar.e = vb8Var;
                                        fvaVar.f = i6;
                                        fvaVar.g = i9;
                                        fvaVar.Z = 5;
                                    } else {
                                        set.add(rvaVar2);
                                    }
                                }
                                rvaVar3 = rva.e;
                                if (set2.contains(rvaVar3)) {
                                }
                                ee9Var = qvaVar2.d;
                                if (ee9Var != null) {
                                }
                                f = pia.f(pia.e(host.Q, set2), set);
                                host.Q = f;
                                if (f.isEmpty()) {
                                }
                            }
                        } else if (i2 == 4) {
                            i9 = fvaVar.g;
                            i6 = fvaVar.f;
                            vb8 vb8Var2 = (vb8) fvaVar.e;
                            set = fvaVar.d;
                            qva qvaVar5 = fvaVar.c;
                            q92Var2 = fvaVar.b;
                            Set set7 = fvaVar.a;
                            ac5.d(obj);
                            Object obj6 = ((ee9) obj).a;
                            qvaVar3 = qvaVar5;
                            set4 = set7;
                            vb8Var = vb8Var2;
                            set5 = set;
                            qvaVar4 = qvaVar3;
                            gva gvaVar22 = new gva(q92Var2, vb8Var, null, 1);
                            fvaVar.a = set4;
                            fvaVar.b = null;
                            fvaVar.c = qvaVar4;
                            fvaVar.d = set5;
                            fvaVar.e = vb8Var;
                            fvaVar.f = i6;
                            fvaVar.g = i9;
                            fvaVar.Z = 5;
                        } else {
                            if (i2 != 5) {
                                in3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i9 = fvaVar.g;
                            i6 = fvaVar.f;
                            vb8Var = (vb8) fvaVar.e;
                            set5 = fvaVar.d;
                            qvaVar4 = fvaVar.c;
                            set4 = fvaVar.a;
                            ac5.d(obj);
                            Object obj7 = ((ee9) obj).a;
                            xce.h(fvaVar.getContext());
                            int i15 = host.R;
                            if (i15 != i6) {
                                if (i15 == i6) {
                                    host.S(false);
                                    return kxbVar;
                                }
                                return kxbVar;
                            }
                            Map map7 = host.l;
                            tm2 tm2Var3 = tm2.d;
                            Object obj8 = vb8Var.a;
                            map7.getClass();
                            if (map7.isEmpty()) {
                                map3 = Collections.singletonMap(tm2Var3, obj8);
                                map3.getClass();
                            } else {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap(map7);
                                linkedHashMap3.put(tm2Var3, obj8);
                                map3 = linkedHashMap3;
                            }
                            tm2 tm2Var4 = tm2.e;
                            Object obj9 = vb8Var.b;
                            if (map3.isEmpty()) {
                                map4 = Collections.singletonMap(tm2Var4, obj9);
                                map4.getClass();
                            } else {
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap(map3);
                                linkedHashMap4.put(tm2Var4, obj9);
                                map4 = linkedHashMap4;
                            }
                            host.P(map4);
                            qva qvaVar6 = qvaVar4;
                            set = set5;
                            set2 = set4;
                            qvaVar2 = qvaVar6;
                            rvaVar3 = rva.e;
                            if (set2.contains(rvaVar3)) {
                                ee9 ee9Var4 = qvaVar2.c;
                                kr9 kr9Var = host.p;
                                if (ee9Var4 != null) {
                                    Object obj10 = ee9Var4.a;
                                    if (!(obj10 instanceof ce9)) {
                                        ac5.d(obj10);
                                        kr9Var.N((jua) obj10, ra6VarArr[1]);
                                    }
                                }
                                Throwable a = ee9Var4 != null ? ee9.a(ee9Var4.a) : null;
                                if ((a instanceof AccountApiRequestError) && x16.d(((AccountApiRequestError) a).a, "onboarding_required")) {
                                    kr9Var.N(null, ra6VarArr[1]);
                                } else {
                                    set.add(rvaVar3);
                                }
                            }
                            ee9Var = qvaVar2.d;
                            if (ee9Var != null) {
                                Object obj11 = ee9Var.a;
                                if (obj11 instanceof ce9) {
                                    obj11 = null;
                                }
                                Integer num = (Integer) obj11;
                                if (num != null) {
                                    int intValue = num.intValue();
                                    if (!host.J && host.K <= 0 && i9 == host.I) {
                                        host.H.N(Integer.valueOf(intValue), ra6VarArr[15]);
                                    }
                                }
                            }
                            f = pia.f(pia.e(host.Q, set2), set);
                            host.Q = f;
                            if (f.isEmpty()) {
                                b();
                            } else {
                                host.S = 0;
                                kotlinx.coroutines.Job wzaVar2 = host.T;
                                if (wzaVar2 != null) {
                                    wzaVar = null;
                                    wzaVar2.cancel(null);
                                } else {
                                    wzaVar = null;
                                }
                                host.T = wzaVar;
                                for (String str : zs2.o0(host.n.keySet())) {
                                    if (!host.C.contains(str)) {
                                        host.Q(bb7.k(str, host.n));
                                        X(str);
                                    }
                                }
                            }
                        }
                        qvaVar = (qva) obj;
                        xce.h(fvaVar.getContext());
                        i8 = host.R;
                        if (i8 == i6) {
                            if (i8 == i6) {
                                host.S(false);
                                return kxbVar;
                            }
                            return kxbVar;
                        }
                        linkedHashSet2 = new LinkedHashSet();
                        rva rvaVar4 = rva.c;
                        if (linkedHashSet3.contains(rvaVar4)) {
                            ee9 ee9Var5 = qvaVar.a;
                            if (ee9Var5 != null) {
                                Object obj12 = ee9Var5.a;
                                if (obj12 instanceof ce9) {
                                    obj12 = null;
                                }
                                tsaVar = (tsa) obj12;
                            } else {
                                tsaVar = null;
                            }
                            if (tsaVar != null) {
                                ea eaVar2 = new ea(q92Var, tsaVar, lc3Var, 21);
                                fvaVar.a = linkedHashSet3;
                                fvaVar.b = q92Var;
                                fvaVar.c = qvaVar;
                                fvaVar.d = linkedHashSet2;
                                fvaVar.e = tsaVar;
                                fvaVar.f = i6;
                                fvaVar.g = i4;
                                fvaVar.Z = 2;
                                if (host.c(eaVar2, fvaVar) == af3Var) {
                                    return af3Var;
                                }
                                tsa tsaVar3 = tsaVar;
                                set3 = linkedHashSet3;
                                i9 = i4;
                                tsaVar2 = tsaVar3;
                                xce.h(fvaVar.getContext());
                                i10 = host.R;
                                if (i10 == i6) {
                                }
                            } else {
                                linkedHashSet2.add(rvaVar4);
                            }
                        }
                        qvaVar2 = qvaVar;
                        q92Var2 = q92Var;
                        set = linkedHashSet2;
                        set2 = linkedHashSet3;
                        i9 = i4;
                        rvaVar = rva.d;
                        if (set2.contains(rvaVar)) {
                        }
                        rvaVar2 = rva.g;
                        if (set2.contains(rvaVar2)) {
                        }
                        rvaVar3 = rva.e;
                        if (set2.contains(rvaVar3)) {
                        }
                        ee9Var = qvaVar2.d;
                        if (ee9Var != null) {
                        }
                        f = pia.f(pia.e(host.Q, set2), set);
                        host.Q = f;
                        if (f.isEmpty()) {
                        }
                    }
                }
                if (i2 != 0) {
                }
                qvaVar = (qva) obj;
                xce.h(fvaVar.getContext());
                i8 = host.R;
                if (i8 == i6) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (host.R == i2) {
                host.S(false);
            }
            throw th;
        }
        fvaVar = new fva(host, mc3Var);
        Object obj13 = fvaVar.X;
        i2 = fvaVar.Z;
        ra6[] ra6VarArr2 = jva.b0;
        int i132 = 4;
        kxb kxbVar2 = kxb.a;
        kotlin.coroutines.Continuation<Object> lc3Var2 = null;
        af3 af3Var2 = af3.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (r11.A(r8, r9, r10, r0) == r6) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */

}
