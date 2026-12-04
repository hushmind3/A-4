package defpackage;

import java.io.Serializable;

public final class ys6_support {
    public static Object m(ys6 host, gua guaVar, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, sy syVar, mc3 mc3Var) {
        qua quaVar;
        int i;
        gua guaVar2;
        String str;
        Object obj;
        Function1 function1;
        ArrayList arrayList;
        Iterator it;
        int size;
        int i2;
        gua guaVar3;
        String str2;
        ArrayList arrayList2;
        List list;
        List list2;
        Function1 function12;
        int i3;
        try {
            try {
                if (mc3Var instanceof qua) {
                    quaVar = (qua) mc3Var;
                    int i4 = quaVar.Z;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        quaVar.Z = i4 - Integer.MIN_VALUE;
                        Object obj2 = quaVar.X;
                        i = quaVar.Z;
                        Object obj3 = af3.a;
                        if (i != 0) {
                            ac5.d(obj2);
                            String h = h();
                            guaVar2 = guaVar;
                            quaVar.a = guaVar2;
                            quaVar.b = syVar;
                            quaVar.c = h;
                            quaVar.Z = 1;
                            Object invoke = q75Var.invoke(h, quaVar);
                            if (invoke == obj3) {
                                return obj3;
                            }
                            str = h;
                            obj = invoke;
                            function1 = syVar;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        ac5.d(obj2);
                                        return obj2;
                                    }
                                    in3.j("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                i3 = quaVar.g;
                                ArrayList arrayList3 = quaVar.f;
                                list = quaVar.e;
                                list2 = quaVar.d;
                                String str3 = quaVar.c;
                                function12 = quaVar.b;
                                guaVar3 = quaVar.a;
                                try {
                                    ac5.d(obj2);
                                    arrayList3.addAll((List) obj2);
                                    i3 += 1000;
                                    str2 = str3;
                                    arrayList2 = arrayList3;
                                    if (i3 >= list.size()) {
                                        xce.h(quaVar.getContext());
                                        List subList = list.subList(i3, Math.min(i3 + 1000, list.size()));
                                        quaVar.a = guaVar3;
                                        quaVar.b = function12;
                                        quaVar.c = str2;
                                        quaVar.d = list2;
                                        quaVar.e = list;
                                        quaVar.f = arrayList2;
                                        quaVar.g = i3;
                                        quaVar.Z = 2;
                                        Object q = guaVar3.q(quaVar, str2, subList);
                                        if (q != obj3) {
                                            ArrayList arrayList4 = arrayList2;
                                            str3 = str2;
                                            obj2 = q;
                                            arrayList3 = arrayList4;
                                            arrayList3.addAll((List) obj2);
                                            i3 += 1000;
                                            str2 = str3;
                                            arrayList2 = arrayList3;
                                            if (i3 >= list.size()) {
                                                as3 as3Var = j54.a;
                                                p39 p39Var = new p39(list2, arrayList2, function12, null, 4);
                                                quaVar.a = null;
                                                quaVar.b = null;
                                                quaVar.c = null;
                                                quaVar.d = null;
                                                quaVar.e = null;
                                                quaVar.f = null;
                                                quaVar.g = i3;
                                                quaVar.Z = 3;
                                                Object g = qce.g(as3Var, p39Var, quaVar);
                                                if (g != obj3) {
                                                    return g;
                                                }
                                            }
                                        }
                                    }
                                    return obj3;
                                } catch (CancellationException e) {
                                    throw e;
                                }
                            }
                            String str4 = quaVar.c;
                            function1 = quaVar.b;
                            gua guaVar4 = quaVar.a;
                            ac5.d(obj2);
                            obj = obj2;
                            guaVar2 = guaVar4;
                            str = str4;
                        }
                        List list3 = (List) obj;
                        list3.getClass();
                        HashSet hashSet = new HashSet();
                        arrayList = new ArrayList();
                        it = list3.iterator();
                        while (true) {
                            int i5 = 0;
                            if (it.hasNext()) {
                                break;
                            }
                            ArrayList arrayList5 = ((fsa) it.next()).c;
                            ArrayList arrayList6 = new ArrayList(at2.e(arrayList5, 10));
                            int size2 = arrayList5.size();
                            while (i5 < size2) {
                                Object obj4 = arrayList5.get(i5);
                                i5++;
                                arrayList6.add(((ksa) obj4).a);
                            }
                            et2.v(arrayList, arrayList6);
                        }
                        ArrayList arrayList7 = new ArrayList();
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            if (hashSet.add((String) obj5)) {
                                arrayList7.add(obj5);
                            }
                        }
                        guaVar3 = guaVar2;
                        str2 = str;
                        arrayList2 = new ArrayList();
                        list = arrayList7;
                        list2 = list3;
                        function12 = function1;
                        i3 = 0;
                        if (i3 >= list.size()) {
                        }
                        return obj3;
                    }
                }
                if (i != 0) {
                }
                List list32 = (List) obj;
                list32.getClass();
                HashSet hashSet2 = new HashSet();
                arrayList = new ArrayList();
                it = list32.iterator();
                while (true) {
                    int i52 = 0;
                    if (it.hasNext()) {
                    }
                    et2.v(arrayList, arrayList6);
                }
                ArrayList arrayList72 = new ArrayList();
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                }
                guaVar3 = guaVar2;
                str2 = str;
                arrayList2 = new ArrayList();
                list = arrayList72;
                list2 = list32;
                function12 = function1;
                i3 = 0;
                if (i3 >= list.size()) {
                }
                return obj3;
            } catch (Exception unused) {
                return null;
            }
        } catch (CancellationException e2) {
            throw e2;
        }
        quaVar = new qua(this, mc3Var);
        Object obj22 = quaVar.X;
        i = quaVar.Z;
        Object obj32 = af3.a;
    }

    public static Serializable n(ys6 host, gua guaVar, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, sy syVar, mc3 mc3Var) {
        rua ruaVar;
        int i;
        String str;
        af3 af3Var;
        String h;
        gua guaVar2;
        Function1 function1;
        Object g;
        List list;
        Function1 function12;
        gua guaVar3;
        int d;
        LinkedHashMap linkedHashMap;
        Function1 function13;
        HashSet hashSet;
        List list2;
        Iterator it;
        String str2;
        Map map;
        List b2;
        Iterator it2;
        Double c2;
        boolean r15;
        try {
            if (mc3Var instanceof rua) {
                ruaVar = (rua) mc3Var;
                int i2 = ruaVar.Z;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ruaVar.Z = i2 - Integer.MIN_VALUE;
                    Object obj = ruaVar.X;
                    i = ruaVar.Z;
                    str = "error";
                    int i3 = 3;
                    double d2 = 0.0d;
                    String str3 = null;
                    r15 = false;
                    boolean r152 = false;
                    boolean r153 = false;
                    boolean r154 = false;
                    af3Var = af3.a;
                    if (i != 0) {
                        ac5.d(obj);
                        h = h();
                        ruaVar.a = guaVar;
                        ruaVar.b = syVar;
                        ruaVar.c = h;
                        ruaVar.Z = 1;
                        Object invoke = q75Var.invoke(h, ruaVar);
                        if (invoke != af3Var) {
                            guaVar2 = guaVar;
                            obj = invoke;
                            function1 = syVar;
                        }
                        return af3Var;
                    }
                    if (i == 1) {
                        h = ruaVar.c;
                        function1 = ruaVar.b;
                        guaVar2 = ruaVar.a;
                        ac5.d(obj);
                    } else if (i == 2) {
                        list = ruaVar.d;
                        function12 = ruaVar.b;
                        guaVar3 = ruaVar.a;
                        ac5.d(obj);
                        List list3 = (List) obj;
                        List list4 = jva.k0;
                        d = cb7.d(at2.e(list4, 10));
                        if (d < 16) {
                            d = 16;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(d);
                        for (Object obj2 : list4) {
                            linkedHashMap2.put(obj2, new Double(0.0d));
                        }
                        linkedHashMap = new LinkedHashMap(linkedHashMap2);
                        function13 = function12;
                        hashSet = new HashSet();
                        list2 = list;
                        it = list3.iterator();
                        if (!it.hasNext()) {
                        }
                    } else {
                        if (i != 3) {
                            if (i != 4) {
                                in3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            map = ruaVar.e;
                            ac5.d(obj);
                            msa msaVar = (msa) obj;
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(cb7.d(map.size()));
                            for (Map.Entry entry : map.entrySet()) {
                                linkedHashMap3.put(entry.getKey(), new s96(((Number) entry.getValue()).doubleValue()));
                            }
                            return new vb8(new kcb("ok", str3, linkedHashMap3, 6), msaVar);
                        }
                        it = ruaVar.g;
                        HashSet hashSet2 = ruaVar.f;
                        Map map2 = ruaVar.e;
                        list2 = ruaVar.d;
                        Function1 function14 = ruaVar.b;
                        gua guaVar4 = ruaVar.a;
                        try {
                            ac5.d(obj);
                            linkedHashMap = map2;
                            guaVar3 = guaVar4;
                            function13 = function14;
                            hashSet = hashSet2;
                            Map map3 = (Map) obj;
                            for (String str4 : jva.k0) {
                                Double d3 = (Double) linkedHashMap.get(str4);
                                double doubleValue = d3 != null ? d3.doubleValue() : d2;
                                v96 v96Var = (v96) map3.get(str4);
                                linkedHashMap.put(str4, new Double(doubleValue + ((v96Var == null || (c2 = v96Var.c()) == null) ? d2 : c2.doubleValue())));
                                d2 = 0.0d;
                            }
                            v96 v96Var2 = (v96) map3.get("linked_entry_ids");
                            if (v96Var2 != null && (b2 = v96Var2.b()) != null) {
                                it2 = b2.iterator();
                                while (it2.hasNext()) {
                                    String e = ((v96) it2.next()).e();
                                    if (e != null) {
                                        hashSet.add(e);
                                    }
                                }
                            }
                            i3 = 3;
                            d2 = 0.0d;
                            if (!it.hasNext()) {
                                byte[] bArr = (byte[]) it.next();
                                xce.h(ruaVar.getContext());
                                ruaVar.a = guaVar3;
                                ruaVar.b = function13;
                                ruaVar.c = null;
                                ruaVar.d = list2;
                                ruaVar.e = linkedHashMap;
                                ruaVar.f = hashSet;
                                ruaVar.g = it;
                                ruaVar.Z = i3;
                                obj = guaVar3.C(bArr, ruaVar);
                                if (obj == af3Var) {
                                    return af3Var;
                                }
                                Map map32 = (Map) obj;
                                while (r7.hasNext()) {
                                }
                                v96 v96Var22 = (v96) map32.get("linked_entry_ids");
                                if (v96Var22 != null) {
                                    it2 = b2.iterator();
                                    while (it2.hasNext()) {
                                    }
                                }
                                i3 = 3;
                                d2 = 0.0d;
                                if (!it.hasNext()) {
                                    as3 as3Var = j54.a;
                                    p39 p39Var = new p39(list2, hashSet, function13, r154 == true ? 1 : 0, 5);
                                    ruaVar.a = null;
                                    ruaVar.b = null;
                                    ruaVar.c = null;
                                    ruaVar.d = null;
                                    ruaVar.e = linkedHashMap;
                                    ruaVar.f = null;
                                    ruaVar.g = null;
                                    ruaVar.Z = 4;
                                    obj = qce.g(as3Var, p39Var, ruaVar);
                                    if (obj == af3Var) {
                                        return af3Var;
                                    }
                                    map = linkedHashMap;
                                    msa msaVar2 = (msa) obj;
                                    LinkedHashMap linkedHashMap32 = new LinkedHashMap(cb7.d(map.size()));
                                    while (r1.hasNext()) {
                                    }
                                    return new vb8(new kcb("ok", str3, linkedHashMap32, 6), msaVar2);
                                }
                            }
                        } catch (CancellationException e2) {
                            throw e2;
                        } catch (Exception e3) {
                            AccountApiRequestError accountApiRequestError = e3 instanceof AccountApiRequestError ? (AccountApiRequestError) e3 : null;
                            if (accountApiRequestError == null || (str2 = accountApiRequestError.a) == null) {
                                str2 = "transport";
                            }
                            return new vb8(new kcb(str, str2, (Map) (r153 == true ? 1 : 0), 12), null);
                        }
                    }
                    List list5 = (List) obj;
                    as3 as3Var2 = j54.a;
                    aw3 aw3Var = new aw3(list5, h, r152 == true ? 1 : 0, 28);
                    ruaVar.a = guaVar2;
                    ruaVar.b = function1;
                    ruaVar.c = null;
                    ruaVar.d = list5;
                    ruaVar.Z = 2;
                    g = qce.g(as3Var2, aw3Var, ruaVar);
                    if (g != af3Var) {
                        list = list5;
                        obj = g;
                        function12 = function1;
                        guaVar3 = guaVar2;
                        List list32 = (List) obj;
                        List list42 = jva.k0;
                        d = cb7.d(at2.e(list42, 10));
                        if (d < 16) {
                        }
                        LinkedHashMap linkedHashMap22 = new LinkedHashMap(d);
                        while (r5.hasNext()) {
                        }
                        linkedHashMap = new LinkedHashMap(linkedHashMap22);
                        function13 = function12;
                        hashSet = new HashSet();
                        list2 = list;
                        it = list32.iterator();
                        if (!it.hasNext()) {
                        }
                    }
                    return af3Var;
                }
            }
            if (i != 0) {
            }
            List list52 = (List) obj;
            as3 as3Var22 = j54.a;
            aw3 aw3Var2 = new aw3(list52, h, r152 == true ? 1 : 0, 28);
            ruaVar.a = guaVar2;
            ruaVar.b = function1;
            ruaVar.c = null;
            ruaVar.d = list52;
            ruaVar.Z = 2;
            g = qce.g(as3Var22, aw3Var2, ruaVar);
            if (g != af3Var) {
            }
            return af3Var;
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception unused) {
            return new vb8(new kcb(str, "rejected", (Map) (r15 == true ? 1 : 0), 12), null);
        }
        ruaVar = new rua(this, mc3Var);
        Object obj3 = ruaVar.X;
        i = ruaVar.Z;
        str = "error";
        int i32 = 3;
        double d22 = 0.0d;
        String str32 = null;
        r15 = false;
        boolean r1522 = false;
        boolean r1532 = false;
        boolean r1542 = false;
        af3Var = af3.a;
    }
}
