package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bea {
    public static final List j = Arrays.asList(1, 5, 3);
    public final ArrayList a;
    public final zi0 b;
    public final List c;
    public final List d;
    public final List e;
    public final zda f;
    public final ci1 g;
    public final int h;
    public final InputConfiguration i;

    public bea(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ci1 ci1Var, zda zdaVar, InputConfiguration inputConfiguration, int i, zi0 zi0Var) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = zdaVar;
        this.g = ci1Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = zi0Var;
    }

    public static bea a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        uq7 uq7VarD = uq7.d();
        ArrayList arrayList5 = new ArrayList();
        or7 or7VarA = or7.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        j78 j78VarB = j78.b(uq7VarD);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        tdb tdbVar = tdb.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = or7VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new bea(arrayList, arrayList2, arrayList3, arrayList4, new ci1(arrayList6, j78VarB, -1, arrayList7, new tdb(arrayMap)), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            zi0 zi0Var = (zi0) obj;
            arrayList.add(zi0Var.a);
            Iterator it = zi0Var.b.iterator();
            while (it.hasNext()) {
                arrayList.add((pu3) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
