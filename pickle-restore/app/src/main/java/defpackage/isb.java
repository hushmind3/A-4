package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class isb {
    public final gp0 a;
    public final isb b;
    public final String c;
    public final androidx.compose.runtime.MutableState<Object> d;
    public final androidx.compose.runtime.MutableState<Object> e;
    public final androidx.compose.runtime.MutableLongState f = j.d(0);
    public final androidx.compose.runtime.MutableLongState g = j.d(Long.MIN_VALUE);
    public final androidx.compose.runtime.MutableState<Object> h;
    public final SnapshotStateList i;
    public final SnapshotStateList j;
    public final androidx.compose.runtime.MutableState<Object> k;
    public final xz3 l;

    public isb(gp0 gp0Var, isb isbVar, String str) {
        this.a = gp0Var;
        this.b = isbVar;
        this.c = str;
        this.d = j.f(gp0Var.u());
        this.e = j.f(new gsb(gp0Var.u(), gp0Var.u()));
        Boolean bool = Boolean.FALSE;
        this.h = j.f(bool);
        this.i = new SnapshotStateList();
        this.j = new SnapshotStateList();
        this.k = j.f(bool);
        this.l = lra.b(new csb(this, 1));
        gp0Var.a0(this);
    }

    public final void a(Object obj, Composer composer, int i) {
        int i2;
        f95 f95Var = (f95) composer;
        f95Var.g0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? f95Var.g(obj) : f95Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= f95Var.g(this) ? 32 : 16;
        }
        int i3 = 0;
        if (!f95Var.V(i2 & 1, (i2 & 19) != 18)) {
            f95Var.Y();
        } else if (g()) {
            f95Var.e0(467722849);
            f95Var.q(false);
        } else {
            f95Var.e0(466062241);
            p(obj);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object objS = f95Var.S();
            aj5 aj5Var = h23.a;
            if (z || objS == aj5Var) {
                objS = lra.b(new csb(this, i3));
                f95Var.o0(objS);
            }
            if (((Boolean) ((r0b) objS).getValue()).booleanValue()) {
                f95Var.e0(466470356);
                Object objS2 = f95Var.S();
                if (objS2 == aj5Var) {
                    objS2 = jee.k(f95Var);
                    f95Var.o0(objS2);
                }
                kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) objS2;
                boolean zI = f95Var.i(ye3Var) | (i4 == 32);
                Object objS3 = f95Var.S();
                if (zI || objS3 == aj5Var) {
                    objS3 = new v4b(19, ye3Var, this);
                    f95Var.o0(objS3);
                }
                jee.b(ye3Var, this, (Function1) objS3, f95Var);
                f95Var.q(false);
            } else {
                f95Var.e0(467712929);
                f95Var.q(false);
            }
            f95Var.q(false);
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ke8(this, obj, i, 12);
        }
    }

    public final long b() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((gra) ((hsb) snapshotStateList.get(i)).z1).k());
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((isb) snapshotStateList2.get(i2)).b());
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            hsb hsbVar = (hsb) snapshotStateList.get(i);
            hsbVar.f = null;
            hsbVar.e = null;
            hsbVar.Y = false;
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((isb) snapshotStateList2.get(i2)).c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            if (((hsb) snapshotStateList.get(i)).e != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((isb) snapshotStateList2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        isb isbVar = this.b;
        return isbVar != null ? isbVar.e() : ((gra) this.f).k();
    }

    public final fsb f() {
        return (fsb) ((jra) this.e).getValue();
    }

    public final boolean g() {
        return ((Boolean) ((jra) this.k).getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        androidx.compose.runtime.MutableLongState lq7Var = this.g;
        long jK = ((gra) lq7Var).k();
        gp0 gp0Var = this.a;
        if (jK == Long.MIN_VALUE) {
            ((gra) lq7Var).m(j);
            ((jra) ((androidx.compose.runtime.MutableState<Object>) gp0Var.a)).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((jra) ((androidx.compose.runtime.MutableState<Object>) gp0Var.a)).getValue()).booleanValue()) {
            ((jra) ((androidx.compose.runtime.MutableState<Object>) gp0Var.a)).setValue(Boolean.TRUE);
        }
        ((jra) this.h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            hsb hsbVar = (hsb) snapshotStateList.get(i);
            androidx.compose.runtime.MutableState<Object> lr7Var = hsbVar.g;
            androidx.compose.runtime.MutableState<Object> lr7Var2 = hsbVar.g;
            if (!((Boolean) ((jra) lr7Var).getValue()).booleanValue()) {
                long jB = z ? hsbVar.c().b() : j;
                hsbVar.g(hsbVar.c().f(jB));
                hsbVar.y1 = hsbVar.c().d(jB);
                if (hsbVar.c().e(jB)) {
                    ((jra) lr7Var2).setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ((jra) lr7Var2).getValue()).booleanValue()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            isb isbVar = (isb) snapshotStateList2.get(i2);
            androidx.compose.runtime.MutableState<Object> lr7Var3 = isbVar.d;
            gp0 gp0Var2 = isbVar.a;
            if (!x16.d(((jra) lr7Var3).getValue(), gp0Var2.u())) {
                isbVar.h(j, z);
            }
            if (!x16.d(((jra) isbVar.d).getValue(), gp0Var2.u())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        ((gra) this.g).m(Long.MIN_VALUE);
        gp0 gp0Var = this.a;
        if (gp0Var instanceof pr7) {
            ((pr7) gp0Var).Y(((jra) this.d).getValue());
        }
        n(0L);
        ((jra) ((androidx.compose.runtime.MutableState<Object>) gp0Var.a)).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((isb) snapshotStateList.get(i)).i();
        }
    }

    public final void j(float f) {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            hsb hsbVar = (hsb) snapshotStateList.get(i);
            hsbVar.getClass();
            if (f == -4.0f || f == -5.0f) {
                reb rebVar = hsbVar.f;
                if (rebVar != null) {
                    hsbVar.c().h(rebVar.c);
                    hsbVar.e = null;
                    hsbVar.f = null;
                }
                Object obj = f == -4.0f ? hsbVar.c().d : hsbVar.c().c;
                hsbVar.c().h(obj);
                hsbVar.c().i(obj);
                hsbVar.g(obj);
                ((gra) hsbVar.z1).m(hsbVar.c().b());
            } else {
                hsbVar.X.m(f);
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((isb) snapshotStateList2.get(i2)).j(f);
        }
    }

    public final void k(Object obj, Object obj2) {
        ((gra) this.g).m(Long.MIN_VALUE);
        gp0 gp0Var = this.a;
        ((jra) ((androidx.compose.runtime.MutableState<Object>) gp0Var.a)).setValue(Boolean.FALSE);
        boolean zG = g();
        androidx.compose.runtime.MutableState<Object> lr7Var = this.d;
        if (!zG || !x16.d(gp0Var.u(), obj) || !x16.d(((jra) lr7Var).getValue(), obj2)) {
            if (!x16.d(gp0Var.u(), obj) && (gp0Var instanceof pr7)) {
                ((pr7) gp0Var).Y(obj);
            }
            ((jra) lr7Var).setValue(obj2);
            ((jra) this.k).setValue(Boolean.TRUE);
            ((jra) this.e).setValue(new gsb(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.j;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            isb isbVar = (isb) snapshotStateList.get(i);
            isbVar.getClass();
            if (isbVar.g()) {
                isbVar.k(isbVar.a.u(), ((jra) isbVar.d).getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this.i;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((hsb) snapshotStateList2.get(i2)).f(0L);
        }
    }

    public final void l(long j) {
        androidx.compose.runtime.MutableLongState lq7Var = this.g;
        if (((gra) lq7Var).k() == Long.MIN_VALUE) {
            ((gra) lq7Var).m(j);
        }
        n(j);
        ((jra) this.h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((hsb) snapshotStateList.get(i)).f(j);
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            isb isbVar = (isb) snapshotStateList2.get(i2);
            if (!x16.d(((jra) isbVar.d).getValue(), isbVar.a.u())) {
                isbVar.l(j);
            }
        }
    }

    public final void m(i8a i8aVar) {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            hsb hsbVar = (hsb) snapshotStateList.get(i);
            androidx.compose.runtime.MutableState<Object> lr7Var = hsbVar.Z;
            if (!x16.d(hsbVar.c().c, hsbVar.c().d)) {
                hsbVar.f = hsbVar.c();
                hsbVar.e = i8aVar;
            }
            jra jraVar = (jra) lr7Var;
            ((jra) hsbVar.d).setValue(new reb(hsbVar.B1, hsbVar.a, jraVar.getValue(), jraVar.getValue(), hsbVar.y1.c()));
            ((gra) hsbVar.z1).m(hsbVar.c().b());
            hsbVar.Y = true;
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((isb) snapshotStateList2.get(i2)).m(i8aVar);
        }
    }

    public final void n(long j) {
        if (this.b == null) {
            ((gra) this.f).m(j);
        }
    }

    public final void o() {
        reb rebVar;
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            hsb hsbVar = (hsb) snapshotStateList.get(i);
            i8a i8aVar = hsbVar.e;
            if (i8aVar != null && (rebVar = hsbVar.f) != null) {
                long j = ic7.j(i8aVar.g * ((double) i8aVar.d));
                Object objF = rebVar.f(j);
                if (hsbVar.Y) {
                    hsbVar.c().i(objF);
                }
                hsbVar.c().h(objF);
                ((gra) hsbVar.z1).m(hsbVar.c().b());
                if (hsbVar.X.k() == -2.0f || hsbVar.Y) {
                    hsbVar.g(objF);
                } else {
                    hsbVar.f(hsbVar.C1.e());
                }
                if (j >= i8aVar.g) {
                    hsbVar.e = null;
                    hsbVar.f = null;
                } else {
                    i8aVar.c = false;
                }
            }
        }
        SnapshotStateList snapshotStateList2 = this.j;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((isb) snapshotStateList2.get(i2)).o();
        }
    }

    public final void p(Object obj) {
        androidx.compose.runtime.MutableState<Object> lr7Var = this.d;
        jra jraVar = (jra) lr7Var;
        if (x16.d(jraVar.getValue(), obj)) {
            return;
        }
        ((jra) this.e).setValue(new gsb(jraVar.getValue(), obj));
        gp0 gp0Var = this.a;
        if (!x16.d(gp0Var.u(), jraVar.getValue())) {
            gp0Var.Y(jraVar.getValue());
        }
        ((jra) lr7Var).setValue(obj);
        if (((gra) this.g).k() == Long.MIN_VALUE) {
            ((jra) this.h).setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((hsb) snapshotStateList.get(i)).X.m(-2.0f);
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((hsb) snapshotStateList.get(i)) + ", ";
        }
        return str;
    }
}
