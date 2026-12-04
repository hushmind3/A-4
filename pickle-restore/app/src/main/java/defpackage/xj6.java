package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class xj6 {
    public final ur9 a;
    public final u23 b;
    public final dr7 c;

    public xj6(ur9 ur9Var, u23 u23Var) {
        this.a = ur9Var;
        this.b = u23Var;
        long[] jArr = kt9.a;
        this.c = new dr7();
    }

    public final kotlin.jvm.functions.Function2<Object, Object, Object> a(int i, Object obj, Object obj2) {
        dr7 dr7Var = this.c;
        wj6 wj6Var = (wj6) dr7Var.g(obj);
        int i2 = 9;
        if (wj6Var != null && wj6Var.c == i && x16.d(wj6Var.b, obj2)) {
            p03 p03Var = wj6Var.d;
            if (p03Var != null) {
                return p03Var;
            }
            p03 p03Var2 = new p03(new ud5(i2, wj6Var.e, wj6Var), true, 818252804);
            wj6Var.d = p03Var2;
            return p03Var2;
        }
        wj6 wj6Var2 = new wj6(this, i, obj, obj2);
        dr7Var.m(obj, wj6Var2);
        p03 p03Var3 = wj6Var2.d;
        if (p03Var3 != null) {
            return p03Var3;
        }
        p03 p03Var4 = new p03(new ud5(i2, this, wj6Var2), true, 818252804);
        wj6Var2.d = p03Var4;
        return p03Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        wj6 wj6Var = (wj6) this.c.g(obj);
        if (wj6Var != null) {
            return wj6Var.b;
        }
        yj6 yj6Var = (yj6) this.b.invoke();
        int iD = yj6Var.d(obj);
        if (iD != -1) {
            return yj6Var.c(iD);
        }
        return null;
    }
}
