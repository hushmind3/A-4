package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c69 {
    public q33 a;
    public int b;
    public b95 c;
    public kotlin.jvm.functions.Function2<Object, Object, Object> d;
    public int e;
    public pq7 f;
    public dr7 g;

    public c69(q33 q33Var) {
        this.a = q33Var;
    }

    public final boolean a() {
        if (this.a != null) {
            b95 b95Var = this.c;
            if (b95Var != null ? b95Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final h26 b(Object obj) {
        h26 h26VarS;
        q33 q33Var = this.a;
        return (q33Var == null || (h26VarS = q33Var.s(this, obj)) == null) ? h26.a : h26VarS;
    }

    public final void c() {
        q33 q33Var = this.a;
        if (q33Var != null) {
            q33Var.C1 = true;
            q33Var.H1.o();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void e(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        this.d = q75Var;
    }
}
