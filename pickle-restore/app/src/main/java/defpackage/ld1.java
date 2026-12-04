package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ld1 {
    public final String a;
    public final List b;
    public final List c;
    public final ArrayList d;
    public final ng1 e;
    public final int f;
    public final Map g;
    public final int h;
    public final Map i;
    public final List j;
    public final List k;
    public final Map l;
    public final bj7 m;
    public final nd1 n;

    public ld1(String str, List list, List list2, ArrayList arrayList, ng1 ng1Var, int i, LinkedHashMap linkedHashMap, int i2, y87 y87Var, List list3, List list4, nd1 nd1Var) {
        bj7 bj7Var = new bj7();
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = arrayList;
        this.e = ng1Var;
        this.f = i;
        this.g = linkedHashMap;
        this.h = i2;
        this.i = y87Var;
        this.j = list3;
        this.k = list4;
        this.l = wj4.a;
        this.m = bj7Var;
        this.n = nd1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld1)) {
            return false;
        }
        ld1 ld1Var = (ld1) obj;
        return x16.d(this.a, ld1Var.a) && this.b.equals(ld1Var.b) && this.c.equals(ld1Var.c) && x16.d(this.d, ld1Var.d) && x16.d(this.e, ld1Var.e) && this.f == ld1Var.f && this.g.equals(ld1Var.g) && this.h == ld1Var.h && this.i.equals(ld1Var.i) && this.j.equals(ld1Var.j) && this.k.equals(ld1Var.k) && this.l.equals(ld1Var.l) && this.m.equals(ld1Var.m) && this.n.equals(ld1Var.n);
    }

    public final int hashCode() {
        int iB = ig0.b(ig0.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        ArrayList arrayList = this.d;
        int iHashCode = (iB + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ng1 ng1Var = this.e;
        return (this.n.hashCode() + ((this.m.hashCode() + x7b.j(this.l, ig0.b(ig0.b(x7b.j(this.i, qz3.c(1, qz3.c(this.h, x7b.j(this.g, qz3.c(this.f, (iHashCode + (ng1Var != null ? ng1Var.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31, this.j), 31, this.k), 29791)) * 31)) * 31;
    }

    public final String toString() {
        return "Config(camera=" + ((Object) yd1.b(this.a)) + ", streams=" + this.b + ", exclusiveStreamGroups=" + this.c + ", input=" + this.d + ", postviewStream=" + this.e + ", sessionTemplate=" + ((Object) oc9.b(this.f)) + ", sessionParameters=" + this.g + ", sessionMode=" + ((Object) ffe.c(this.h)) + ", defaultTemplate=" + ((Object) oc9.b(1)) + ", defaultParameters=" + this.i + ", defaultListeners=" + this.j + ", graphStateListeners=" + this.k + ", requiredParameters=" + this.l + ", cameraBackendId=" + ((Object) "null") + ", customCameraBackend=null, metadataTransform=" + this.m + ", flags=" + this.n + ", sessionColorSpace=" + ((Object) "null") + ')';
    }
}
