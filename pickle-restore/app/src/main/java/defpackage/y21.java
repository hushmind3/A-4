package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class y21 extends m78 implements Serializable {
    public final m75 a;
    public final m78 b;

    public y21(m75 m75Var, m78 m78Var) {
        this.a = m75Var;
        this.b = m78Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        m75 m75Var = this.a;
        return this.b.compare(m75Var.apply(obj), m75Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y21)) {
            return false;
        }
        y21 y21Var = (y21) obj;
        return this.a.equals(y21Var.a) && this.b.equals(y21Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
