package defpackage;

import android.text.TextUtils;
import androidx.media3.common.b;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class iqb {
    public final int a;
    public final String b;
    public final int c;
    public final b[] d;
    public int e;

    static {
        m1c.C(0);
        m1c.C(1);
    }

    public iqb(String str, b... bVarArr) {
        q4f.f(bVarArr.length > 0);
        this.b = str;
        this.d = bVarArr;
        this.a = bVarArr.length;
        String str2 = bVarArr[0].p;
        this.c = TextUtils.isEmpty(str2) ? ij7.g(bVarArr[0].o) : ij7.g(str2);
        String str3 = bVarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = bVarArr[0].f | 16384;
        for (int i2 = 1; i2 < bVarArr.length; i2++) {
            String str4 = bVarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                a(i2, "languages", bVarArr[0].d, bVarArr[i2].d);
                return;
            } else {
                if (i != (bVarArr[i2].f | 16384)) {
                    a(i2, "role flags", Integer.toBinaryString(bVarArr[0].f), Integer.toBinaryString(bVarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void a(int i, String str, String str2, String str3) {
        StringBuilder sbO = ig0.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbO.append(str3);
        sbO.append("' (track ");
        sbO.append(i);
        sbO.append(")");
        sme.g("TrackGroup", "", new IllegalStateException(sbO.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iqb.class == obj.getClass()) {
            iqb iqbVar = (iqb) obj;
            if (this.b.equals(iqbVar.b) && Arrays.equals(this.d, iqbVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d) + x7b.h(527, 31, this.b);
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
