package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class m35 implements Comparable {
    public static final m35 X;
    public static final m35 Y;
    public static final List Z;
    public static final m35 b;
    public static final m35 c;
    public static final m35 d;
    public static final m35 e;
    public static final m35 f;
    public static final m35 g;
    public final int a;

    static {
        m35 m35Var = new m35(100);
        m35 m35Var2 = new m35(200);
        m35 m35Var3 = new m35(300);
        m35 m35Var4 = new m35(400);
        b = m35Var4;
        m35 m35Var5 = new m35(500);
        c = m35Var5;
        m35 m35Var6 = new m35(600);
        d = m35Var6;
        m35 m35Var7 = new m35(700);
        e = m35Var7;
        m35 m35Var8 = new m35(800);
        m35 m35Var9 = new m35(900);
        f = m35Var4;
        g = m35Var5;
        X = m35Var7;
        Y = m35Var8;
        Z = at2.k(m35Var, m35Var2, m35Var3, m35Var4, m35Var5, m35Var6, m35Var7, m35Var8, m35Var9);
    }

    public m35(int i) {
        this.a = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        hu5.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(m35 m35Var) {
        return x16.e(this.a, m35Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m35) {
            return this.a == ((m35) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return by8.n(new StringBuilder("FontWeight(weight="), this.a, ')');
    }
}
