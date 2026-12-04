package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class j16 {
    public final float a;
    public final float b;
    public final Object c;

    public j16(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            j16 j16Var = (j16) obj;
            return this.a == j16Var.a && this.b == j16Var.b && x16.d(this.c, j16Var.c);
        }
        return false;
    }

    public final int hashCode() {
        int iF = x7b.f(Float.hashCode(this.a) * 31, this.b, 31);
        Object obj = this.c;
        return iF + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "Interval(start=" + this.a + ", end=" + this.b + ", data=" + this.c + ')';
    }
}
