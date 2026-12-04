package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class u2b implements AutoCloseable {
    public final ArrayList X;
    public final ld1 a;
    public final LinkedHashMap b;
    public final List c;
    public final LinkedHashMap d;
    public final y87 e;
    public final List f;
    public final ArrayList g;
    public static final o80 Y = w5d.g(0);
    public static final o80 Z = w5d.g(0);
    public static final o80 y1 = w5d.g(0);
    public static final o80 z1 = w5d.g(0);
    public static final o80 A1 = w5d.g(0);
    public static final List B1 = at2.k(gr2.z1, gr2.A1);
    public static final wt8 C1 = new wt8(11);
    public static final List D1 = at2.k(new o2b(0), new o2b(34));
    public static final wt8 E1 = new wt8(12);

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0166  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [x88] */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [vj4] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public u2b(le1 le1Var, ld1 ld1Var, wo7 wo7Var, ny3 ny3Var) {
        boolean z;
        ld1 ld1Var2;
        ArrayList arrayList;
        gr2 gr2Var;
        Object r15;
        x88 x88Var;
        Integer num;
        le1Var.getClass();
        ny3Var.getClass();
        this.a = ld1Var;
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (ld1Var.h == 0) {
            le1.o.getClass();
            if (ke1.c(le1Var)) {
                z = false;
            } else {
                CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                key.getClass();
                da1 da1Var = (da1) le1Var;
                Integer num2 = (Integer) da1Var.d(key);
                if ((num2 != null && num2.intValue() == 0) || ((num = (Integer) da1Var.d(key)) != null && num.intValue() == 4)) {
                    z = false;
                } else {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = ld1Var.c.iterator();
        while (true) {
            gr2 gr2Var2 = null;
            if (!it.hasNext()) {
                Iterator it2 = this.a.b.iterator();
                while (it2.hasNext()) {
                    ng1 ng1Var = (ng1) it2.next();
                    for (z88 z88Var : ng1Var.a) {
                        if (!linkedHashMap.containsKey(z88Var)) {
                            o80 o80Var = z1;
                            o80Var.getClass();
                            int iIncrementAndGet = o80.b.incrementAndGet(o80Var);
                            Size size = z88Var.a;
                            int i = z88Var.b;
                            String str = z88Var.c;
                            String str2 = str == null ? this.a.a : str;
                            Integer num3 = (Integer) linkedHashMap3.get(ng1Var);
                            if (z) {
                                if (z88Var instanceof x88) {
                                    x88Var = (x88) z88Var;
                                } else {
                                    r15 = gr2Var2;
                                }
                                if (r15 != null) {
                                    r15 = x88Var;
                                    gr2Var = ((x88) r15).i;
                                } else {
                                    r15 = x88Var;
                                    gr2Var = gr2Var2;
                                }
                            } else {
                                r15 = x88Var;
                                gr2Var = gr2Var2;
                            }
                            s2b s2bVar = new s2b(iIncrementAndGet, size, i, str2, num3, gr2Var, z88Var.d, z88Var.e, z88Var.f, z88Var.g, z88Var.h);
                            linkedHashMap.put(z88Var, s2bVar);
                            arrayList2.add(s2bVar);
                            it2 = it2;
                            gr2Var2 = null;
                        }
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                int size2 = this.a.b.size();
                int i2 = 0;
                while (true) {
                    ld1Var2 = this.a;
                    if (i2 >= size2) {
                        break;
                    }
                    ng1 ng1Var2 = (ng1) ld1Var2.b.get(i2);
                    List list = ng1Var2.a;
                    ArrayList arrayList4 = new ArrayList(at2.e(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Object obj = linkedHashMap.get((z88) it3.next());
                        obj.getClass();
                        s2b s2bVar2 = (s2b) obj;
                        o80 o80Var2 = Z;
                        o80Var2.getClass();
                        t2b t2bVar = new t2b(o80.b.incrementAndGet(o80Var2), s2bVar2.c, s2bVar2.f, s2bVar2.h, s2bVar2.g, s2bVar2.i, s2bVar2.j, s2bVar2.b, s2bVar2.d);
                        linkedHashMap4.put(t2bVar, s2bVar2);
                        arrayList4.add(t2bVar);
                        size2 = size2;
                    }
                    int i3 = size2;
                    o80 o80Var3 = Y;
                    o80Var3.getClass();
                    og1 og1Var = new og1(o80.b.incrementAndGet(o80Var3), arrayList4);
                    linkedHashMap2.put(ng1Var2, og1Var);
                    arrayList3.add(og1Var);
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj2 = arrayList4.get(i4);
                        i4++;
                        t2b t2bVar2 = (t2b) obj2;
                        t2bVar2.getClass();
                        t2bVar2.j = og1Var;
                    }
                    Iterator it4 = ng1Var2.a.iterator();
                    while (it4.hasNext()) {
                        Object obj3 = linkedHashMap.get((z88) it4.next());
                        obj3.getClass();
                        ((s2b) obj3).l.add(og1Var);
                    }
                    i2++;
                    size2 = i3;
                }
                ArrayList arrayList5 = ld1Var2.d;
                if (arrayList5 != null) {
                    arrayList = new ArrayList(at2.e(arrayList5, 10));
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayList5.get(i5);
                        i5++;
                        av5 av5Var = (av5) obj4;
                        o80 o80Var4 = y1;
                        o80Var4.getClass();
                        int iIncrementAndGet2 = o80.b.incrementAndGet(o80Var4);
                        av5Var.getClass();
                        arrayList.add(new r2b(iIncrementAndGet2, av5Var.b));
                    }
                } else {
                    arrayList = vj4.a;
                }
                this.f = arrayList;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList3.size();
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList3.get(i6);
                    int i7 = i6 + 1;
                    ArrayList arrayList8 = ((og1) obj5).b;
                    if (arrayList8.isEmpty()) {
                        size5 = size5;
                        i7 = i7;
                        arrayList7.add(obj5);
                    } else {
                        int size6 = arrayList8.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                Object obj6 = arrayList8.get(i8);
                                i8++;
                                c98 c98Var = ((t2b) obj6).g;
                                if (c98Var == null ? false : c98.a(c98Var.a, 1L)) {
                                    arrayList6.add(obj5);
                                } else {
                                    size5 = size5;
                                    i7 = i7;
                                }
                            } else {
                                size5 = size5;
                                i7 = i7;
                                arrayList7.add(obj5);
                            }
                        }
                    }
                    size5 = size5;
                    i6 = i7;
                }
                if (arrayList6.isEmpty()) {
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    int size7 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size7) {
                        Object obj7 = arrayList3.get(i9);
                        i9++;
                        ArrayList arrayList11 = ((og1) obj7).b;
                        if (arrayList11.isEmpty()) {
                            arrayList10.add(obj7);
                            break;
                        }
                        int size8 = arrayList11.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size8) {
                                Object obj8 = arrayList11.get(i10);
                                i10++;
                                if (zs2.D(B1, ((t2b) obj8).h)) {
                                    arrayList9.add(obj7);
                                    break;
                                }
                            } else {
                                arrayList10.add(obj7);
                                break;
                                break;
                            }
                        }
                    }
                    if (arrayList9.isEmpty()) {
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = new ArrayList();
                        int size9 = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size9) {
                            Object obj9 = arrayList3.get(i11);
                            i11++;
                            ArrayList arrayList14 = ((og1) obj9).b;
                            if (!arrayList14.isEmpty()) {
                                int size10 = arrayList14.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size10) {
                                        Object obj10 = arrayList14.get(i12);
                                        i12++;
                                        if (D1.contains(new o2b(((t2b) obj10).c))) {
                                            arrayList12.add(obj9);
                                            break;
                                        }
                                    }
                                }
                            }
                            arrayList13.add(obj9);
                        }
                        if (!arrayList12.isEmpty()) {
                            arrayList3 = zs2.X(zs2.f0(arrayList12, E1), arrayList13);
                        }
                    } else {
                        arrayList3 = zs2.X(zs2.f0(arrayList9, C1), arrayList10);
                    }
                } else {
                    arrayList3 = zs2.X(arrayList6, arrayList7);
                }
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                int size11 = arrayList3.size();
                int i13 = 0;
                while (i13 < size11) {
                    Object obj11 = arrayList3.get(i13);
                    int i14 = i13 + 1;
                    ArrayList arrayList17 = ((og1) obj11).b;
                    if (arrayList17.isEmpty()) {
                        size11 = size11;
                        i14 = i14;
                        arrayList16.add(obj11);
                    } else {
                        int size12 = arrayList17.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 < size12) {
                                Object obj12 = arrayList17.get(i15);
                                i15++;
                                c98 c98Var2 = ((t2b) obj12).g;
                                if (c98Var2 == null ? false : c98.a(c98Var2.a, 3L)) {
                                    arrayList15.add(obj11);
                                } else {
                                    size11 = size11;
                                    i14 = i14;
                                }
                            } else {
                                size11 = size11;
                                i14 = i14;
                                arrayList16.add(obj11);
                            }
                        }
                    }
                    size11 = size11;
                    i13 = i14;
                }
                if (arrayList15.isEmpty()) {
                    ArrayList arrayList18 = new ArrayList();
                    ArrayList arrayList19 = new ArrayList();
                    int size13 = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size13) {
                        Object obj13 = arrayList3.get(i16);
                        int i17 = i16 + 1;
                        ArrayList arrayList20 = ((og1) obj13).b;
                        if (arrayList20.isEmpty()) {
                            size13 = size13;
                            i17 = i17;
                            arrayList19.add(obj13);
                        } else {
                            int size14 = arrayList20.size();
                            int i18 = 0;
                            while (true) {
                                if (i18 < size14) {
                                    Object obj14 = arrayList20.get(i18);
                                    i18++;
                                    d98 d98Var = ((t2b) obj14).i;
                                    if (d98Var == null ? false : d98.a(d98Var.a, 1L)) {
                                        arrayList18.add(obj13);
                                    } else {
                                        size13 = size13;
                                        i17 = i17;
                                    }
                                } else {
                                    size13 = size13;
                                    i17 = i17;
                                    arrayList19.add(obj13);
                                }
                            }
                        }
                        size13 = size13;
                        i16 = i17;
                    }
                    if (!arrayList18.isEmpty()) {
                        arrayList3 = zs2.X(arrayList19, arrayList18);
                    }
                } else {
                    arrayList3 = zs2.X(arrayList16, arrayList15);
                }
                this.g = arrayList3;
                ArrayList arrayList21 = new ArrayList(at2.e(arrayList3, 10));
                int size15 = arrayList3.size();
                int i19 = 0;
                while (i19 < size15) {
                    Object obj15 = arrayList3.get(i19);
                    i19++;
                    arrayList21.add(new v2b(((og1) obj15).a));
                }
                zs2.t0(arrayList21);
                this.b = linkedHashMap2;
                this.c = zs2.f0(arrayList2, new xc0(this, 12));
                this.d = linkedHashMap4;
                ArrayList arrayList22 = this.g;
                ArrayList arrayList23 = new ArrayList();
                int size16 = arrayList22.size();
                int i20 = 0;
                while (i20 < size16) {
                    Object obj16 = arrayList22.get(i20);
                    i20++;
                    et2.v(arrayList23, ((og1) obj16).b);
                }
                this.X = arrayList23;
                y87 y87Var = new y87();
                Iterator it5 = this.a.b.iterator();
                while (it5.hasNext()) {
                    ((ng1) it5.next()).getClass();
                }
                this.e = y87Var.b();
                return;
            }
            List<ng1> list2 = (List) it.next();
            if (list2.isEmpty()) {
                in3.j("Check failed.");
                throw null;
            }
            List list3 = this.a.b;
            ArrayList arrayList24 = new ArrayList();
            Iterator it6 = list3.iterator();
            while (it6.hasNext()) {
                et2.v(arrayList24, ((ng1) it6.next()).a);
            }
            ArrayList arrayList25 = new ArrayList();
            int size17 = arrayList24.size();
            for (int i21 = 0; i21 < size17; i21++) {
                arrayList24.get(i21);
            }
            ArrayList arrayList26 = new ArrayList();
            Iterator it7 = arrayList25.iterator();
            if (it7.hasNext()) {
                throw je3.i(it7);
            }
            o80 o80Var5 = A1;
            o80Var5.getClass();
            int iIncrementAndGet3 = o80.b.incrementAndGet(o80Var5);
            while (arrayList26.contains(Integer.valueOf(iIncrementAndGet3))) {
                iIncrementAndGet3 = o80.b.incrementAndGet(o80Var5);
            }
            for (ng1 ng1Var3 : list2) {
                if (linkedHashMap3.containsKey(ng1Var3)) {
                    in3.j("Check failed.");
                    throw null;
                }
                linkedHashMap3.put(ng1Var3, Integer.valueOf(iIncrementAndGet3));
            }
        }
    }

    public final og1 a(int i) {
        Object obj;
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            obj = arrayList.get(i2);
            i2++;
            if (((og1) obj).a == i) {
                return (og1) obj;
            }
        }
        obj = null;
        return (og1) obj;
    }

    public final ng1 c(int i) {
        Object next;
        Iterator it = this.b.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((og1) ((Map.Entry) next).getValue()).a != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (ng1) entry.getKey();
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        for (AutoCloseable autoCloseable : (a97) this.e.values()) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    zq9.b();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public final String toString() {
        return "StreamGraph(" + this.b + ')';
    }
}
