package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fk implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vk b;

    public /* synthetic */ fk(vk vkVar, int i) {
        this.a = i;
        this.b = vkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        vk vkVar = this.b;
        switch (i) {
            case 0:
                o30 o30Var = vkVar.z1;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!o30Var.isEmpty()) {
                    try {
                        ((kotlin.jvm.functions.Function0<Object>) o30Var.removeLast()).invoke();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            case 1:
                vkVar.S2 = false;
                MotionEvent motionEvent = vkVar.K2;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    vkVar.F(motionEvent);
                    return;
                } else {
                    in3.j("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 2:
                vk.k(vkVar.getRoot());
                return;
            default:
                vk.k(vkVar.getRoot());
                return;
        }
    }
}
