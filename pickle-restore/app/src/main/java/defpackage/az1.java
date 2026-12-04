package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class az1 {
    public static final LinkedHashMap a = new LinkedHashMap(256, 0.75f, true);

    public static List a(cz1 cz1Var) {
        List list;
        List listJ;
        ArrayList arrayList;
        cz1Var.getClass();
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            list = (List) linkedHashMap.get(cz1Var);
        }
        if (list != null) {
            return list;
        }
        ty1 ty1Var = ty1.a;
        ry1 ry1Var = ry1.a;
        bz1 bz1Var = cz1Var.b;
        List list2 = cz1Var.m;
        List list3 = cz1Var.l;
        Map map = cz1Var.r;
        List list4 = cz1Var.k;
        int iOrdinal = bz1Var.ordinal();
        if (iOrdinal != 0) {
            int i = 0;
            if (iOrdinal == 1) {
                arrayList = new ArrayList();
                int[] iArr = new int[1];
                zc0 zc0Var = new zc0(7);
                zc0Var.b = 0;
                zc0 zc0Var2 = new zc0(6);
                zc0Var2.b = 0;
                List<String> list5 = cz1Var.n;
                if (list5 != null) {
                    for (String str : list5) {
                        arrayList.addAll(d(cz1Var, i, str, rke.g(iue.o(iue.q(str, c32.a, map), zc0Var), zc0Var2), iArr));
                        i++;
                    }
                } else {
                    ArrayList arrayListG = rke.g(iue.o(iue.q(cz1Var.c, c32.c, map), zc0Var), zc0Var2);
                    int size = arrayListG.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayListG.get(i2);
                        i2++;
                        arrayList.addAll(d(cz1Var, 0, cz1Var.c, at2.j((j32) obj), iArr));
                    }
                }
                if (!list4.isEmpty() || !list3.isEmpty() || !list2.isEmpty()) {
                    listJ = arrayList;
                    listJ = (list4.size() == 1 && list3.isEmpty() && list2.isEmpty() && !arrayList.isEmpty()) ? zs2.X(at2.j(ry1Var), arrayList) : zs2.Y(arrayList, ry1Var);
                }
            } else if (iOrdinal == 2) {
                listJ = at2.j(sy1.a);
            } else if (iOrdinal == 3) {
                listJ = list4.isEmpty() ? at2.j(ty1Var) : at2.k(ry1Var, ty1Var);
            } else if (iOrdinal == 4) {
                listJ = at2.j(vy1.a);
            } else {
                if (iOrdinal != 5) {
                    d21.g();
                    return null;
                }
                listJ = at2.j(wy1.a);
            }
        } else {
            listJ = at2.j(yy1.a);
        }
        listJ = arrayList;
        LinkedHashMap linkedHashMap2 = a;
        synchronized (linkedHashMap2) {
            linkedHashMap2.put(cz1Var, listJ);
            while (true) {
                LinkedHashMap linkedHashMap3 = a;
                if (linkedHashMap3.size() > 1024) {
                    Set setKeySet = linkedHashMap3.keySet();
                    setKeySet.getClass();
                    linkedHashMap3.remove(zs2.G(setKeySet));
                }
            }
        }
        return listJ;
    }

    public static boolean b(cz1 cz1Var, zy1 zy1Var) {
        cz1Var.getClass();
        Set set = cz1Var.A;
        zy1Var.getClass();
        if (cz1Var.B) {
            return true;
        }
        if (set.isEmpty()) {
            return false;
        }
        if (zy1Var instanceof xy1) {
            return set.contains(Integer.valueOf(((xy1) zy1Var).a));
        }
        return zy1Var instanceof uy1 ? set.contains(Integer.valueOf(((uy1) zy1Var).a)) : set.contains(0);
    }

    public static List c(cz1 cz1Var) {
        if (cz1Var.b != bz1.ASSISTANT || !d4b.E(cz1Var.c, "](", false)) {
            return vj4.a;
        }
        List<zy1> listA = a(cz1Var);
        ArrayList arrayList = new ArrayList();
        for (zy1 zy1Var : listA) {
            uy1 uy1Var = zy1Var instanceof uy1 ? (uy1) zy1Var : null;
            dt1 dt1Var = uy1Var != null ? uy1Var.c : null;
            if (dt1Var != null) {
                arrayList.add(dt1Var);
            }
        }
        return arrayList;
    }

    public static ArrayList d(cz1 cz1Var, int i, String str, List list, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j32 j32Var = (j32) it.next();
            if (j32Var instanceof u22) {
                e(i, str, arrayList2, arrayList);
                String str2 = cz1Var.a + "#a" + iArr[0];
                List list2 = ((u22) j32Var).a;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    s22 s22Var = (s22) it2.next();
                    Map map = cz1Var.q;
                    Map map2 = cz1Var.t;
                    Iterator it3 = it;
                    String str3 = s22Var.b;
                    da2 da2Var = (da2) map.get(str3);
                    Iterator it4 = it2;
                    String str4 = (String) cz1Var.o.get(str3);
                    String str5 = str2;
                    pa2 pa2Var = (pa2) cz1Var.p.get(str3);
                    if (da2Var != null) {
                        arrayList5.add(da2Var);
                    } else if (str4 != null) {
                        Set set = pa2.j;
                        arrayList3.add(ome.g(str4, (j12) map2.get(str4)));
                    } else if (pa2Var != null) {
                        arrayList4.add(pa2Var);
                    } else if (k4b.y(str3, "attachments/", false)) {
                        Set set2 = pa2.j;
                        pa2 pa2VarG = ome.g(str3, (j12) map2.get(str3));
                        if (pa2.j.contains(pa2VarG.f())) {
                            arrayList3.add(pa2VarG);
                        } else {
                            arrayList4.add(pa2VarG);
                        }
                    } else {
                        arrayList6.add(s22Var);
                    }
                    it2 = it4;
                    str2 = str5;
                    it = it3;
                }
                arrayList.add(new uy1(i, str, new dt1(str2, arrayList3, arrayList4, arrayList5, arrayList6)));
                iArr[0] = iArr[0] + 1;
                it = it;
            } else {
                arrayList2.add(j32Var);
            }
        }
        e(i, str, arrayList2, arrayList);
        return arrayList;
    }

    public static final void e(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        f32 f32Var;
        while (true) {
            Object objJ = zs2.J(arrayList);
            f32Var = f32.a;
            if (objJ != f32Var) {
                break;
            } else {
                arrayList.remove(0);
            }
        }
        while (zs2.R(arrayList) == f32Var) {
            arrayList.remove(arrayList.size() - 1);
        }
        if (!arrayList.isEmpty()) {
            arrayList2.add(new xy1(i, str, zs2.o0(arrayList)));
        }
        arrayList.clear();
    }

    public static String f(cz1 cz1Var, String str, String str2) {
        Object objPrevious;
        String str3;
        cz1Var.getClass();
        String str4 = cz1Var.c;
        List list = cz1Var.l;
        List list2 = cz1Var.k;
        str.getClass();
        str2.getClass();
        List listA = a(cz1Var);
        ListIterator listIterator = listA.listIterator(listA.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (b(cz1Var, (zy1) objPrevious));
        zy1 zy1Var = (zy1) objPrevious;
        if (zy1Var instanceof xy1) {
            List list3 = ((xy1) zy1Var).c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                j32 j32Var = (j32) obj;
                if (!(j32Var instanceof u22) && j32Var != f32.a) {
                    arrayList.add(obj);
                }
            }
            return zs2.P(arrayList, "\n", null, null, new vx1(16), 30);
        }
        boolean zD = x16.d(zy1Var, ry1.a);
        r20 r20Var = w16.A1;
        r20 r20Var2 = w16.G1;
        if (zD) {
            if (list2.isEmpty()) {
                return list.isEmpty() ? w16.F1.a() : r20Var.a();
            }
            return r20Var2.a();
        }
        if (zy1Var instanceof uy1) {
            return ((uy1) zy1Var).c.a();
        }
        if (x16.d(zy1Var, yy1.a)) {
            if (str4.length() > 0) {
                return str4;
            }
            if (list2.isEmpty()) {
                return list.isEmpty() ? "" : r20Var.a();
            }
            return r20Var2.a();
        }
        if (x16.d(zy1Var, sy1.a)) {
            return w16.N1.a();
        }
        if (x16.d(zy1Var, ty1.a)) {
            bh bhVar = cz1Var.C;
            return bhVar != null ? bh.a(bhVar, str) : "";
        }
        if (x16.d(zy1Var, vy1.a)) {
            u5b u5bVar = cz1Var.K;
            return (u5bVar == null || (str3 = u5bVar.b) == null) ? "" : str3;
        }
        if (x16.d(zy1Var, wy1.a)) {
            co2 co2Var = cz1Var.h;
            return co2Var != null ? co2Var.a(str2) : "";
        }
        if (zy1Var == null) {
            return "";
        }
        d21.g();
        return null;
    }
}
