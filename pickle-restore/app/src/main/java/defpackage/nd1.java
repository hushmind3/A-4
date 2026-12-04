package defpackage;

import android.os.Build;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nd1 {
    public final boolean a;
    public final zc0 b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    public nd1(boolean z, zc0 zc0Var, int i, boolean z2, int i2) {
        boolean z3;
        if ((i2 & 2) != 0) {
            z = Build.VERSION.SDK_INT >= 30;
        }
        zc0Var = (i2 & 4) != 0 ? new zc0(0, od1.a) : zc0Var;
        i = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            Map map = ab1.c;
            String str = Build.HARDWARE;
            if (!x16.d(str, "samsungexynos7870") && (!k4b.q(str, "qcom", true) || Build.VERSION.SDK_INT > 31)) {
                Map map2 = ab1.d;
                String str2 = Build.BRAND;
                str2.getClass();
                Locale locale = Locale.ROOT;
                String lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                Set set = (Set) map2.get(lowerCase);
                if (set != null) {
                    String str3 = Build.MODEL;
                    str3.getClass();
                    String lowerCase2 = str3.toLowerCase(locale);
                    lowerCase2.getClass();
                    z3 = set.contains(lowerCase2) ? true : z3;
                }
                z3 = false;
            }
        }
        z2 = (i2 & 64) != 0 ? false : z2;
        boolean z4 = (i2 & 128) == 0;
        this.a = z;
        this.b = zc0Var;
        this.c = i;
        this.d = z3;
        this.e = z2;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nd1) {
            nd1 nd1Var = (nd1) obj;
            if (this.a == nd1Var.a && this.b == nd1Var.b && this.c == nd1Var.c && this.d == nd1Var.d && this.e == nd1Var.e && this.f == nd1Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + x7b.i(x7b.i(qz3.c(this.c, (this.b.hashCode() + x7b.i(Boolean.hashCode(false) * 31, 31, this.a)) * 961, 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flags(configureBlankSessionOnStop=false, abortCapturesOnStop=");
        sb.append(this.a);
        sb.append(", awaitRepeatingRequestBeforeCapture=");
        sb.append(this.b);
        sb.append(", awaitRepeatingRequestOnDisconnect=null, finalizeSessionOnCloseBehavior=");
        sb.append((Object) ("FinalizeSessionOnCloseBehavior(value=" + this.c + ')'));
        sb.append(", closeCaptureSessionOnDisconnect=");
        sb.append(this.d);
        sb.append(", closeCameraDeviceOnClose=");
        sb.append(this.e);
        sb.append(", enableRestartDelays=");
        return by8.o(sb, this.f, ')');
    }
}
