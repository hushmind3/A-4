package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface bd7 {
    default int a(o16 o16Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new oq3((xc7) list.get(i3), p16.b, t16.a, i2));
        }
        return d(new d26(o16Var, o16Var.getLayoutDirection()), arrayList, ha3.b(0, 0, 0, i, 7)).getWidth();
    }

    cd7 d(dd7 dd7Var, List list, long j);

    default int f(o16 o16Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new oq3((xc7) list.get(i3), p16.a, t16.a, i2));
        }
        return d(new d26(o16Var, o16Var.getLayoutDirection()), arrayList, ha3.b(0, 0, 0, i, 7)).getWidth();
    }

    default int g(o16 o16Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new oq3((xc7) list.get(i3), p16.b, t16.b, i2));
        }
        return d(new d26(o16Var, o16Var.getLayoutDirection()), arrayList, ha3.b(0, i, 0, 0, 13)).getHeight();
    }

    default int i(o16 o16Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new oq3((xc7) list.get(i3), p16.a, t16.b, i2));
        }
        return d(new d26(o16Var, o16Var.getLayoutDirection()), arrayList, ha3.b(0, i, 0, 0, 13)).getHeight();
    }
}
