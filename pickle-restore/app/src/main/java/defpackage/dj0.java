package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dj0 {
    public final Size a;
    public final Rect b;
    public final fe1 c;
    public final int d;
    public final boolean e;

    public dj0(Size size, Rect rect, fe1 fe1Var, int i, boolean z) {
        if (size == null) {
            mn5.u("Null inputSize");
            throw null;
        }
        this.a = size;
        this.b = rect;
        this.c = fe1Var;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dj0)) {
            return false;
        }
        dj0 dj0Var = (dj0) obj;
        if (!this.a.equals(dj0Var.a) || !this.b.equals(dj0Var.b)) {
            return false;
        }
        fe1 fe1Var = dj0Var.c;
        fe1 fe1Var2 = this.c;
        if (fe1Var2 == null) {
            if (fe1Var != null) {
                return false;
            }
        } else if (!fe1Var2.equals(fe1Var)) {
            return false;
        }
        return this.d == dj0Var.d && this.e == dj0Var.e;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        fe1 fe1Var = this.c;
        return (this.e ? 1231 : 1237) ^ ((((iHashCode ^ (fe1Var == null ? 0 : fe1Var.hashCode())) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInputInfo{inputSize=");
        sb.append(this.a);
        sb.append(", inputCropRect=");
        sb.append(this.b);
        sb.append(", cameraInternal=");
        sb.append(this.c);
        sb.append(", rotationDegrees=");
        sb.append(this.d);
        sb.append(", mirroring=");
        return je3.m(sb, this.e, "}");
    }
}
