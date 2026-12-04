package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b45 extends xv4 {
    public final xv4 c;

    public b45(xv4 xv4Var) {
        xv4Var.getClass();
        this.c = xv4Var;
    }

    @Override // defpackage.xv4
    public final owa C(ne8 ne8Var) {
        ne8Var.getClass();
        return this.c.C(ne8Var);
    }

    @Override // defpackage.xv4
    public final pna a(ne8 ne8Var) {
        return this.c.a(ne8Var);
    }

    @Override // defpackage.xv4
    public final void c(ne8 ne8Var, ne8 ne8Var2) {
        ne8Var2.getClass();
        this.c.c(ne8Var, ne8Var2);
    }

    @Override // defpackage.xv4, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }

    @Override // defpackage.xv4
    public final void h(ne8 ne8Var) {
        ne8Var.getClass();
        this.c.h(ne8Var);
    }

    @Override // defpackage.xv4
    public final void i(ne8 ne8Var) {
        ne8Var.getClass();
        this.c.i(ne8Var);
    }

    @Override // defpackage.xv4
    public final List s(ne8 ne8Var) {
        ne8Var.getClass();
        List<ne8> listS = this.c.s(ne8Var);
        ArrayList arrayList = new ArrayList();
        for (ne8 ne8Var2 : listS) {
            ne8Var2.getClass();
            arrayList.add(ne8Var2);
        }
        dt2.s(arrayList);
        return arrayList;
    }

    public final String toString() {
        return j89.a(getClass()).g() + '(' + this.c + ')';
    }

    @Override // defpackage.xv4
    public final gv3 u(ne8 ne8Var) {
        ne8Var.getClass();
        gv3 gv3VarU = this.c.u(ne8Var);
        if (gv3VarU == null) {
            return null;
        }
        ne8 ne8Var2 = (ne8) gv3VarU.e;
        if (ne8Var2 == null) {
            return gv3VarU;
        }
        boolean z = gv3VarU.b;
        boolean z2 = gv3VarU.c;
        Long l = (Long) gv3VarU.f;
        Long l2 = (Long) gv3VarU.g;
        Long l3 = (Long) gv3VarU.h;
        Long l4 = (Long) gv3VarU.i;
        Map map = (Map) gv3VarU.d;
        map.getClass();
        return new gv3(z, z2, ne8Var2, l, l2, l3, l4, map);
    }

    @Override // defpackage.xv4
    public final da6 z(ne8 ne8Var) {
        return this.c.z(ne8Var);
    }
}
