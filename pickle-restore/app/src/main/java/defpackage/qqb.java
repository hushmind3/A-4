package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qqb {
    public final iqb a;
    public final tr5 b;

    static {
        m1c.C(0);
        m1c.C(1);
    }

    public qqb(iqb iqbVar, f99 f99Var) {
        if (!f99Var.isEmpty() && (((Integer) Collections.min(f99Var)).intValue() < 0 || ((Integer) Collections.max(f99Var)).intValue() >= iqbVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = iqbVar;
        this.b = tr5.q(f99Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qqb.class != obj.getClass()) {
            return false;
        }
        qqb qqbVar = (qqb) obj;
        return this.a.equals(qqbVar.a) && this.b.equals(qqbVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }
}
