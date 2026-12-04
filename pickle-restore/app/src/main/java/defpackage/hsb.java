package defpackage;

import androidx.compose.runtime.j;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hsb implements r0b {
    public boolean A1;
    public final gya B1;
    public final /* synthetic */ isb C1;
    public final cra X;
    public boolean Y;
    public final androidx.compose.runtime.MutableState<Object> Z;
    public final ztb a;
    public final androidx.compose.runtime.MutableState<Object> b;
    public final androidx.compose.runtime.MutableState<Object> c;
    public final androidx.compose.runtime.MutableState<Object> d;
    public i8a e;
    public reb f;
    public final androidx.compose.runtime.MutableState<Object> g;
    public iu y1;
    public final androidx.compose.runtime.MutableLongState z1;

    public hsb(isb isbVar, Object obj, iu iuVar, ztb ztbVar) {
        this.C1 = isbVar;
        this.a = ztbVar;
        androidx.compose.runtime.MutableState<Object> lr7VarF = j.f(obj);
        this.b = lr7VarF;
        Object objInvoke = null;
        androidx.compose.runtime.MutableState<Object> lr7VarF2 = j.f(apc.g(0.0f, 0.0f, null, 7));
        this.c = lr7VarF2;
        this.d = j.f(new reb((uw4) ((jra) lr7VarF2).getValue(), ztbVar, obj, ((jra) lr7VarF).getValue(), iuVar));
        this.g = j.f(Boolean.TRUE);
        this.X = j.b(-1.0f);
        this.Z = j.f(obj);
        this.y1 = iuVar;
        this.z1 = j.d(c().b());
        Float f = (Float) w9c.a.get(ztbVar);
        if (f != null) {
            float fFloatValue = f.floatValue();
            iu iuVar2 = (iu) ztbVar.a.invoke(obj);
            int iB = iuVar2.b();
            for (int i = 0; i < iB; i++) {
                iuVar2.e(i, fFloatValue);
            }
            objInvoke = this.a.b.invoke(iuVar2);
        }
        this.B1 = apc.g(0.0f, 0.0f, objInvoke, 3);
    }

    public final reb c() {
        return (reb) ((jra) this.d).getValue();
    }

    public final void f(long j) {
        if (this.X.k() == -1.0f) {
            this.A1 = true;
            if (x16.d(c().c, c().d)) {
                g(c().c);
            } else {
                g(c().f(j));
                this.y1 = c().d(j);
            }
        }
    }

    public final void g(Object obj) {
        ((jra) this.Z).setValue(obj);
    }

    @Override // defpackage.r0b
    public final Object getValue() {
        return ((jra) this.Z).getValue();
    }

    public final void h(Object obj, boolean z) {
        reb rebVar = this.f;
        Object obj2 = rebVar != null ? rebVar.c : null;
        jra jraVar = (jra) this.b;
        boolean zD = x16.d(obj2, jraVar.getValue());
        androidx.compose.runtime.MutableLongState lq7Var = this.z1;
        androidx.compose.runtime.MutableState<Object> lr7Var = this.d;
        uw4 uw4Var = this.B1;
        if (zD) {
            ((jra) lr7Var).setValue(new reb(uw4Var, this.a, obj, obj, this.y1.c()));
            this.Y = true;
            ((gra) lq7Var).m(c().b());
            return;
        }
        androidx.compose.runtime.MutableState<Object> lr7Var2 = this.c;
        if (!z || this.A1 || (((uw4) ((jra) lr7Var2).getValue()) instanceof gya)) {
            uw4Var = (uw4) ((jra) lr7Var2).getValue();
        }
        isb isbVar = this.C1;
        long jE = isbVar.e();
        androidx.compose.runtime.MutableState<Object> lr7Var3 = isbVar.h;
        ((jra) lr7Var).setValue(new reb(jE <= 0 ? uw4Var : new d0b(uw4Var, isbVar.e()), this.a, obj, jraVar.getValue(), this.y1));
        ((gra) lq7Var).m(c().b());
        this.Y = false;
        ((jra) lr7Var3).setValue(Boolean.TRUE);
        if (isbVar.g()) {
            SnapshotStateList snapshotStateList = isbVar.i;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                hsb hsbVar = (hsb) snapshotStateList.get(i);
                jMax = Math.max(jMax, ((gra) hsbVar.z1).k());
                hsbVar.f(0L);
            }
            ((jra) lr7Var3).setValue(Boolean.FALSE);
        }
    }

    public final void i(Object obj, Object obj2, uw4 uw4Var) {
        ((jra) this.b).setValue(obj2);
        ((jra) this.c).setValue(uw4Var);
        if (x16.d(c().d, obj) && x16.d(c().c, obj2)) {
            return;
        }
        h(obj, false);
    }

    public final void j(Object obj, uw4 uw4Var) {
        if (this.Y) {
            reb rebVar = this.f;
            if (x16.d(obj, rebVar != null ? rebVar.c : null)) {
                return;
            }
        }
        androidx.compose.runtime.MutableState<Object> lr7Var = this.b;
        boolean zD = x16.d(((jra) lr7Var).getValue(), obj);
        cra craVar = this.X;
        if (zD && craVar.k() == -1.0f) {
            return;
        }
        ((jra) lr7Var).setValue(obj);
        ((jra) this.c).setValue(uw4Var);
        Object value = craVar.k() == -3.0f ? obj : ((jra) this.Z).getValue();
        androidx.compose.runtime.MutableState<Object> lr7Var2 = this.g;
        h(value, !((Boolean) ((jra) lr7Var2).getValue()).booleanValue());
        ((jra) lr7Var2).setValue(Boolean.valueOf(craVar.k() == -3.0f));
        if (craVar.k() >= 0.0f) {
            g(c().f((long) (craVar.k() * c().b())));
        } else if (craVar.k() == -3.0f) {
            g(obj);
        }
        this.Y = false;
        craVar.m(-1.0f);
    }

    public final String toString() {
        return "current value: " + ((jra) this.Z).getValue() + ", target: " + ((jra) this.b).getValue() + ", spec: " + ((uw4) ((jra) this.c).getValue());
    }
}
