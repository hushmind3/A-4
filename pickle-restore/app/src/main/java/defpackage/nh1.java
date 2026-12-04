package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public interface nh1 extends kotlin.coroutines.Continuation<Object> {
    bf e(Object obj, Function3 function3);

    void g(Function1 function1, Object obj);

    boolean isActive();

    void k(Object obj, Function3 function3);

    boolean n(Throwable th);

    void r(Object obj);
}
