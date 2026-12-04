package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yr4 {
    public static volatile yr4 b;
    public static final yr4 c = new yr4();
    public final Map a = Collections.EMPTY_MAP;

    public static yr4 a() {
        yr4 yr4Var;
        yr4 yr4Var2 = b;
        if (yr4Var2 != null) {
            return yr4Var2;
        }
        synchronized (yr4.class) {
            try {
                yr4Var = b;
                if (yr4Var == null) {
                    Class cls = vr4.a;
                    yr4 yr4Var3 = null;
                    if (cls != null) {
                        try {
                            yr4Var3 = (yr4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    yr4Var = yr4Var3 != null ? yr4Var3 : c;
                    b = yr4Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return yr4Var;
    }
}
