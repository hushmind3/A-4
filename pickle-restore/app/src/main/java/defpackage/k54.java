package defpackage;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class k54 {
    public final DisplayCutout a;

    public k54(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final jv5 a() {
        return Build.VERSION.SDK_INT >= 30 ? jv5.d(j5.g(this.a)) : jv5.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k54.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((k54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
