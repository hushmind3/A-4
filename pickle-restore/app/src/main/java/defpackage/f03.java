package defpackage;

import com.pickle.client.interpreter.expansion.ExpansionError;
import com.pickle.client.interpreter.expression.ExpressionError;
import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f03 {
    public static final Pattern a;
    public static final Pattern b;

    static {
        Pattern patternCompile = Pattern.compile("(?<![\\p{L}\\p{M}\\p{N}_])props\\.([A-Za-z_][A-Za-z0-9_]*)((?:\\.[A-Za-z_][A-Za-z0-9_]*)+)?");
        patternCompile.getClass();
        a = patternCompile;
        Pattern patternCompile2 = Pattern.compile("(?<![\\p{L}\\p{M}\\p{N}_])derived\\.([A-Za-z_][A-Za-z0-9_]*)");
        patternCompile2.getClass();
        b = patternCompile2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x020a A[PHI: r16
  0x020a: PHI (r16v8 java.util.LinkedHashMap) = (r16v6 java.util.LinkedHashMap), (r16v9 java.util.LinkedHashMap) binds: [B:106:0x0216, B:102:0x0207] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0224 A[PHI: r16
  0x0224: PHI (r16v15 java.util.LinkedHashMap) = (r16v11 java.util.LinkedHashMap), (r16v12 java.util.LinkedHashMap), (r16v16 java.util.LinkedHashMap) binds: [B:109:0x0221, B:99:0x01fc, B:96:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0244  */
    /* JADX WARN: Code duplicated, block: B:120:0x024d  */
    /* JADX WARN: Code duplicated, block: B:124:0x026e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0282  */
    /* JADX WARN: Code duplicated, block: B:127:0x0287  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ac A[LOOP:5: B:119:0x024b->B:130:0x02ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0301  */
    /* JADX WARN: Code duplicated, block: B:145:0x0307  */
    /* JADX WARN: Code duplicated, block: B:146:0x030a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0310  */
    /* JADX WARN: Code duplicated, block: B:150:0x0314  */
    /* JADX WARN: Code duplicated, block: B:151:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x031c  */
    /* JADX WARN: Code duplicated, block: B:336:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01f0 A[PHI: r16
  0x01f0: PHI (r16v13 java.util.LinkedHashMap) = 
  (r16v6 java.util.LinkedHashMap)
  (r16v9 java.util.LinkedHashMap)
  (r16v11 java.util.LinkedHashMap)
  (r16v12 java.util.LinkedHashMap)
  (r16v16 java.util.LinkedHashMap)
 binds: [B:106:0x0216, B:102:0x0207, B:335:0x01f0, B:334:0x01f0, B:333:0x01f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:93:0x01dd. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x02ec, please report this as an issue */
    public static List a(b bVar, q1 q1Var, LinkedHashMap linkedHashMap, e71 e71Var, List list) throws ExpansionError {
        String strG;
        List listC;
        Map mapSingletonMap;
        c cVar;
        Map mapSingletonMap2;
        b bVar2;
        c cVarF;
        b bVar3;
        Map mapSingletonMap3;
        Map mapH;
        Map mapF;
        c cVarF2;
        c cVarF3;
        Map mapF2;
        LinkedHashMap linkedHashMap2;
        Map map;
        String strG2;
        Boolean boolD;
        Double dE;
        String str;
        Map map2;
        String strG3;
        String strM;
        ArrayList arrayListE;
        int size;
        int i;
        Object obj;
        int i2;
        ArrayList arrayListM;
        int size2;
        int i3;
        boolean z;
        String str2;
        String strM2;
        a aVarC;
        c cVarF4 = r5f.f(bVar);
        if (cVarF4 == null) {
            throw new ExpansionError("node type must be a string");
        }
        b bVar4 = (b) cVarF4.get("type");
        if (bVar4 == null || (strG = r5f.g(bVar4)) == null) {
            throw new ExpansionError("node type must be a string");
        }
        String strJ = j(strG);
        if (strJ != null) {
            if (e71Var == null || e71Var.b) {
                throw new ExpansionError(by8.m("prop splice ", strG, " outside a component body"));
            }
            Object obj2 = (b) ((Map) e71Var.c).get(strJ);
            if (obj2 instanceof c) {
                return at2.j(obj2);
            }
            if (!(obj2 instanceof a)) {
                throw new ExpansionError(by8.m("prop splice ", strG, " has no node value"));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) obj2).iterator();
            while (it.hasNext()) {
                c cVarF5 = r5f.f((b) it.next());
                if (cVarF5 != null) {
                    arrayList.add(cVarF5);
                }
            }
            return arrayList;
        }
        a03 a03Var = (a03) q1Var.invoke(strG);
        if (a03Var == null) {
            LinkedHashMap linkedHashMap3 = e71Var != null ? new LinkedHashMap(h(cVarF4, e71Var)) : new LinkedHashMap(cVarF4);
            ArrayList arrayList2 = new ArrayList();
            b bVar5 = (b) linkedHashMap3.get("children");
            if (bVar5 == null || (listC = r5f.c(bVar5)) == null) {
                listC = vj4.a;
            }
            Iterator it2 = listC.iterator();
            while (it2.hasNext()) {
                arrayList2.addAll(a((b) it2.next(), q1Var, linkedHashMap, e71Var, list));
            }
            linkedHashMap3.put("children", new a(arrayList2));
            Set<String> set = (Set) linkedHashMap.get(strG);
            if (set == null) {
                set = zj4.a;
            }
            for (String str3 : set) {
                b bVar6 = (b) linkedHashMap3.get("props");
                if (bVar6 != null && (cVarF = r5f.f(bVar6)) != null && (bVar3 = (b) cVarF.get(str3)) != null && r5f.f(bVar3) != null) {
                    List listA = a(bVar3, q1Var, linkedHashMap, e71Var, list);
                    if (listA.size() == 1) {
                        Object obj3 = listA.get(0);
                        if (cVarF.isEmpty()) {
                            mapSingletonMap3 = Collections.singletonMap(str3, obj3);
                            mapSingletonMap3.getClass();
                        } else {
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(cVarF);
                            linkedHashMap4.put(str3, obj3);
                            mapSingletonMap3 = linkedHashMap4;
                        }
                        linkedHashMap3.put("props", new c(mapSingletonMap3));
                    }
                }
            }
            b bVar7 = (b) linkedHashMap3.get("props");
            c cVarF6 = bVar7 != null ? r5f.f(bVar7) : null;
            c cVarF7 = (cVarF6 == null || (bVar2 = (b) cVarF6.get("destinations")) == null) ? null : r5f.f(bVar2);
            if (cVarF6 != null && cVarF7 != null) {
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (Map.Entry entry : cVarF7.a.entrySet()) {
                    String str4 = (String) entry.getKey();
                    b bVar8 = (b) entry.getValue();
                    c cVarF8 = r5f.f(bVar8);
                    b bVar9 = cVarF8 != null ? (b) cVarF8.get("tree") : null;
                    if (cVarF8 != null && bVar9 != null) {
                        List listA2 = a(bVar9, q1Var, linkedHashMap, e71Var, list);
                        if (listA2.size() == 1) {
                            Object obj4 = listA2.get(0);
                            if (cVarF8.isEmpty()) {
                                mapSingletonMap2 = Collections.singletonMap("tree", obj4);
                                mapSingletonMap2.getClass();
                            } else {
                                LinkedHashMap linkedHashMap6 = new LinkedHashMap(cVarF8);
                                linkedHashMap6.put("tree", obj4);
                                mapSingletonMap2 = linkedHashMap6;
                            }
                            cVar = new c(mapSingletonMap2);
                        } else {
                            cVar = new c(cVarF8);
                        }
                        linkedHashMap5.put(str4, cVar);
                    } else if (cVarF8 != null) {
                        List listA3 = a(bVar8, q1Var, linkedHashMap, e71Var, list);
                        if (listA3.size() == 1) {
                            bVar8 = (b) listA3.get(0);
                        }
                        linkedHashMap5.put(str4, bVar8);
                    } else {
                        linkedHashMap5.put(str4, bVar8);
                    }
                }
                c cVar2 = new c(linkedHashMap5);
                if (cVarF6.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap("destinations", cVar2);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap7 = new LinkedHashMap(cVarF6);
                    linkedHashMap7.put("destinations", cVar2);
                    mapSingletonMap = linkedHashMap7;
                }
                linkedHashMap3.put("props", new c(mapSingletonMap));
            }
            return at2.j(new c(linkedHashMap3));
        }
        if (list.contains(strG)) {
            mapH = cVarF4;
            throw new ExpansionError("component reference cycle at ".concat(strG));
        }
        if (e71Var != null) {
            mapH = h(cVarF4, e71Var);
        }
        b bVar10 = (b) mapH.get("props");
        Map map3 = wj4.a;
        if (bVar10 == null || (mapF = r5f.f(bVar10)) == null) {
            mapF = map3;
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        LinkedHashMap linkedHashMap9 = a03Var.a;
        for (Map.Entry entry2 : linkedHashMap9.entrySet()) {
            String str5 = (String) entry2.getKey();
            zz2 zz2Var = (zz2) entry2.getValue();
            b bVar11 = (b) mapF.get(str5);
            if (bVar11 != null) {
                linkedHashMap8.put(str5, bVar11);
            } else {
                if (!zz2Var.c) {
                    throw new ExpansionError(ig0.j("component ", strG, ": missing required prop ", str5));
                }
                Object obj5 = zz2Var.b;
                if (obj5 == null) {
                    obj5 = JsonNull.INSTANCE;
                }
                linkedHashMap8.put(str5, obj5);
            }
        }
        Iterator it3 = linkedHashMap9.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it3.next();
            String str6 = (String) entry3.getKey();
            zz2 zz2Var2 = (zz2) entry3.getValue();
            it3 = it3;
            b bVar12 = (b) linkedHashMap8.get(str6);
            if (bVar12 != null) {
                Map map4 = map3;
                if (zz2Var2.a.equals("node") && r5f.f(bVar12) != null) {
                    List listA4 = a(bVar12, q1Var, linkedHashMap, e71Var, list);
                    linkedHashMap8.put(str6, listA4.size() == 1 ? (b) listA4.get(0) : JsonNull.INSTANCE);
                } else if (zz2Var2.a.equals("node_list") && (aVarC = r5f.c(bVar12)) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (b bVar13 : aVarC.a) {
                        if (r5f.f(bVar13) != null) {
                            arrayList3.addAll(a(bVar13, q1Var, linkedHashMap, e71Var, list));
                        }
                    }
                    linkedHashMap8.put(str6, new a(arrayList3));
                }
                map3 = map4;
            }
        }
        Map map5 = map3;
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        Iterator it4 = linkedHashMap9.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it4.next();
            it4 = it4;
            String str7 = (String) entry4.getKey();
            zz2 zz2Var3 = (zz2) entry4.getValue();
            linkedHashMap9 = linkedHashMap9;
            b bVar14 = (b) linkedHashMap8.get(str7);
            if (bVar14 != null) {
                String str8 = zz2Var3.a;
                switch (str8.hashCode()) {
                    case -1325958191:
                        Map map6 = mapH;
                        linkedHashMap2 = linkedHashMap8;
                        map2 = map6;
                        map = map6;
                        if (str8.equals("double")) {
                            strG2 = r5f.g(bVar14);
                            boolD = r5f.d(bVar14);
                            dE = r5f.e(bVar14);
                            if (strG2 != null) {
                                linkedHashMap10.put(str7, "(" + strG2 + ")");
                                map2 = map;
                            } else if (boolD != null) {
                                if (boolD.booleanValue()) {
                                    str = "true";
                                } else {
                                    str = "false";
                                }
                                linkedHashMap10.put(str7, str);
                                map2 = map;
                            } else if (bVar14 instanceof JsonNull) {
                                map2 = map;
                                linkedHashMap10.put(str7, "null");
                                map2 = map;
                            } else if (dE != null) {
                                Set set2 = pr4.a;
                                linkedHashMap10.put(str7, pr4.d(f86.b(dE)));
                                map2 = map;
                            }
                        }
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                    case -891985903:
                        linkedHashMap2 = linkedHashMap8;
                        if (str8.equals("string")) {
                            strG3 = r5f.g(bVar14);
                            if (strG3 == null) {
                                linkedHashMap8 = linkedHashMap2;
                            } else {
                                map2 = mapH;
                                strM = by8.m("'", k4b.v(strG3, "'", "\\'"), "'");
                                try {
                                    arrayListE = nr4.e(strG3);
                                    if (!arrayListE.isEmpty()) {
                                        size = arrayListE.size();
                                        i = 0;
                                        while (true) {
                                            if (i < size) {
                                                obj = arrayListE.get(i);
                                                i2 = i + 1;
                                                if (((mr4) obj).a) {
                                                    arrayListM = at2.m("''");
                                                    size2 = arrayListE.size();
                                                    i3 = 0;
                                                    while (i3 < size2) {
                                                        Object obj6 = arrayListE.get(i3);
                                                        int i4 = i3 + 1;
                                                        mr4 mr4Var = (mr4) obj6;
                                                        int i5 = size2;
                                                        z = mr4Var.a;
                                                        str2 = mr4Var.b;
                                                        if (z) {
                                                            strM2 = by8.m("(", str2, ")");
                                                        } else {
                                                            strM2 = by8.m("'", k4b.v(str2, "'", "\\'"), "'");
                                                        }
                                                        arrayListM.add(strM2);
                                                        size2 = i5;
                                                        i3 = i4;
                                                    }
                                                    strM = by8.m("(", zs2.P(arrayListM, " + ", null, null, null, 62), ")");
                                                } else {
                                                    i = i2;
                                                }
                                            } else {
                                                strM = strM;
                                            }
                                        }
                                    }
                                } catch (ExpressionError unused) {
                                }
                                linkedHashMap10.put(str7, strM);
                            }
                        } else {
                            map2 = mapH;
                        }
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                    case 104431:
                        linkedHashMap2 = linkedHashMap8;
                        if (str8.equals("int")) {
                            map = mapH;
                            strG2 = r5f.g(bVar14);
                            boolD = r5f.d(bVar14);
                            dE = r5f.e(bVar14);
                            if (strG2 != null) {
                                linkedHashMap10.put(str7, "(" + strG2 + ")");
                                map2 = map;
                            } else if (boolD != null) {
                                if (boolD.booleanValue()) {
                                    str = "true";
                                } else {
                                    str = "false";
                                }
                                linkedHashMap10.put(str7, str);
                                map2 = map;
                            } else if (bVar14 instanceof JsonNull) {
                                map2 = map;
                                linkedHashMap10.put(str7, "null");
                                map2 = map;
                            } else if (dE != null) {
                                Set set3 = pr4.a;
                                linkedHashMap10.put(str7, pr4.d(f86.b(dE)));
                                map2 = map;
                            }
                        } else {
                            map2 = mapH;
                        }
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                    case 3029738:
                        linkedHashMap2 = linkedHashMap8;
                        if (str8.equals("bool")) {
                            map = mapH;
                            strG2 = r5f.g(bVar14);
                            boolD = r5f.d(bVar14);
                            dE = r5f.e(bVar14);
                            if (strG2 != null) {
                                linkedHashMap10.put(str7, "(" + strG2 + ")");
                                map2 = map;
                            } else if (boolD != null) {
                                if (boolD.booleanValue()) {
                                    str = "true";
                                } else {
                                    str = "false";
                                }
                                linkedHashMap10.put(str7, str);
                                map2 = map;
                            } else if (bVar14 instanceof JsonNull) {
                                map2 = map;
                                linkedHashMap10.put(str7, "null");
                                map2 = map;
                            } else if (dE != null) {
                                Set set4 = pr4.a;
                                linkedHashMap10.put(str7, pr4.d(f86.b(dE)));
                                map2 = map;
                            }
                        } else {
                            map2 = mapH;
                        }
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                    case 3118337:
                        linkedHashMap2 = linkedHashMap8;
                        if (str8.equals("enum")) {
                            strG3 = r5f.g(bVar14);
                            if (strG3 == null) {
                                linkedHashMap8 = linkedHashMap2;
                            } else {
                                map2 = mapH;
                                strM = by8.m("'", k4b.v(strG3, "'", "\\'"), "'");
                                arrayListE = nr4.e(strG3);
                                if (!arrayListE.isEmpty()) {
                                    size = arrayListE.size();
                                    i = 0;
                                    while (true) {
                                        if (i < size) {
                                            obj = arrayListE.get(i);
                                            i2 = i + 1;
                                            if (((mr4) obj).a) {
                                                arrayListM = at2.m("''");
                                                size2 = arrayListE.size();
                                                i3 = 0;
                                                while (i3 < size2) {
                                                    Object obj7 = arrayListE.get(i3);
                                                    int i6 = i3 + 1;
                                                    mr4 mr4Var2 = (mr4) obj7;
                                                    int i7 = size2;
                                                    z = mr4Var2.a;
                                                    str2 = mr4Var2.b;
                                                    if (z) {
                                                        strM2 = by8.m("(", str2, ")");
                                                    } else {
                                                        strM2 = by8.m("'", k4b.v(str2, "'", "\\'"), "'");
                                                    }
                                                    arrayListM.add(strM2);
                                                    size2 = i7;
                                                    i3 = i6;
                                                }
                                                strM = by8.m("(", zs2.P(arrayListM, " + ", null, null, null, 62), ")");
                                            } else {
                                                i = i2;
                                            }
                                        } else {
                                            strM = strM;
                                        }
                                    }
                                }
                                linkedHashMap10.put(str7, strM);
                            }
                        } else {
                            map2 = mapH;
                        }
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                    case 94842723:
                        linkedHashMap2 = linkedHashMap8;
                        if (str8.equals("color")) {
                            strG3 = r5f.g(bVar14);
                            if (strG3 == null) {
                                linkedHashMap8 = linkedHashMap2;
                            } else {
                                map2 = mapH;
                                strM = by8.m("'", k4b.v(strG3, "'", "\\'"), "'");
                                arrayListE = nr4.e(strG3);
                                if (!arrayListE.isEmpty()) {
                                    size = arrayListE.size();
                                    i = 0;
                                    while (true) {
                                        if (i < size) {
                                            obj = arrayListE.get(i);
                                            i2 = i + 1;
                                            if (((mr4) obj).a) {
                                                arrayListM = at2.m("''");
                                                size2 = arrayListE.size();
                                                i3 = 0;
                                                while (i3 < size2) {
                                                    Object obj8 = arrayListE.get(i3);
                                                    int i8 = i3 + 1;
                                                    mr4 mr4Var3 = (mr4) obj8;
                                                    int i9 = size2;
                                                    z = mr4Var3.a;
                                                    str2 = mr4Var3.b;
                                                    if (z) {
                                                        strM2 = by8.m("(", str2, ")");
                                                    } else {
                                                        strM2 = by8.m("'", k4b.v(str2, "'", "\\'"), "'");
                                                    }
                                                    arrayListM.add(strM2);
                                                    size2 = i9;
                                                    i3 = i8;
                                                }
                                                strM = by8.m("(", zs2.P(arrayListM, " + ", null, null, null, 62), ")");
                                            } else {
                                                i = i2;
                                            }
                                        } else {
                                            strM = strM;
                                        }
                                    }
                                }
                                linkedHashMap10.put(str7, strM);
                            }
                        } else {
                            map2 = mapH;
                        }
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                    default:
                        map2 = mapH;
                        linkedHashMap2 = linkedHashMap8;
                        it4 = it4;
                        linkedHashMap8 = linkedHashMap2;
                        mapH = map2;
                        break;
                }
            }
        }
        Map map7 = mapH;
        LinkedHashMap linkedHashMap11 = linkedHashMap9;
        LinkedHashMap linkedHashMap12 = linkedHashMap8;
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        for (Map.Entry entry5 : linkedHashMap11.entrySet()) {
            zz2 zz2Var4 = (zz2) entry5.getValue();
            if (zz2Var4.a.equals("node") || zz2Var4.a.equals("node_list")) {
                linkedHashMap13.put(entry5.getKey(), entry5.getValue());
            }
        }
        Set setKeySet = linkedHashMap13.keySet();
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        for (Map.Entry entry6 : linkedHashMap11.entrySet()) {
            zz2 zz2Var5 = (zz2) entry6.getValue();
            if (zz2Var5.a.equals("object") || zz2Var5.a.equals("list")) {
                linkedHashMap14.put(entry6.getKey(), entry6.getValue());
            }
        }
        Set setKeySet2 = linkedHashMap14.keySet();
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        for (Map.Entry entry7 : a03Var.b.entrySet()) {
            String str9 = (String) entry7.getKey();
            String str10 = (String) entry7.getValue();
            if (b.matcher(str10).find()) {
                throw new ExpansionError(qz3.j("component ", strG, ": derived ", str9, " cannot reference derived"));
            }
            linkedHashMap15.put(str9, "(" + str10 + ")");
        }
        b bVar15 = (b) zs2.d0(a(a03Var.c, q1Var, linkedHashMap, new e71(linkedHashMap12, linkedHashMap10, setKeySet, setKeySet2, linkedHashMap15, 32), zs2.Y(list, strG)));
        if (bVar15 == null || (cVarF2 = r5f.f(bVar15)) == null) {
            throw new ExpansionError(by8.m("component ", strG, " must expand to one node"));
        }
        LinkedHashMap linkedHashMap16 = new LinkedHashMap(cVarF2);
        b bVar16 = (b) map7.get(StringResourceStyler.KEY_STYLE);
        c cVarF9 = bVar16 != null ? r5f.f(bVar16) : null;
        if (cVarF9 != null && !cVarF9.a.isEmpty()) {
            b bVar17 = (b) linkedHashMap16.get(StringResourceStyler.KEY_STYLE);
            if (bVar17 == null || (mapF2 = r5f.f(bVar17)) == null) {
                mapF2 = map5;
            }
            linkedHashMap16.put(StringResourceStyler.KEY_STYLE, new c(bb7.m(mapF2, cVarF9)));
        }
        for (String str11 : at2.k("visible", "motion", "repeat")) {
            b bVar18 = (b) map7.get(str11);
            if (bVar18 != null && !(bVar18 instanceof JsonNull)) {
                linkedHashMap16.put(str11, bVar18);
            }
        }
        b bVar19 = (b) map7.get("on");
        c cVarF10 = bVar19 != null ? r5f.f(bVar19) : null;
        if (cVarF10 != null && !cVarF10.a.isEmpty()) {
            b bVar20 = (b) linkedHashMap16.get("on");
            linkedHashMap16.put("on", new c(bb7.m((bVar20 == null || (cVarF3 = r5f.f(bVar20)) == null) ? map5 : cVarF3, cVarF10)));
        }
        return at2.j(new c(linkedHashMap16));
    }

    public static b b(b bVar, q1 q1Var, LinkedHashMap linkedHashMap, Map map) throws ExpansionError {
        e71 e71Var;
        bVar.getClass();
        if (map.isEmpty()) {
            e71Var = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (b.matcher(str2).find()) {
                    throw new ExpansionError(by8.m("derived ", str, " cannot reference derived"));
                }
                linkedHashMap2.put(str, "(" + str2 + ")");
            }
            wj4 wj4Var = wj4.a;
            e71Var = new e71(wj4Var, wj4Var, zj4.a, (Set) null, linkedHashMap2, 8);
        }
        List listA = a(bVar, q1Var, linkedHashMap, e71Var, vj4.a);
        if (listA.size() == 1) {
            return (b) listA.get(0);
        }
        throw new ExpansionError("tree must expand to one node");
    }

    public static b c(b bVar, e71 e71Var) {
        Object objC;
        b bVarE;
        a aVarC = r5f.c(bVar);
        if (aVarC != null) {
            ArrayList arrayList = new ArrayList(at2.e(aVarC, 10));
            Iterator it = aVarC.a.iterator();
            while (it.hasNext()) {
                arrayList.add(c((b) it.next(), e71Var));
            }
            return new a(arrayList);
        }
        c cVarF = r5f.f(bVar);
        if (cVarF == null) {
            return d(bVar, e71Var, true);
        }
        b bVar2 = (b) cVarF.get("action");
        String strG = bVar2 != null ? r5f.g(bVar2) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : cVarF.a.entrySet()) {
            String str = (String) entry.getKey();
            b bVar3 = (b) entry.getValue();
            String strG2 = r5f.g(bVar3);
            if (x16.d(str, "on_success") || x16.d(str, "on_failure") || ((x16.d(strG, "sequence") && (x16.d(str, "steps") || x16.d(str, "on_abort"))) || (x16.d(strG, "detach") && x16.d(str, "steps")))) {
                objC = c(bVar3, e71Var);
            } else if (x16.d(str, "when") && strG2 != null) {
                objC = e(strG2, e71Var);
            } else if (x16.d(str, "value") && x16.d(strG, "set_local") && strG2 != null) {
                objC = e(strG2, e71Var);
            } else if ((x16.d(str, "value") || x16.d(str, "member")) && x16.d(strG, "set_member") && strG2 != null) {
                objC = e(strG2, e71Var);
            } else if (x16.d(str, "params") && x16.d(strG, "system_action") && r5f.f(bVar3) != null) {
                c cVarF2 = r5f.f(bVar3);
                cVarF2.getClass();
                Map map = cVarF2.a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(cb7.d(map.size()));
                for (Map.Entry entry2 : map.entrySet()) {
                    Object key = entry2.getKey();
                    b bVar4 = (b) entry2.getValue();
                    String strG3 = r5f.g(bVar4);
                    if (strG3 != null && (bVarE = e(strG3, e71Var)) != null) {
                        bVar4 = bVarE;
                    }
                    linkedHashMap2.put(key, bVar4);
                }
                objC = new c(linkedHashMap2);
            } else {
                objC = d(bVar3, e71Var, true);
            }
            linkedHashMap.put(str, objC);
        }
        return new c(linkedHashMap);
    }

    public static b d(b bVar, e71 e71Var, boolean z) {
        b bVar2;
        String strG = r5f.g(bVar);
        if (strG != null) {
            if (!z) {
                return e(strG, e71Var);
            }
            String strJ = j(strG);
            return (strJ == null || (bVar2 = (b) ((Map) e71Var.c).get(strJ)) == null) ? f86.c(f(strG, e71Var)) : bVar2;
        }
        c cVarF = r5f.f(bVar);
        if (cVarF == null) {
            a aVarC = r5f.c(bVar);
            if (aVarC == null) {
                return bVar;
            }
            ArrayList arrayList = new ArrayList(at2.e(aVarC, 10));
            Iterator it = aVarC.a.iterator();
            while (it.hasNext()) {
                arrayList.add(d((b) it.next(), e71Var, z));
            }
            return new a(arrayList);
        }
        Map map = cVarF.a;
        b bVar3 = (b) cVarF.get("type");
        if ((bVar3 != null ? r5f.g(bVar3) : null) != null) {
            return new c(g(cVarF, e71Var));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), d((b) entry.getValue(), e71Var, z));
        }
        return new c(linkedHashMap);
    }

    public static b e(String str, e71 e71Var) {
        b bVar;
        String strJ = j(str);
        if (strJ == null || (bVar = (b) ((Map) e71Var.c).get(strJ)) == null) {
            return f86.c(f(str, e71Var));
        }
        String str2 = (String) ((Map) e71Var.d).get(strJ);
        if (str2 != null) {
            return f86.c(str2);
        }
        return ((Set) e71Var.e).contains(strJ) ? f86.c(str) : bVar;
    }

    public static String f(String str, e71 e71Var) {
        String strM;
        c cVarF;
        StringBuilder sb = new StringBuilder(str);
        Matcher matcher = b.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(new ltb(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end()), matcher.group(1)));
        }
        Iterator it = new hf9(arrayList).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((gf9) it).b;
            if (!listIterator.hasPrevious()) {
                break;
            }
            ltb ltbVar = (ltb) listIterator.previous();
            int iIntValue = ((Number) ltbVar.a).intValue();
            int iIntValue2 = ((Number) ltbVar.b).intValue();
            String str2 = (String) ((Map) e71Var.g).get((String) ltbVar.c);
            if (str2 != null) {
                sb.replace(iIntValue, iIntValue2, str2);
            }
        }
        if (e71Var.b) {
            return sb.toString();
        }
        Matcher matcher2 = a.matcher(sb.toString());
        ArrayList arrayList2 = new ArrayList();
        while (matcher2.find()) {
            int iStart = matcher2.start();
            int iEnd = matcher2.end();
            String strGroup = matcher2.group(1);
            strGroup.getClass();
            String strGroup2 = matcher2.group(2);
            if (strGroup2 == null) {
                strGroup2 = "";
            }
            arrayList2.add(new e03(strGroup, iStart, iEnd, strGroup2));
        }
        Iterator it2 = new hf9(arrayList2).iterator();
        while (true) {
            ListIterator listIterator2 = (ListIterator) ((gf9) it2).b;
            if (!listIterator2.hasPrevious()) {
                return sb.toString();
            }
            e03 e03Var = (e03) listIterator2.previous();
            Set set = (Set) e71Var.f;
            String str3 = e03Var.c;
            String str4 = e03Var.d;
            int i = e03Var.b;
            int i2 = e03Var.a;
            if (!set.contains(str3)) {
                String str5 = (String) ((Map) e71Var.d).get(str3);
                if (str5 != null) {
                    sb.replace(i2, i, str5.concat(str4));
                }
            } else if (str4.length() > 0) {
                b bVar = (b) ((Map) e71Var.c).get(str3);
                Iterator it3 = d4b.d0(str4, new String[]{"."}, 6).iterator();
                while (true) {
                    strM = null;
                    if (!it3.hasNext()) {
                        break;
                    }
                    String str6 = (String) it3.next();
                    if (str6.length() != 0) {
                        bVar = (bVar == null || (cVarF = r5f.f(bVar)) == null) ? null : (b) cVarF.get(str6);
                    }
                }
                if (bVar != null) {
                    if (bVar instanceof JsonNull) {
                        strM = "null";
                    } else {
                        Boolean boolD = r5f.d(bVar);
                        if (boolD != null) {
                            strM = boolD.booleanValue() ? "true" : "false";
                        } else if (r5f.e(bVar) != null) {
                            strM = pr4.d(bVar);
                        } else {
                            String strG = r5f.g(bVar);
                            if (strG != null) {
                                strM = by8.m("'", k4b.v(strG, "'", "\\'"), "'");
                            }
                        }
                    }
                }
                if (strM != null) {
                    sb.replace(i2, i, strM);
                }
            }
        }
    }

    public static LinkedHashMap g(c cVar, e71 e71Var) {
        a aVarC;
        LinkedHashMap linkedHashMap = new LinkedHashMap(h(cVar, e71Var));
        b bVar = (b) linkedHashMap.get("children");
        if (bVar != null && (aVarC = r5f.c(bVar)) != null) {
            ArrayList arrayList = new ArrayList(at2.e(aVarC, 10));
            for (b cVar2 : aVarC.a) {
                c cVarF = r5f.f(cVar2);
                if (cVarF != null) {
                    cVar2 = new c(g(cVarF, e71Var));
                }
                arrayList.add(cVar2);
            }
            linkedHashMap.put("children", new a(arrayList));
        }
        return linkedHashMap;
    }

    public static LinkedHashMap h(c cVar, e71 e71Var) {
        String strG;
        b bVar;
        String strG2;
        Map mapSingletonMap;
        b bVar2;
        c cVarF;
        c cVarF2;
        String strG3;
        String strG4;
        c cVarF3;
        c cVarF4;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVar);
        b bVar3 = (b) cVar.get("props");
        if (bVar3 != null && (cVarF4 = r5f.f(bVar3)) != null) {
            Map map = cVarF4.a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(cb7.d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap2.put(entry.getKey(), d((b) entry.getValue(), e71Var, true));
            }
            linkedHashMap.put("props", new c(linkedHashMap2));
        }
        b bVar4 = (b) cVar.get(StringResourceStyler.KEY_STYLE);
        if (bVar4 != null && (cVarF3 = r5f.f(bVar4)) != null) {
            Map map2 = cVarF3.a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(cb7.d(map2.size()));
            for (Map.Entry entry2 : map2.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), i((b) entry2.getValue(), e71Var));
            }
            linkedHashMap.put(StringResourceStyler.KEY_STYLE, new c(linkedHashMap3));
        }
        b bVar5 = (b) cVar.get("visible");
        if (bVar5 != null && (strG4 = r5f.g(bVar5)) != null) {
            b bVarE = e(strG4, e71Var);
            Boolean boolD = r5f.d(bVarE);
            if (r5f.g(bVarE) != null) {
                linkedHashMap.put("visible", bVarE);
            } else if (boolD != null) {
                linkedHashMap.put("visible", f86.c(boolD.booleanValue() ? "true" : "false"));
            }
        }
        b bVar6 = (b) cVar.get("identity");
        if (bVar6 != null && (strG3 = r5f.g(bVar6)) != null) {
            linkedHashMap.put("identity", e(strG3, e71Var));
        }
        b bVar7 = (b) cVar.get("on");
        if (bVar7 != null && (cVarF2 = r5f.f(bVar7)) != null) {
            Map map3 = cVarF2.a;
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(cb7.d(map3.size()));
            for (Map.Entry entry3 : map3.entrySet()) {
                linkedHashMap4.put(entry3.getKey(), c((b) entry3.getValue(), e71Var));
            }
            linkedHashMap.put("on", new c(linkedHashMap4));
        }
        b bVar8 = (b) cVar.get("motion");
        if (bVar8 != null && (cVarF = r5f.f(bVar8)) != null) {
            Map map4 = cVarF.a;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap(cb7.d(map4.size()));
            for (Map.Entry entry4 : map4.entrySet()) {
                linkedHashMap5.put(entry4.getKey(), d((b) entry4.getValue(), e71Var, false));
            }
            linkedHashMap.put("motion", new c(linkedHashMap5));
        }
        b bVar9 = (b) cVar.get("repeat");
        c cVarF5 = bVar9 != null ? r5f.f(bVar9) : null;
        String strG5 = (cVarF5 == null || (bVar2 = (b) cVarF5.get("source")) == null) ? null : r5f.g(bVar2);
        if (cVarF5 != null && strG5 != null) {
            LinkedHashMap linkedHashMap6 = new LinkedHashMap(cVarF5);
            linkedHashMap6.put("source", f86.c(f(strG5, e71Var)));
            b bVar10 = (b) cVarF5.get("filter");
            c cVarF6 = bVar10 != null ? r5f.f(bVar10) : null;
            if (cVarF6 != null && (bVar = (b) cVarF6.get("query")) != null && (strG2 = r5f.g(bVar)) != null) {
                d dVarC = f86.c(f(strG2, e71Var));
                if (cVarF6.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap("query", dVarC);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap7 = new LinkedHashMap(cVarF6);
                    linkedHashMap7.put("query", dVarC);
                    mapSingletonMap = linkedHashMap7;
                }
                linkedHashMap6.put("filter", new c(mapSingletonMap));
            }
            b bVar11 = (b) cVarF5.get("where");
            if (bVar11 != null && (strG = r5f.g(bVar11)) != null) {
                b bVarE2 = e(strG, e71Var);
                Boolean boolD2 = r5f.d(bVarE2);
                if (r5f.g(bVarE2) != null) {
                    linkedHashMap6.put("where", bVarE2);
                } else if (boolD2 != null) {
                    linkedHashMap6.put("where", f86.c(boolD2.booleanValue() ? "true" : "false"));
                }
            }
            linkedHashMap.put("repeat", new c(linkedHashMap6));
        }
        return linkedHashMap;
    }

    public static b i(b bVar, e71 e71Var) {
        b bVar2;
        String strG = r5f.g(bVar);
        if (strG != null) {
            String strJ = j(strG);
            if (strJ == null || (bVar2 = (b) ((Map) e71Var.c).get(strJ)) == null) {
                return (k4b.y(strG, "@", false) || k4b.y(strG, "#", false)) ? bVar : f86.c(f(strG, e71Var));
            }
            return bVar2;
        }
        a aVarC = r5f.c(bVar);
        if (aVarC != null) {
            ArrayList arrayList = new ArrayList(at2.e(aVarC, 10));
            Iterator it = aVarC.a.iterator();
            while (it.hasNext()) {
                arrayList.add(i((b) it.next(), e71Var));
            }
            return new a(arrayList);
        }
        c cVarF = r5f.f(bVar);
        if (cVarF == null) {
            return bVar;
        }
        Map map = cVarF.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), i((b) entry.getValue(), e71Var));
        }
        return new c(linkedHashMap);
    }

    public static String j(String str) {
        if (k4b.y(str, "props.", false)) {
            String strX = d4b.X(str, "props.");
            if (strX.length() != 0) {
                for (int i = 0; i < strX.length(); i++) {
                    char cCharAt = strX.charAt(i);
                    if ((cCharAt < 128 && (Character.isLetter(cCharAt) || Character.isDigit(cCharAt))) || cCharAt == '_') {
                    }
                }
                if (!Character.isDigit(strX.charAt(0))) {
                    return strX;
                }
            }
        }
        return null;
    }
}
