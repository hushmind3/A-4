package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class vs5 implements tra {
    public static final vs5 c;
    public static final vs5 d;
    public final /* synthetic */ int a;
    public boolean b;

    static {
        int i = 0;
        c = new vs5(true, i);
        d = new vs5(false, i);
    }

    public vs5(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = m04.a.b(SurfaceOrderQuirk.class) != null;
                break;
        }
    }

    public void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return je3.m(new StringBuilder("IncorrectFragmentation{expected="), !this.b, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vs5(boolean z, int i) {
        this.a = i;
        this.b = z;
    }

    public vs5(Context context, Looper looper, pcb pcbVar) {
        this.a = 5;
        new wn6(context.getApplicationContext());
        pcbVar.a(looper, null);
        pcbVar.a(Looper.getMainLooper(), null);
    }
}
