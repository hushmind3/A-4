package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lj0 {
    public final String a;
    public final byte[] b;
    public final ut8 c;

    public lj0(String str, byte[] bArr, ut8 ut8Var) {
        this.a = str;
        this.b = bArr;
        this.c = ut8Var;
    }

    public static t10 a() {
        t10 t10Var = new t10();
        t10Var.c = ut8.a;
        return t10Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lj0) {
            lj0 lj0Var = (lj0) obj;
            if (this.a.equals(lj0Var.a) && Arrays.equals(this.b, lj0Var.b) && this.c.equals(lj0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return ig0.l(sb, strEncodeToString, ")");
    }
}
