package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class sb9 {
    public final List a;
    public final Map b;
    public final Map c;
    public final List d;
    public final oc9 e;
    public final zu5 f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ sb9(List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, oc9 oc9Var, int i) {
        int i2 = i & 2;
        wj4 wj4Var = wj4.a;
        this(list, i2 != 0 ? wj4Var : linkedHashMap, (i & 4) != 0 ? wj4Var : linkedHashMap2, (i & 8) != 0 ? vj4.a : arrayList, (i & 16) != 0 ? null : oc9Var, (zu5) null);
    }

    public final String toString() {
        String str;
        oc9 oc9Var = this.e;
        if (oc9Var == null) {
            str = "";
        } else {
            str = ", template=" + ((Object) oc9.b(oc9Var.a));
        }
        return "Request(streams=" + this.a + str + ")@" + Integer.toHexString(hashCode());
    }

    public sb9(List list, Map map, Map map2, List list2, oc9 oc9Var, zu5 zu5Var) {
        map.getClass();
        map2.getClass();
        list2.getClass();
        this.a = list;
        this.b = map;
        this.c = map2;
        this.d = list2;
        this.e = oc9Var;
        this.f = zu5Var;
    }
}
