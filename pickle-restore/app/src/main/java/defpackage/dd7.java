package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface dd7 extends o16 {
    cd7 u0(int i, int i2, Map map, Function1 function1, Function1 function2);

    default cd7 w(int i, int i2, Map map, Function1 function1) {
        return u0(i, i2, map, null, function1);
    }
}
