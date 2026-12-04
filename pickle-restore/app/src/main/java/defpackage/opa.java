package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class opa implements n33, Iterable, ka6 {
    public int X;
    public HashMap Z;
    public int b;
    public int d;
    public int e;
    public boolean g;
    public bq7 y1;
    public int[] a = new int[0];
    public Object[] c = new Object[0];
    public final Object f = new Object();
    public ArrayList Y = new ArrayList();

    public final int a(b95 b95Var) {
        if (this.g) {
            p23.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!b95Var.a()) {
            kq8.a("Anchor refers to a group that was removed");
        }
        return b95Var.a;
    }

    public final void c() {
        this.Z = new HashMap();
    }

    public final npa f() {
        if (this.g) {
            in3.j("Cannot read while a writer is pending");
            return null;
        }
        this.e++;
        return new npa(this);
    }

    public final rpa h() {
        if (this.g) {
            p23.a("Cannot start a writer when another writer is pending");
        }
        if (this.e > 0) {
            p23.a("Cannot start a writer when a reader is pending");
        }
        this.g = true;
        this.X++;
        return new rpa(this);
    }

    public final boolean i(b95 b95Var) {
        int iC;
        return b95Var.a() && (iC = qpa.c(this.Y, b95Var.a, this.b)) >= 0 && x16.d(this.Y.get(iC), b95Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new yf5(this, 0, this.b);
    }

    public final h95 l(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.Z;
        if (map != null) {
            if (this.g) {
                p23.a("use active SlotWriter to crate an anchor for location instead");
            }
            b95 b95Var = (i < 0 || i >= (i2 = this.b) || (iC = qpa.c((arrayList = this.Y), i, i2)) < 0) ? null : (b95) arrayList.get(iC);
            if (b95Var != null) {
                return (h95) map.get(b95Var);
            }
        }
        return null;
    }
}
