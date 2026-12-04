package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zqb {
    public static final zqb b;
    public final tr5 a;

    static {
        u05 u05Var = tr5.b;
        b = new zqb(f99.e);
        m1c.C(0);
    }

    public zqb(f99 f99Var) {
        this.a = tr5.q(f99Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            tr5 tr5Var = this.a;
            if (i2 >= tr5Var.size()) {
                return false;
            }
            yqb yqbVar = (yqb) tr5Var.get(i2);
            for (boolean z : yqbVar.e) {
                if (z) {
                    if (yqbVar.b.c != i) {
                        break;
                    }
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zqb.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zqb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
