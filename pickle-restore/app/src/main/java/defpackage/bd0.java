package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bd0 implements l7b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ bd0(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.l7b
    public final Object get() {
        xo3 xo3Var;
        int i = this.a;
        Context context = this.b;
        switch (i) {
            case 0:
                return nd0.e(context);
            case 1:
                return new xr3(context);
            case 2:
                return new hr3(context, new zp3());
            case 3:
                return new hr3(context, new zp3());
            case 4:
                return new ot3(context);
            default:
                f99 f99Var = xo3.p;
                synchronized (xo3.class) {
                    xo3Var = xo3.v;
                    if (xo3Var == null) {
                        Context applicationContext = context == null ? null : context.getApplicationContext();
                        HashMap map = new HashMap(8);
                        map.put(0, 1000000L);
                        map.put(2, -9223372036854775807L);
                        map.put(3, -9223372036854775807L);
                        map.put(4, -9223372036854775807L);
                        map.put(5, -9223372036854775807L);
                        map.put(10, -9223372036854775807L);
                        map.put(9, -9223372036854775807L);
                        map.put(7, -9223372036854775807L);
                        xo3Var = new xo3(applicationContext, map);
                        xo3.v = xo3Var;
                    }
                    break;
                }
                return xo3Var;
        }
    }
}
