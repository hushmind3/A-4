package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zi0 {
    public final pu3 a;
    public final List b;
    public final int c;
    public final int d;
    public final ic4 e;

    public zi0(pu3 pu3Var, List list, int i, int i2, ic4 ic4Var) {
        this.a = pu3Var;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = ic4Var;
    }

    public static v7 a(pu3 pu3Var) {
        v7 v7Var = new v7(1, false);
        if (pu3Var == null) {
            mn5.u("Null surface");
            return null;
        }
        v7Var.b = pu3Var;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            mn5.u("Null sharedSurfaces");
            return null;
        }
        v7Var.c = list;
        v7Var.d = -1;
        v7Var.e = -1;
        v7Var.f = ic4.d;
        return v7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zi0)) {
            return false;
        }
        zi0 zi0Var = (zi0) obj;
        return this.a.equals(zi0Var.a) && this.b.equals(zi0Var.b) && this.c == zi0Var.c && this.d == zi0Var.d && this.e.equals(zi0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * (-721379959)) ^ this.c) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=null, mirrorMode=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
