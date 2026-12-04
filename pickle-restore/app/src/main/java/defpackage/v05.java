package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class v05 extends w05 {
    public final /* synthetic */ Iterable[] a;

    public v05(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        u05 u05Var = new u05(this, this.a.length);
        c36 c36Var = new c36();
        c36Var.b = b36.e;
        c36Var.c = u05Var;
        return c36Var;
    }
}
