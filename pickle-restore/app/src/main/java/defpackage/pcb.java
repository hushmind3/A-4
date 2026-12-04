package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class pcb {
    public static final pcb a = new pcb();

    public final tcb a(Looper looper, Handler.Callback callback) {
        return new tcb(new Handler(looper, callback));
    }
}
