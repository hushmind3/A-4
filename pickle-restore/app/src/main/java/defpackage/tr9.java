package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tr9 implements u99 {
    public rs9 a;
    public xr9 b;
    public String c;
    public Object d;
    public Object[] e;
    public wr9 f;
    public final g06 g = new g06(this, 22);

    public tr9(rs9 rs9Var, xr9 xr9Var, String str, Object obj, Object[] objArr) {
        this.a = rs9Var;
        this.b = xr9Var;
        this.c = str;
        this.d = obj;
        this.e = objArr;
    }

    @Override // defpackage.u99
    public final void a() {
        wr9 wr9Var = this.f;
        if (wr9Var != null) {
            ((aq5) wr9Var).H();
        }
    }

    @Override // defpackage.u99
    public final void b() {
        wr9 wr9Var = this.f;
        if (wr9Var != null) {
            ((aq5) wr9Var).H();
        }
    }

    public final void c() throws NoSuchMethodException, ClassNotFoundException, IOException {
        String strB;
        xr9 xr9Var = this.b;
        if (this.f != null) {
            zq9.k("entry(", this.f, ") is not null");
            return;
        }
        if (xr9Var != null) {
            g06 g06Var = this.g;
            Object objInvoke = g06Var.invoke();
            if (objInvoke == null || xr9Var.b(objInvoke)) {
                this.f = xr9Var.a(this.c, g06Var);
                return;
            }
            if (objInvoke instanceof hra) {
                hra hraVar = (hra) objInvoke;
                if (hraVar.d() == m7f.X || hraVar.d() == gr2.E1 || hraVar.d() == m7f.Z) {
                    strB = "MutableState containing " + hraVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strB = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strB = lc1.b(objInvoke);
            }
            throw new IllegalArgumentException(strB);
        }
    }

    @Override // defpackage.u99
    public final void d() throws NoSuchMethodException, ClassNotFoundException, IOException {
        c();
    }
}
