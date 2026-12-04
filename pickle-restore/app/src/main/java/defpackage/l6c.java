package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class l6c {
    public static final l6c d = new l6c(0, 0);
    public final int a;
    public final int b;
    public final float c;

    static {
        m1c.C(0);
        m1c.C(1);
        m1c.C(3);
    }

    public l6c(int i, float f, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l6c) {
            l6c l6cVar = (l6c) obj;
            if (this.a == l6cVar.a && this.b == l6cVar.b && this.c == l6cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public l6c(int i, int i2) {
        this(i, 1.0f, i2);
    }
}
