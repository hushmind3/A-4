package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class h78 extends a3 implements RandomAccess {
    public final j41[] a;
    public final int[] b;

    public h78(j41[] j41VarArr, int[] iArr) {
        this.a = j41VarArr;
        this.b = iArr;
    }

    @Override // defpackage.z1
    public final int a() {
        return this.a.length;
    }

    @Override // defpackage.z1, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof j41) {
            return super.contains((j41) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.a[i];
    }

    @Override // defpackage.a3, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof j41) {
            return super.indexOf((j41) obj);
        }
        return -1;
    }

    @Override // defpackage.a3, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof j41) {
            return super.lastIndexOf((j41) obj);
        }
        return -1;
    }
}
