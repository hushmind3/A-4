package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jr0 {
    public final float a;

    public jr0(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, ig6 ig6Var) {
        float f = (i2 - i) / 2.0f;
        ig6 ig6Var2 = ig6.a;
        float f2 = this.a;
        if (ig6Var != ig6Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jr0) && Float.compare(this.a, ((jr0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return x7b.q(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
