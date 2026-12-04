package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class wz9 {
    public static final Set B = kotlin.collections.ArraysKt.toSet(new String[]{"contactAdd", "contactRegister", "addFriend"});
    public int A;
    public final iw3 a;
    public final MutableStateFlow<Object> b;
    public final StateFlow<Object> c;
    public Function1 d;
    public int e;
    public m57 f;
    public o43 g;
    public az h;
    public az i;
    public az j;
    public uy k;
    public az l;
    public s53 m;
    public s53 n;
    public o43 o;
    public t48 p;
    public di5 q;
    public final LinkedHashMap r;
    public float s;
    public ta4 t;
    public final MutableStateFlow<Object> u;
    public final StateFlow<Object> v;
    public ds9 w;
    public tz9 x;
    public final LinkedHashSet y;
    public final LinkedHashSet z;

    public wz9(iw3 iw3Var) {
        this.a = iw3Var;
        vj4 vj4Var = vj4.a;
        wj4 wj4Var = wj4.a;
        MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new vz9(vj4Var, "", "", false, 0.0d, 0.0d, null, false, wj4Var, wj4Var, false, wj4Var));
        this.b = v0bVarA;
        this.c = FlowKt.asStateFlow(v0bVarA);
        this.d = new us9(26);
        this.r = new LinkedHashMap();
        MutableStateFlow<Object> v0bVarA2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(null);
        this.u = v0bVarA2;
        this.v = FlowKt.asStateFlow(v0bVarA2);
        this.y = new LinkedHashSet();
        this.z = new LinkedHashSet();
    }

    public static boolean G(String str, rz9 rz9Var) {
        Collection<List> collectionValues = rz9Var.a.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (List list : collectionValues) {
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (x16.d(((pz9) it.next()).a, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        ArrayList arrayList = rz9Var.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                List list2 = ((qz9) obj).b;
                if (!list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (x16.d(((pz9) it2.next()).a, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x032a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    public static boolean K(wz9 wz9Var, ry9 ry9Var, t09 t09Var, Function1 function1, int i) {
        boolean z;
        boolean z2;
        Object objPrevious;
        ArrayList arrayListY;
        List list;
        Object objPrevious2;
        List list2;
        int i2;
        pz9 pz9Var;
        ArrayList arrayListY2;
        Object obj;
        t09 t09Var2 = (i & 2) != 0 ? t09.Declared : t09Var;
        Function1 function2 = (i & 4) != 0 ? null : function1;
        boolean z3 = true;
        boolean z4 = (i & 8) != 0;
        LinkedHashSet linkedHashSet = wz9Var.y;
        LinkedHashMap linkedHashMap = wz9Var.r;
        t09Var2.getClass();
        if (!wz9Var.b(ry9Var)) {
            if (function2 == null) {
                return false;
            }
            function2.invoke(null);
            return false;
        }
        sv2 sv2VarH = wz9Var.h();
        gv9 gv9VarD = ry9Var.d(sv2VarH);
        zx3 zx3Var = sv2VarH.e;
        wx3 wx3VarC = ry9Var.c(sv2VarH);
        if (t09Var2 == t09.Card) {
            z = true;
        } else if ((wx3VarC != null ? wx3VarC.a : null) == vx3.Card) {
            z = true;
        } else {
            z = false;
        }
        if (t09Var2 == t09.DrawerRoot && !z && wx3VarC != null && wx3VarC.e) {
            String strF = wx3VarC.g;
            if (strF != null && zx3Var != null) {
                ArrayList arrayList = zx3Var.b;
                if (arrayList.isEmpty()) {
                    strF = null;
                } else {
                    int size = arrayList.size();
                    int i3 = 0;
                    do {
                        if (i3 >= size) {
                            strF = null;
                            break;
                        }
                        obj = arrayList.get(i3);
                        i3++;
                    } while (!((yx3) obj).a.equals(strF));
                }
            } else {
                strF = null;
            }
            if (strF == null) {
                strF = wz9Var.f();
            }
            String str = strF;
            sv2 sv2VarH2 = wz9Var.h();
            gv9 gv9VarD2 = ry9Var.d(sv2VarH2);
            LinkedHashMap linkedHashMap2 = wz9Var.s().a;
            List list3 = (List) linkedHashMap2.get(str);
            if (list3 == null || (pz9Var = (pz9) zs2.J(list3)) == null || !pz9Var.f || !pz9Var.b.d(sv2VarH2).equals(gv9VarD2)) {
                pz9Var = null;
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                boolean z5 = z3;
                String str2 = (String) entry.getKey();
                List list4 = (List) entry.getValue();
                if (x16.d(str2, str)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list4) {
                        if (!x16.d(((pz9) obj2).a, pz9Var != null ? pz9Var.a : null)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(at2.e(arrayList2, 10));
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj3 = arrayList2.get(i4);
                        i4++;
                        arrayList3.add(((pz9) obj3).a);
                    }
                    et2.v(linkedHashSet2, arrayList3);
                } else {
                    Iterator it = list4.iterator();
                    int i5 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        pz9 pz9Var2 = (pz9) it.next();
                        if (pz9Var2.f || pz9Var2.b.d(sv2VarH2).equals(gv9VarD2)) {
                            break;
                        }
                        i5++;
                    }
                    if (i5 >= 0) {
                        List listE = zs2.E(list4, i5);
                        ArrayList arrayList4 = new ArrayList(at2.e(listE, 10));
                        Iterator it2 = listE.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(((pz9) it2.next()).a);
                        }
                        et2.v(linkedHashSet2, arrayList4);
                    }
                }
                z3 = z5;
            }
            boolean z6 = z3;
            ArrayList arrayListG = at2.g(linkedHashMap2.values());
            ArrayList arrayList5 = new ArrayList(at2.e(arrayListG, 10));
            int size3 = arrayListG.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj4 = arrayListG.get(i6);
                i6++;
                arrayList5.add(((pz9) obj4).a);
            }
            Set setT0 = zs2.t0(arrayList5);
            List listN = wz9Var.n();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : listN) {
                pz9 pz9Var3 = (pz9) obj5;
                if (!setT0.contains(pz9Var3.a) && pz9Var3.b != dx9.b) {
                    arrayList6.add(obj5);
                }
            }
            ArrayList arrayList7 = new ArrayList(at2.e(arrayList6, 10));
            int size4 = arrayList6.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj6 = arrayList6.get(i7);
                i7++;
                arrayList7.add(((pz9) obj6).a);
            }
            et2.v(linkedHashSet2, arrayList7);
            if (!linkedHashSet2.isEmpty()) {
                wz9Var.Q();
            }
            wz9Var.S();
            if (pz9Var != null) {
                String str3 = pz9Var.a;
                if (function2 != null) {
                    Function1 function3 = (Function1) linkedHashMap.remove(str3);
                    if (function3 != null) {
                        function3.invoke(null);
                    }
                    linkedHashMap.put(str3, function2);
                }
            }
            et2.v(wz9Var.z, linkedHashSet2);
            if (!linkedHashSet2.isEmpty()) {
                List listN2 = wz9Var.n();
                ArrayList arrayList8 = new ArrayList();
                for (Object obj7 : listN2) {
                    if (!linkedHashSet2.contains(((pz9) obj7).a)) {
                        arrayList8.add(obj7);
                    }
                }
                wz9Var.U(arrayList8);
            }
            wz9Var.V(str);
            if (pz9Var != null) {
                return false;
            }
            pz9 pz9Var4 = new pz9(ry9Var, str, false, false, true, 8);
            String str4 = pz9Var4.a;
            if (function2 != null) {
                linkedHashMap.put(str4, function2);
            }
            linkedHashSet.add(str4);
            Iterator it3 = wz9Var.n().iterator();
            int i8 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i8 = -1;
                    break;
                }
                if (yxc.a((pz9) it3.next())) {
                    break;
                }
                i8++;
            }
            List listN3 = wz9Var.n();
            if (i8 >= 0) {
                arrayListY2 = zs2.q0(listN3);
                arrayListY2.add(i8, pz9Var4);
            } else {
                arrayListY2 = zs2.Y(listN3, pz9Var4);
            }
            wz9Var.U(arrayListY2);
            return z6;
        }
        boolean z7 = t09Var2 == t09.Push && !z && wx3VarC != null && wx3VarC.e;
        if (z7) {
            List listN4 = wz9Var.n();
            ListIterator listIterator = listN4.listIterator(listN4.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious2 = null;
                    break;
                }
                objPrevious2 = listIterator.previous();
            } while (!((pz9) objPrevious2).b.d(sv2VarH).equals(gv9VarD));
            pz9 pz9Var5 = (pz9) objPrevious2;
            if (pz9Var5 == null) {
                list2 = null;
            } else {
                pz9 pz9Var6 = !x16.d(pz9Var5.c, wz9Var.f()) ? pz9Var5 : null;
                if (pz9Var6 != null) {
                    list2 = (List) wz9Var.s().a.get(pz9Var6.c);
                } else {
                    list2 = null;
                }
            }
            if (list2 == null) {
                z2 = z7;
                i2 = -1;
            } else {
                Iterator it4 = list2.iterator();
                i2 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        z2 = z7;
                        i2 = -1;
                        break;
                    }
                    z2 = z7;
                    if (x16.d(((pz9) it4.next()).a, pz9Var5.a)) {
                        break;
                    }
                    i2++;
                    z7 = z2;
                }
            }
            if (list2 != null && i2 >= 0) {
                List listE2 = zs2.E(list2, i2);
                ArrayList arrayList9 = new ArrayList(at2.e(listE2, 10));
                Iterator it5 = listE2.iterator();
                while (it5.hasNext()) {
                    arrayList9.add(((pz9) it5.next()).a);
                }
                Set setT1 = zs2.t0(arrayList9);
                List listN5 = wz9Var.n();
                ArrayList arrayList10 = new ArrayList();
                for (Object obj8 : listN5) {
                    if (!setT1.contains(((pz9) obj8).a)) {
                        arrayList10.add(obj8);
                    }
                }
                wz9Var.U(arrayList10);
            }
        } else {
            z2 = z7;
        }
        LinkedHashMap linkedHashMap3 = wz9Var.s().a;
        List listN6 = wz9Var.n();
        ListIterator listIterator2 = listN6.listIterator(listN6.size());
        do {
            if (!listIterator2.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator2.previous();
        } while (!((pz9) objPrevious).b.d(sv2VarH).equals(gv9VarD));
        pz9 pz9Var7 = (pz9) objPrevious;
        if (pz9Var7 == null) {
            wz9Var.Q();
            String str5 = wx3VarC != null ? wx3VarC.g : null;
            if (!z && !z2 && str5 != null && zx3Var != null) {
                ArrayList arrayList11 = zx3Var.b;
                if (!arrayList11.isEmpty()) {
                    int size5 = arrayList11.size();
                    int i9 = 0;
                    while (i9 < size5) {
                        Object obj9 = arrayList11.get(i9);
                        i9++;
                        if (((yx3) obj9).a.equals(str5)) {
                            ArrayList arrayListG2 = at2.g(linkedHashMap3.values());
                            ArrayList arrayList12 = new ArrayList(at2.e(arrayListG2, 10));
                            int size6 = arrayListG2.size();
                            int i10 = 0;
                            while (i10 < size6) {
                                Object obj10 = arrayListG2.get(i10);
                                i10++;
                                arrayList12.add(((pz9) obj10).a);
                            }
                            Set setT2 = zs2.t0(arrayList12);
                            wz9Var.S();
                            List<pz9> listN7 = wz9Var.n();
                            if (listN7 == null || !listN7.isEmpty()) {
                                for (pz9 pz9Var8 : listN7) {
                                    pz9Var8.getClass();
                                    if (!setT2.contains(pz9Var8.a) && pz9Var8.b != dx9.b) {
                                        List listN8 = wz9Var.n();
                                        ArrayList arrayList13 = new ArrayList();
                                        for (Object obj11 : listN8) {
                                            pz9 pz9Var9 = (pz9) obj11;
                                            pz9Var9.getClass();
                                            if (setT2.contains(pz9Var9.a) || pz9Var9.b == dx9.b) {
                                                arrayList13.add(obj11);
                                            }
                                        }
                                        wz9Var.U(arrayList13);
                                        break;
                                    }
                                }
                            }
                            wz9Var.V(str5);
                            pz9 pz9Var10 = new pz9(ry9Var, str5, false, false, false, 24);
                            if (function2 != null) {
                                linkedHashMap.put(pz9Var10.a, function2);
                            }
                            Iterator it6 = wz9Var.n().iterator();
                            int i11 = 0;
                            while (true) {
                                if (!it6.hasNext()) {
                                    i11 = -1;
                                    break;
                                }
                                if (yxc.a((pz9) it6.next())) {
                                    break;
                                }
                                i11++;
                            }
                            List listN9 = wz9Var.n();
                            if (i11 >= 0) {
                                arrayListY = zs2.q0(listN9);
                                arrayListY.add(i11, pz9Var10);
                            } else {
                                arrayListY = zs2.Y(listN9, pz9Var10);
                            }
                            wz9Var.U(arrayListY);
                            return true;
                        }
                    }
                }
            }
            pz9 pz9Var11 = new pz9(ry9Var, wz9Var.f(), z, z2, false, 16);
            String str6 = pz9Var11.a;
            if (function2 != null) {
                linkedHashMap.put(str6, function2);
            }
            if (!z4 && !G(str6, yxc.b(zs2.Y(wz9Var.n(), pz9Var11), sv2VarH))) {
                linkedHashSet.add(str6);
            }
            wz9Var.U(zs2.Y(wz9Var.n(), pz9Var11));
            return true;
        }
        String str7 = pz9Var7.c;
        String str8 = pz9Var7.a;
        List listN10 = wz9Var.n();
        ArrayList arrayList14 = new ArrayList();
        boolean z8 = false;
        for (Object obj12 : listN10) {
            if (z8) {
                arrayList14.add(obj12);
            } else if (x16.d(((pz9) obj12).a, str8)) {
                arrayList14.add(obj12);
                z8 = true;
            }
        }
        List listE3 = zs2.E(arrayList14, 1);
        if (!listE3.isEmpty()) {
            Iterator it7 = listE3.iterator();
            while (it7.hasNext()) {
                if (yxc.a((pz9) it7.next())) {
                    o43 o43Var = wz9Var.g;
                    if (o43Var == null) {
                        break;
                    }
                    o43Var.invoke();
                    break;
                }
            }
        }
        if (!x16.d(str7, wz9Var.f()) && (list = (List) linkedHashMap3.get(str7)) != null && !list.isEmpty()) {
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                if (x16.d(((pz9) it8.next()).a, str8)) {
                    wz9Var.V(str7);
                    break;
                }
            }
        }
        if (function2 != null) {
            Function1 function4 = (Function1) linkedHashMap.remove(str8);
            if (function4 != null) {
                function4.invoke(null);
            }
            linkedHashMap.put(str8, function2);
        }
        Iterator it9 = wz9Var.n().iterator();
        int i12 = 0;
        while (true) {
            if (!it9.hasNext()) {
                i12 = -1;
                break;
            }
            if (x16.d(((pz9) it9.next()).a, str8)) {
                break;
            }
            i12++;
        }
        if (i12 < 0 || i12 >= wz9Var.n().size() - 1) {
            return false;
        }
        List listSubList = wz9Var.n().subList(i12 + 1, wz9Var.n().size());
        ArrayList arrayList15 = new ArrayList();
        for (Object obj13 : listSubList) {
            if (!yxc.a((pz9) obj13)) {
                arrayList15.add(obj13);
            }
        }
        if (arrayList15.isEmpty()) {
            return false;
        }
        if (!yxc.a((pz9) zs2.Q(listSubList))) {
            wz9Var.Q();
        }
        ArrayList arrayList16 = new ArrayList(at2.e(arrayList15, 10));
        int size7 = arrayList15.size();
        int i13 = 0;
        while (i13 < size7) {
            Object obj14 = arrayList15.get(i13);
            i13++;
            arrayList16.add(((pz9) obj14).a);
        }
        Set setT3 = zs2.t0(arrayList16);
        List listN11 = wz9Var.n();
        ArrayList arrayList17 = new ArrayList();
        for (Object obj15 : listN11) {
            if (!setT3.contains(((pz9) obj15).a)) {
                arrayList17.add(obj15);
            }
        }
        wz9Var.U(arrayList17);
        return false;
    }

    public final boolean A() {
        return ((vz9) this.c.getValue()).h && u() != uz9.a;
    }

    public final boolean B() {
        if (E() && k()) {
            return true;
        }
        Collection collection = (Collection) s().a.get(f());
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    public final mb7 C() {
        mb7 mb7VarC = zs2.C(n());
        ArrayList arrayList = new ArrayList();
        Iterator it = mb7VarC.iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((gf9) it).b;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            if (!((pz9) objPrevious).d) {
                break;
            }
            arrayList.add(objPrevious);
        }
        return new mb7(arrayList);
    }

    public final ArrayList D() {
        ArrayList arrayListA = s().a(f());
        ArrayList arrayList = new ArrayList(at2.e(arrayListA, 10));
        int size = arrayListA.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            arrayList.add(((pz9) obj).b);
        }
        return arrayList;
    }

    public final boolean E() {
        return ((vz9) this.c.getValue()).e >= 600.0d;
    }

    public final boolean F(pz9 pz9Var) {
        wx3 wx3VarC = pz9Var.b.c(h());
        return (wx3VarC != null ? wx3VarC.k : null) != null;
    }

    public final void H() {
        MutableStateFlow<Object> v0bVar;
        Object value;
        do {
            v0bVar = this.b;
            value = v0bVar.getValue();
        } while (!v0bVar.compareAndSet(value, vz9.a((vz9) value, null, null, null, false, 0.0d, 0.0d, null, false, null, null, true, null, 3071)));
        uy uyVar = this.k;
        if (uyVar != null) {
            uyVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public final void I(String str, b bVar) {
        str.getClass();
        List listN = n();
        if (listN == null || !listN.isEmpty()) {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                if (x16.d(((pz9) it.next()).a, str)) {
                    if (str.equals(((pz9) zs2.Q(n())).a)) {
                        Q();
                    } else {
                        pz9 pz9VarP = p();
                        if (str.equals(pz9VarP != null ? pz9VarP.a : null)) {
                            Q();
                        }
                    }
                    Function1 function1 = (Function1) this.r.remove(str);
                    List listN2 = n();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listN2) {
                        if (!x16.d(((pz9) obj).a, str)) {
                            arrayList.add(obj);
                        }
                    }
                    U(arrayList);
                    if (function1 != null) {
                        function1.invoke(bVar);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void J(boolean z) {
        if (n().isEmpty()) {
            return;
        }
        Q();
        if (!z) {
            M(n());
            return;
        }
        S();
        List listN = n();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (!F((pz9) obj)) {
                arrayList.add(obj);
            }
        }
        M(arrayList);
    }

    public final void L(Function1 function1, boolean z) {
        pz9 pz9Var = (pz9) zs2.R(n());
        if (pz9Var != null && ((Boolean) function1.invoke(pz9Var.b)).booleanValue()) {
            Q();
        }
        if (z) {
            List listN = n();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listN) {
                if (!((Boolean) function1.invoke(((pz9) obj).b)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            U(arrayList);
            return;
        }
        List listN2 = n();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listN2) {
            if (((Boolean) function1.invoke(((pz9) obj2).b)).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        M(arrayList2);
    }

    public final void M(List list) {
        rz9 rz9VarS = s();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            pz9 pz9Var = (pz9) obj;
            if (!pz9Var.d && !G(pz9Var.a, rz9VarS)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(at2.e(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((pz9) obj2).a);
        }
        et2.v(this.z, arrayList2);
        ArrayList arrayList3 = new ArrayList(at2.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((pz9) it.next()).a);
        }
        Set setT0 = zs2.t0(arrayList3);
        List listN = n();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listN) {
            if (!setT0.contains(((pz9) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        U(arrayList4);
    }

    public final void N(ry9 ry9Var) {
        if (b(ry9Var)) {
            pz9 pz9VarP = p();
            if (pz9VarP == null) {
                String strF = f();
                wx3 wx3VarC = ry9Var.c(h());
                U(zs2.Y(n(), new pz9(ry9Var, strF, (wx3VarC != null ? wx3VarC.a : null) == vx3.Card, false, false, 24)));
                return;
            }
            ry9 ry9Var2 = ry9Var;
            List<pz9> listN = n();
            ArrayList arrayList = new ArrayList(at2.e(listN, 10));
            for (pz9 pz9Var : listN) {
                if (x16.d(pz9Var.a, pz9VarP.a)) {
                    ry9 ry9Var3 = ry9Var2;
                    String str = pz9Var.a;
                    String str2 = pz9Var.c;
                    boolean z = pz9Var.d;
                    boolean z2 = pz9Var.e;
                    boolean z3 = pz9Var.f;
                    str.getClass();
                    str2.getClass();
                    pz9Var = new pz9(str, ry9Var3, str2, z, z2, z3);
                    ry9Var2 = ry9Var3;
                }
                arrayList.add(pz9Var);
            }
            U(arrayList);
        }
    }

    public final void O(String str) {
        Object obj;
        zx3 zx3Var = h().e;
        if (zx3Var != null) {
            ArrayList arrayList = zx3Var.b;
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i);
                    i++;
                }
            } while (!((yx3) obj).b.equals(str));
            yx3 yx3Var = (yx3) obj;
            if (yx3Var == null) {
                return;
            }
            V(yx3Var.a);
        }
    }

    public final void P() {
        MutableStateFlow<Object> v0bVar;
        Object value;
        do {
            v0bVar = this.b;
            value = v0bVar.getValue();
        } while (!v0bVar.compareAndSet(value, vz9.a((vz9) value, null, null, null, false, 0.0d, 0.0d, null, false, null, null, false, null, 4087)));
        this.s = 0.0f;
        ta4 ta4Var = this.t;
        if (ta4Var != null) {
            ta4Var.c(false);
        }
    }

    public final void Q() {
        t48 t48Var = this.p;
        if (t48Var != null) {
            t48Var.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    public final void R(ds9 ds9Var) {
        MutableStateFlow<Object> v0bVar;
        Object value;
        Object ce9Var;
        Map map;
        ry9 ry9VarB;
        wx3 wx3VarC;
        Object obj;
        ds9Var.getClass();
        if (!n().isEmpty() || x().length() > 0) {
            return;
        }
        sv2 sv2VarH = h();
        zx3 zx3Var = sv2VarH.e;
        if (zx3Var == null) {
            this.w = ds9Var;
            return;
        }
        ArrayList arrayList = zx3Var.b;
        String str = ds9Var.a;
        if (str != null) {
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i);
                    i++;
                }
            } while (!((yx3) obj).b.equals(str));
            yx3 yx3Var = (yx3) obj;
            if (yx3Var != null) {
                V(yx3Var.a);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            int i3 = i2 + 1;
            yx3 yx3Var2 = (yx3) arrayList.get(i2);
            List<String> list = (List) ds9Var.b.get(yx3Var2.b);
            if (list != null) {
                boolean z = true;
                for (String str2 : list) {
                    ry9.a.getClass();
                    str2.getClass();
                    int iM = d4b.M(str2, ':', 0, 6);
                    String strSubstring = iM < 0 ? str2 : str2.substring(0, iM);
                    if (strSubstring.length() != 0) {
                        if (iM < 0) {
                            map = wj4.a;
                        } else {
                            try {
                                Object objE = kotlinx.serialization.json.Json.Default.parseToJsonElement(str2.substring(iM + 1));
                                ce9Var = objE instanceof c ? (c) objE : null;
                            } catch (Throwable th) {
                                ce9Var = new ce9(th);
                            }
                            if (ce9Var instanceof ce9) {
                                ce9Var = null;
                            }
                            map = (c) ce9Var;
                            if (map == null) {
                                ry9VarB = null;
                            }
                        }
                        ry9VarB = ex9.b(strSubstring, map, sv2VarH);
                    } else {
                        ry9VarB = null;
                    }
                    if (ry9VarB != null && (wx3VarC = ry9VarB.c(sv2VarH)) != null && wx3VarC.e) {
                        arrayList2.add(new pz9(ry9VarB, yx3Var2.a, false, false, z && ds9Var.c.contains(yx3Var2.b), 8));
                        z = false;
                    }
                }
            }
            i2 = i3;
        }
        if (!arrayList2.isEmpty()) {
            U(arrayList2);
        }
        if (ds9Var.e && m()) {
            do {
                v0bVar = this.b;
                value = v0bVar.getValue();
            } while (!v0bVar.compareAndSet(value, vz9.a((vz9) value, null, null, null, true, 0.0d, 0.0d, null, false, null, null, false, null, 4087)));
            this.s = 1.0f;
        }
    }

    public final void S() {
        List listN = n();
        if (listN == null || !listN.isEmpty()) {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                if (yxc.a((pz9) it.next())) {
                    o43 o43Var = this.g;
                    if (o43Var != null) {
                        o43Var.invoke();
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void T(float f, boolean z) {
        wz9 wz9Var = this;
        boolean z2 = z;
        if (z2 != wz9Var.l() && !z2) {
            wz9Var.Q();
        }
        while (true) {
            MutableStateFlow<Object> v0bVar = wz9Var.b;
            Object value = v0bVar.getValue();
            if (v0bVar.compareAndSet(value, vz9.a((vz9) value, null, null, null, z2, 0.0d, 0.0d, null, false, null, null, false, null, 4087))) {
                break;
            }
            wz9Var = this;
            z2 = z;
        }
        this.s = z2 ? 1.0f : 0.0f;
        ta4 ta4Var = this.t;
        if (ta4Var != null) {
            androidx.compose.runtime.MutableState<Object> lr7Var = ta4Var.f;
            float fA = ta4Var.a();
            float f2 = z2 ? 1.0f : 0.0f;
            ta4Var.d = f2;
            ta4Var.d(z2);
            if (z2 && !ta4Var.b()) {
                ((androidx.compose.runtime.MutableState<Object>) lr7Var).setValue(Boolean.TRUE);
            }
            float fAbs = Math.abs(f2 - fA) * ta4Var.i;
            if (!ta4Var.l || fAbs < ta4Var.j * 0.5f) {
                ta4Var.e.m(f2);
                if (z || !ta4Var.b()) {
                    return;
                }
                ((androidx.compose.runtime.MutableState<Object>) lr7Var).setValue(Boolean.FALSE);
                return;
            }
            float f3 = f;
            if (!z2) {
                f3 = -f3;
            }
            float f4 = f3 / fAbs;
            float f5 = ra4.d;
            ta4Var.k = qce.f(ta4Var.b, null, null, new sa4(fA, f2, Math.min(f4, f5), new gya(1.0f, f5 * f5, Float.valueOf(0.5f / ta4Var.i)), ta4Var, z, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01b2 A[EDGE_INSN: B:87:0x01b2->B:88:0x01b5 BREAK  A[LOOP:6: B:61:0x0161->B:157:?]] */
    public final void U(ArrayList arrayList) {
        List<pz9> list;
        Set set;
        pz9 pz9Var;
        wz9 wz9Var;
        az azVar;
        boolean z;
        Object obj;
        s53 s53Var;
        Function1 function1;
        wz9 wz9Var2 = this;
        List listN = wz9Var2.n();
        if (x16.d(listN, arrayList)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(at2.e(arrayList, 10));
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((pz9) obj2).a);
        }
        Set setT0 = zs2.t0(arrayList2);
        while (true) {
            MutableStateFlow<Object> v0bVar = wz9Var2.b;
            Object value = v0bVar.getValue();
            list = listN;
            vz9 vz9Var = (vz9) value;
            Map map = vz9Var.i;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (setT0.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            set = setT0;
            if (v0bVar.compareAndSet(value, vz9.a(vz9Var, arrayList, null, null, false, 0.0d, 0.0d, null, false, linkedHashMap, null, false, null, 3838))) {
                break;
            }
            z2 = false;
            wz9Var2 = this;
            listN = list;
            setT0 = set;
        }
        if (list == null || !list.isEmpty()) {
            for (pz9 pz9Var2 : list) {
                pz9Var2.getClass();
                if (pz9Var2.b.a().equals("friendRequests")) {
                    if (arrayList.isEmpty()) {
                        H();
                        break;
                    }
                    int size2 = arrayList.size();
                    int i2 = 0;
                    do {
                        if (i2 >= size2) {
                            H();
                            break;
                        }
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        pz9Var = (pz9) obj3;
                        pz9Var.getClass();
                    } while (!pz9Var.b.a().equals("friendRequests"));
                    break;
                }
            }
        }
        wz9Var = this;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pz9 pz9Var3 = (pz9) it.next();
                pz9Var3.getClass();
                String strA = pz9Var3.b.a();
                Set set2 = B;
                if (!set2.contains(strA)) {
                    continue;
                }
                boolean foundInNewList = false;
                if (!arrayList.isEmpty()) {
                    int size3 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        pz9 pz9Var4 = (pz9) obj4;
                        pz9Var4.getClass();
                        if (set2.contains(pz9Var4.b.a())) {
                            foundInNewList = true;
                            break;
                        }
                    }
                }
                if (!foundInNewList) {
                    az azVar2 = wz9Var.h;
                    if (azVar2 != null) {
                        azVar2.invoke();
                    }
                }
                break;
            }
        }
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ry9 ry9Var = ((pz9) it2.next()).b;
                ry9Var.getClass();
                if ((ry9Var instanceof my9) || (ry9Var instanceof tx9) || (ry9Var instanceof cy9) || (ry9Var instanceof ny9)) {
                    boolean foundInNewList = false;
                    if (!arrayList.isEmpty()) {
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj5 = arrayList.get(i4);
                            i4++;
                            ry9 ry9Var2 = ((pz9) obj5).b;
                            ry9Var2.getClass();
                            if ((ry9Var2 instanceof my9) || (ry9Var2 instanceof tx9) || (ry9Var2 instanceof cy9) || (ry9Var2 instanceof ny9)) {
                                foundInNewList = true;
                                break;
                            }
                        }
                    }
                    if (!foundInNewList) {
                        azVar = wz9Var.l;
                        if (azVar != null) {
                            azVar.invoke();
                        }
                    }
                    break;
                }
            }
        }
        boolean z3 = true;
        if (list != null && list.isEmpty()) {
            z = false;
        } else {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (((pz9) it3.next()).b == jw9.b) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            z3 = false;
        } else {
            int size5 = arrayList.size();
            int i5 = 0;
            do {
                if (i5 >= size5) {
                    z3 = false;
                    break;
                } else {
                    obj = arrayList.get(i5);
                    i5++;
                }
            } while (((pz9) obj).b != jw9.b);
        }
        if (!z && z3) {
            s53 s53Var2 = wz9Var.m;
            if (s53Var2 != null) {
                s53Var2.invoke();
            }
        } else if (z && !z3 && (s53Var = wz9Var.n) != null) {
            s53Var.invoke();
        }
        LinkedHashMap linkedHashMap2 = wz9Var.r;
        for (String str : zs2.o0(linkedHashMap2.keySet())) {
            Set set3 = set;
            if (!set3.contains(str) && (function1 = (Function1) linkedHashMap2.remove(str)) != null) {
                function1.invoke(null);
            }
            set = set3;
        }
        if (wz9Var.s > 0.0f && !wz9Var.m()) {
            wz9Var.T(0.0f, false);
        }
        m57 m57Var = wz9Var.f;
        if (m57Var != null) {
            m57Var.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    public final void V(String str) {
        MutableStateFlow<Object> v0bVar;
        String str2;
        String str3;
        Object value;
        Object obj;
        Object obj2;
        List list;
        wz9 wz9Var = this;
        str.getClass();
        String strX = wz9Var.x();
        String str4 = str;
        if (str4.equals(strX)) {
            return;
        }
        while (true) {
            v0bVar = wz9Var.b;
            Object value2 = v0bVar.getValue();
            str2 = strX;
            if (v0bVar.compareAndSet(value2, vz9.a((vz9) value2, null, str4, null, false, 0.0d, 0.0d, null, false, null, null, false, null, 4093))) {
                break;
            }
            wz9Var = this;
            str4 = str;
            strX = str2;
        }
        String strA = a(str2);
        sv2 sv2VarH = h();
        String strA2 = a(str2);
        if (!x16.d(strA2, f()) && !yxc.g(sv2VarH, strA2) && (list = (List) s().a.get(strA2)) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(at2.e(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((pz9) it.next()).a);
            }
            Set setT0 = zs2.t0(arrayList);
            et2.v(this.z, setT0);
            List listN = n();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listN) {
                if (!setT0.contains(((pz9) obj3).a)) {
                    arrayList2.add(obj3);
                }
            }
            U(arrayList2);
        }
        if (!x16.d(strA, f())) {
            strA.getClass();
            zx3 zx3Var = h().e;
            int i = 0;
            String str5 = null;
            if (zx3Var != null) {
                ArrayList arrayList3 = zx3Var.b;
                int size = arrayList3.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = arrayList3.get(i2);
                        i2++;
                    }
                } while (!((yx3) obj2).a.equals(strA));
                yx3 yx3Var = (yx3) obj2;
                if (yx3Var != null) {
                    str3 = yx3Var.b;
                } else {
                    str3 = null;
                }
            } else {
                str3 = null;
            }
            if (x16.d(str3, "contacts")) {
                az azVar = this.i;
                if (azVar != null) {
                    azVar.invoke();
                }
            } else if (x16.d(str3, "friends")) {
                H();
                az azVar2 = this.j;
                if (azVar2 != null) {
                    azVar2.invoke();
                }
            }
            zx3 zx3Var2 = h().e;
            if (zx3Var2 != null) {
                ArrayList arrayList4 = zx3Var2.b;
                int size2 = arrayList4.size();
                while (true) {
                    if (i >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList4.get(i);
                    i++;
                    yx3 yx3Var2 = (yx3) obj;
                    if (yx3Var2.a.equals(strA) && yx3Var2.f) {
                        break;
                    }
                }
                yx3 yx3Var3 = (yx3) obj;
                if (yx3Var3 != null) {
                    str5 = yx3Var3.b;
                }
            }
            if (str5 == null) {
                do {
                    value = v0bVar.getValue();
                } while (!v0bVar.compareAndSet(value, vz9.a((vz9) value, null, null, strA, false, 0.0d, 0.0d, null, false, null, null, false, null, 4091)));
            }
            o43 o43Var = this.o;
            if (o43Var != null) {
                o43Var.invoke();
            }
            if (((vz9) this.c.getValue()).d && y()) {
                P();
            }
        }
        m57 m57Var = this.f;
        if (m57Var != null) {
            m57Var.invoke();
        }
    }

    public final boolean W(String str) {
        Object obj;
        zx3 zx3Var = h().e;
        int i = 0;
        if (zx3Var != null) {
            ArrayList arrayList = zx3Var.b;
            int size = arrayList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
            } while (!((yx3) obj).b.equals(str));
            yx3 yx3Var = (yx3) obj;
            if (yx3Var != null) {
                String str2 = yx3Var.a;
                LinkedHashMap linkedHashMap = s().a;
                ArrayList arrayListG = at2.g(linkedHashMap.values());
                ArrayList arrayList2 = new ArrayList(at2.e(arrayListG, 10));
                int size2 = arrayListG.size();
                while (i < size2) {
                    Object obj2 = arrayListG.get(i);
                    i++;
                    arrayList2.add(((pz9) obj2).a);
                }
                Set setT0 = zs2.t0(arrayList2);
                Iterable iterable = (List) linkedHashMap.get(str2);
                if (iterable == null) {
                    iterable = vj4.a;
                }
                ArrayList arrayList3 = new ArrayList(at2.e(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((pz9) it.next()).a);
                }
                Set setT1 = zs2.t0(arrayList3);
                cz czVar = new cz(4, setT0);
                List listN = n();
                if (listN == null || !listN.isEmpty()) {
                    Iterator it2 = listN.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Boolean) czVar.invoke(it2.next())).booleanValue()) {
                            }
                        } else if (!setT1.isEmpty()) {
                        }
                        Q();
                    }
                } else if (!setT1.isEmpty()) {
                    Q();
                }
                S();
                List listN2 = n();
                if (listN2 == null || !listN2.isEmpty()) {
                    Iterator it3 = listN2.iterator();
                    while (it3.hasNext()) {
                        if (((Boolean) czVar.invoke(it3.next())).booleanValue()) {
                            List listN3 = n();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : listN3) {
                                if (!((Boolean) czVar.invoke(obj3)).booleanValue()) {
                                    arrayList4.add(obj3);
                                }
                            }
                            U(arrayList4);
                            break;
                        }
                    }
                }
                if (!setT1.isEmpty()) {
                    List listN4 = n();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : listN4) {
                        if (!setT1.contains(((pz9) obj4).a)) {
                            arrayList5.add(obj4);
                        }
                    }
                    U(arrayList5);
                }
                V(str2);
                return true;
            }
        }
        return false;
    }

    public final void X() {
        int i = this.A - 1;
        if (i < 0) {
            i = 0;
        }
        this.A = i;
    }

    public final void Y(float f) {
        float fA = ra4.a(f);
        this.s = fA;
        ta4 ta4Var = this.t;
        if (ta4Var != null) {
            kotlinx.coroutines.Job wzaVar = ta4Var.k;
            if (wzaVar != null) {
                wzaVar.cancel(null);
            }
            ta4Var.k = null;
            if (!ta4Var.b()) {
                ((androidx.compose.runtime.MutableState<Object>) ta4Var.f).setValue(Boolean.TRUE);
            }
            ((androidx.compose.runtime.MutableState<Object>) ta4Var.h).setValue(Boolean.valueOf(fA > 0.0f));
            ta4Var.d = fA;
            ta4Var.e.m(fA);
        }
    }

    public final String a(String str) {
        zx3 zx3Var = h().e;
        if (zx3Var == null) {
            return "";
        }
        ArrayList arrayList = zx3Var.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((yx3) obj).a.equals(str)) {
                    return str;
                }
            }
        }
        return zx3Var.c;
    }

    public final boolean b(ry9 ry9Var) {
        return ((Boolean) this.d.invoke(ry9Var)).booleanValue();
    }

    public final void c() {
        if (l() || this.s > 0.0f) {
            T(0.0f, false);
        }
    }

    public final void d(float f, boolean z) {
        T(f, z && m());
    }

    public final yx3 e() {
        zx3 zx3Var = h().e;
        Object obj = null;
        if (zx3Var == null) {
            return null;
        }
        ArrayList arrayList = zx3Var.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            yx3 yx3Var = (yx3) obj2;
            if (yx3Var.a.equals(f()) && yx3Var.f) {
                obj = obj2;
                break;
            }
        }
        return (yx3) obj;
    }

    public final String f() {
        return a(x());
    }

    public final String g() {
        Object obj;
        zx3 zx3Var = h().e;
        if (zx3Var == null) {
            return "";
        }
        ArrayList arrayList = zx3Var.b;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((yx3) obj).a.equals(f()));
        yx3 yx3Var = (yx3) obj;
        return yx3Var != null ? yx3Var.b : "";
    }

    public final sv2 h() {
        return (sv2) this.a.j.getValue();
    }

    public final yx3 i() {
        sv2 sv2VarH = h();
        sv2VarH.getClass();
        zx3 zx3Var = sv2VarH.e;
        Object obj = null;
        if (zx3Var == null) {
            return null;
        }
        ArrayList arrayList = zx3Var.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            wx3 wx3Var = (wx3) sv2VarH.d.get(((yx3) obj2).b);
            if (wx3Var != null && wx3Var.m) {
                obj = obj2;
                break;
            }
        }
        return (yx3) obj;
    }

    public final boolean j() {
        yx3 yx3VarI = i();
        if (yx3VarI == null) {
            return false;
        }
        String str = yx3VarI.a;
        if (!x16.d(f(), str)) {
            return false;
        }
        Collection collection = (Collection) s().a.get(str);
        return collection == null || collection.isEmpty();
    }

    public final boolean k() {
        return hyc.f(h());
    }

    public final boolean l() {
        return ((vz9) this.c.getValue()).d;
    }

    public final boolean m() {
        ry9 ry9VarR = r();
        if (k() && !y() && C().isEmpty()) {
            return ry9VarR == null || o() || ry9VarR == dx9.b;
        }
        return false;
    }

    public final List n() {
        return ((vz9) this.c.getValue()).a;
    }

    public final boolean o() {
        pz9 pz9Var = (pz9) zs2.R(s().a(f()));
        return pz9Var != null && pz9Var.f;
    }

    public final pz9 p() {
        pz9 pz9Var = (pz9) zs2.R(C());
        return pz9Var == null ? (pz9) zs2.R(s().a(f())) : pz9Var;
    }

    public final String q() {
        ry9 ry9VarR = r();
        return ry9VarR != null ? ry9VarR.a() : g();
    }

    public final ry9 r() {
        return (ry9) zs2.R(D());
    }

    public final rz9 s() {
        List listN = n();
        sv2 sv2VarH = h();
        tz9 tz9Var = this.x;
        if (tz9Var != null && ((List) tz9Var.b) == listN && ((sv2) tz9Var.c) == sv2VarH) {
            return (rz9) tz9Var.d;
        }
        rz9 rz9VarB = yxc.b(listN, sv2VarH);
        this.x = new tz9(0, listN, sv2VarH, rz9VarB);
        return rz9VarB;
    }

    public final String t() {
        Object objPrevious;
        zx3 zx3Var;
        Object obj;
        ry9 ry9Var;
        if (j()) {
            yx3 yx3VarI = i();
            if (yx3VarI != null) {
                return yx3VarI.b;
            }
        } else {
            List listN = n();
            ListIterator listIterator = listN.listIterator(listN.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                ry9Var = ((pz9) objPrevious).b;
                ry9Var.getClass();
            } while (!(ry9Var instanceof cx9));
            pz9 pz9Var = (pz9) objPrevious;
            if (pz9Var != null && (zx3Var = h().e) != null) {
                ArrayList arrayList = zx3Var.b;
                int size = arrayList.size();
                int i = 0;
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                } while (!((yx3) obj).a.equals(pz9Var.c));
                yx3 yx3Var = (yx3) obj;
                if (yx3Var != null) {
                    return yx3Var.b;
                }
            }
        }
        return null;
    }

    public final uz9 u() {
        if (y()) {
            return z() ? uz9.c : uz9.b;
        }
        return uz9.a;
    }

    public final double v() {
        int iOrdinal = u().ordinal();
        if (iOrdinal == 0) {
            return 0.0d;
        }
        if (iOrdinal == 1) {
            float f = ra4.b;
            return 300.0d;
        }
        if (iOrdinal == 2) {
            float f2 = ra4.b;
            return 80.0d;
        }
        d21.g();
        return 0.0d;
    }

    public final ArrayList w() {
        List listN = n();
        ArrayList arrayList = new ArrayList(at2.e(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(((pz9) it.next()).b);
        }
        return arrayList;
    }

    public final String x() {
        return ((vz9) this.c.getValue()).b;
    }

    public final boolean y() {
        return E() && k() && !g().equals("home");
    }

    public final boolean z() {
        StateFlow<Object> s0bVar = this.c;
        Boolean bool = ((vz9) s0bVar.getValue()).g;
        if (bool != null) {
            return bool.booleanValue();
        }
        return ((vz9) s0bVar.getValue()).f < 700.0d;
    }
}
