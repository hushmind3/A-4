package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jt2 {
    public static final jt2 h = new jt2(1, 2, 3, null, -1, -1);
    public static final jt2 i = new jt2(1, 1, 2, null, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    public final int e;
    public final int f;
    public int g;

    static {
        je3.t(0, 1, 2, 3, 4);
        m1c.C(5);
    }

    public jt2(int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = bArr;
        this.e = i5;
        this.f = i6;
    }

    public static String b(int i2) {
        if (i2 == -1) {
            return "Unset color range";
        }
        if (i2 != 1) {
            return i2 != 2 ? by8.j(i2, "Undefined color range ") : "Limited range";
        }
        return "Full range";
    }

    public static String c(int i2) {
        if (i2 == -1) {
            return "Unset color space";
        }
        if (i2 == 6) {
            return "BT2020";
        }
        if (i2 != 1) {
            return i2 != 2 ? by8.j(i2, "Undefined color space ") : "BT601";
        }
        return "BT709";
    }

    public static int d(int i2) {
        if (i2 == 1) {
            return 8;
        }
        if (i2 == 2) {
            return 13;
        }
        if (i2 == 6) {
            return 16;
        }
        if (i2 != 7) {
            return i2 != 10 ? 1 : 4;
        }
        return 18;
    }

    public static String e(int i2) {
        if (i2 == -1) {
            return "Unset color transfer";
        }
        if (i2 == 10) {
            return "Gamma 2.2";
        }
        if (i2 == 1) {
            return "Linear";
        }
        if (i2 == 2) {
            return "sRGB";
        }
        if (i2 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i2 != 6) {
            return i2 != 7 ? by8.j(i2, "Undefined color transfer ") : "HLG";
        }
        return "ST2084 PQ";
    }

    public static boolean g(jt2 jt2Var) {
        if (jt2Var == null) {
            return true;
        }
        int i2 = jt2Var.a;
        if (i2 != -1 && i2 != 1 && i2 != 2) {
            return false;
        }
        int i3 = jt2Var.b;
        if (i3 != -1 && i3 != 2) {
            return false;
        }
        int i4 = jt2Var.c;
        if ((i4 != -1 && i4 != 3) || jt2Var.d != null) {
            return false;
        }
        int i5 = jt2Var.f;
        if (i5 != -1 && i5 != 8) {
            return false;
        }
        int i6 = jt2Var.e;
        return i6 == -1 || i6 == 8;
    }

    public static boolean h(jt2 jt2Var) {
        if (jt2Var == null) {
            return false;
        }
        int i2 = jt2Var.c;
        return i2 == 7 || i2 == 6;
    }

    public static int i(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int j(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 4) {
            return 10;
        }
        if (i2 == 13) {
            return 2;
        }
        if (i2 == 16) {
            return 6;
        }
        if (i2 != 18) {
            return (i2 == 6 || i2 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final it2 a() {
        it2 it2Var = new it2();
        it2Var.a = this.a;
        it2Var.b = this.b;
        it2Var.c = this.c;
        it2Var.e = this.d;
        it2Var.d = this.e;
        it2Var.f = this.f;
        return it2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jt2.class == obj.getClass()) {
            jt2 jt2Var = (jt2) obj;
            if (this.a == jt2Var.a && this.b == jt2Var.b && this.c == jt2Var.c && Arrays.equals(this.d, jt2Var.d) && this.e == jt2Var.e && this.f == jt2Var.f) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return (this.a == -1 || this.b == -1 || this.c == -1) ? false : true;
    }

    public final int hashCode() {
        int i2 = this.g;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = ((((Arrays.hashCode(this.d) + ((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31)) * 31) + this.e) * 31) + this.f;
        this.g = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(c(this.a));
        sb.append(", ");
        sb.append(b(this.b));
        sb.append(", ");
        sb.append(e(this.c));
        sb.append(", ");
        sb.append(this.d != null);
        sb.append(", ");
        int i2 = this.e;
        sb.append(i2 != -1 ? mg1.g(i2, "bit Luma") : "NA");
        sb.append(", ");
        int i3 = this.f;
        return ig0.l(sb, i3 != -1 ? mg1.g(i3, "bit Chroma") : "NA", ")");
    }
}
