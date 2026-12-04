package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class sg1 {
    public static final o80 d = w5d.g(0);
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashSet c = new LinkedHashSet();

    public final rg1 a(Surface surface) {
        rg1 rg1Var;
        List listO0;
        surface.getClass();
        if (!surface.isValid()) {
            Log.w("CXCP", "registerSurface: Surface " + surface + " isn't valid!");
        }
        synchronized (this.a) {
            try {
                rg1Var = new rg1(this, surface);
                Integer num = (Integer) this.b.get(surface);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                this.b.put(surface, Integer.valueOf(iIntValue));
                listO0 = iIntValue == 1 ? zs2.o0(this.c) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listO0 != null) {
            Iterator it = listO0.iterator();
            while (it.hasNext()) {
                ((o0c) it.next()).c(surface);
            }
        }
        return rg1Var;
    }
}
