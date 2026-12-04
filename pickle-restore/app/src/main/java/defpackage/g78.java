package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class g78 implements cb6 {
    public final m51 b = new m51(0);

    @Override // defpackage.cb6
    public final void b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            m51 m51Var = this.b;
            if (i >= m51Var.c) {
                return;
            }
            c78 c78Var = (c78) m51Var.f(i);
            Object objK = this.b.k(i);
            b78 b78Var = c78Var.b;
            if (c78Var.d == null) {
                c78Var.d = c78Var.c.getBytes(cb6.a);
            }
            b78Var.a(c78Var.d, objK, messageDigest);
            i++;
        }
    }

    public final Object c(c78 c78Var) {
        m51 m51Var = this.b;
        return m51Var.containsKey(c78Var) ? m51Var.get(c78Var) : c78Var.a;
    }

    @Override // defpackage.cb6
    public final boolean equals(Object obj) {
        if (obj instanceof g78) {
            return this.b.equals(((g78) obj).b);
        }
        return false;
    }

    @Override // defpackage.cb6
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }
}
