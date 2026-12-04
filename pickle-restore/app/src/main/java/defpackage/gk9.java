package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class gk9 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        ab7.a(0.0f, 0.0f, 0.0f, 0.0f, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
    }

    public gk9(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk9)) {
            return false;
        }
        gk9 gk9Var = (gk9) obj;
        return Float.compare(this.a, gk9Var.a) == 0 && Float.compare(this.b, gk9Var.b) == 0 && Float.compare(this.c, gk9Var.c) == 0 && Float.compare(this.d, gk9Var.d) == 0 && kye.b(this.e, gk9Var.e) && kye.b(this.f, gk9Var.f) && kye.b(this.g, gk9Var.g) && kye.b(this.h, gk9Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + je3.f(je3.f(je3.f(x7b.f(x7b.f(x7b.f(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        String str = hl8.f(this.a) + ", " + hl8.f(this.b) + ", " + hl8.f(this.c) + ", " + hl8.f(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zB = kye.b(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!zB || !kye.b(j2, j3) || !kye.b(j3, j4)) {
            StringBuilder sbR = je3.r("RoundRect(rect=", str, ", topLeft=");
            sbR.append((Object) kye.i(j));
            sbR.append(", topRight=");
            sbR.append((Object) kye.i(j2));
            sbR.append(", bottomRight=");
            sbR.append((Object) kye.i(j3));
            sbR.append(", bottomLeft=");
            sbR.append((Object) kye.i(j4));
            sbR.append(')');
            return sbR.toString();
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            StringBuilder sbR2 = je3.r("RoundRect(rect=", str, ", radius=");
            sbR2.append(hl8.f(Float.intBitsToFloat(i)));
            sbR2.append(')');
            return sbR2.toString();
        }
        StringBuilder sbR3 = je3.r("RoundRect(rect=", str, ", x=");
        sbR3.append(hl8.f(Float.intBitsToFloat(i)));
        sbR3.append(", y=");
        sbR3.append(hl8.f(Float.intBitsToFloat(i2)));
        sbR3.append(')');
        return sbR3.toString();
    }
}
