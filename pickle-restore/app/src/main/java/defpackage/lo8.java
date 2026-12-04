package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lo8 {
    public static final lo8 c;
    public final String a;
    public final z76 b;

    static {
        new lo8("");
        c = new lo8("preload");
    }

    public lo8(String str) {
        z76 z76Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            z76Var = new z76((char) 0, 7);
            z76Var.b = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            z76Var = null;
        }
        this.b = z76Var;
    }

    public final synchronized LogSessionId a() {
        z76 z76Var;
        z76Var = this.b;
        z76Var.getClass();
        return (LogSessionId) z76Var.b;
    }
}
