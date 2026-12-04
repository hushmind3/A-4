package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class cj0 {
    public static final Range h = new Range(0, 0);
    public final Size a;
    public final Size b;
    public final ic4 c;
    public final int d;
    public final Range e;
    public final h43 f;
    public final boolean g;

    public cj0(Size size, Size size2, ic4 ic4Var, int i, Range range, h43 h43Var, boolean z) {
        this.a = size;
        this.b = size2;
        this.c = ic4Var;
        this.d = i;
        this.e = range;
        this.f = h43Var;
        this.g = z;
    }

    public static n03 a(Size size) {
        n03 n03Var = new n03();
        if (size == null) {
            mn5.u("Null resolution");
            return null;
        }
        n03Var.a = size;
        n03Var.b = size;
        n03Var.d = 0;
        Range range = h;
        if (range == null) {
            mn5.u("Null expectedFrameRateRange");
            return null;
        }
        n03Var.e = range;
        n03Var.c = ic4.d;
        n03Var.g = Boolean.FALSE;
        return n03Var;
    }

    public final n03 b() {
        n03 n03Var = new n03();
        n03Var.a = this.a;
        n03Var.b = this.b;
        n03Var.c = this.c;
        n03Var.d = Integer.valueOf(this.d);
        n03Var.e = this.e;
        n03Var.f = this.f;
        n03Var.g = Boolean.valueOf(this.g);
        return n03Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cj0) {
            cj0 cj0Var = (cj0) obj;
            if (this.a.equals(cj0Var.a) && this.b.equals(cj0Var.b) && this.c.equals(cj0Var.c) && this.d == cj0Var.d && this.e.equals(cj0Var.e)) {
                h43 h43Var = cj0Var.f;
                h43 h43Var2 = this.f;
                if (h43Var2 != null ? h43Var2.equals(h43Var) : h43Var == null) {
                    if (this.g == cj0Var.g) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        h43 h43Var = this.f;
        return (this.g ? 1231 : 1237) ^ ((iHashCode ^ (h43Var == null ? 0 : h43Var.hashCode())) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.a);
        sb.append(", originalConfiguredResolution=");
        sb.append(this.b);
        sb.append(", dynamicRange=");
        sb.append(this.c);
        sb.append(", sessionType=");
        sb.append(this.d);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", zslDisabled=");
        return je3.m(sb, this.g, "}");
    }
}
