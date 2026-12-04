package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface dm3 extends vl3 {
    void A(xo3 xo3Var);

    void close();

    long f(gm3 gm3Var);

    default Map r() {
        return Collections.EMPTY_MAP;
    }

    Uri z();
}
