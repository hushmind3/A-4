package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public interface s66 extends le3 {
    oo2 attachChild(qo2 qo2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    ica getChildren();

    m9a getOnJoin();

    w54 invokeOnCompletion(Function1 function1);

    w54 invokeOnCompletion(boolean z, boolean z2, Function1 function1);

    boolean isActive();

    boolean isCancelled();

    Object join(kotlin.coroutines.Continuation<Object> lc3Var);

    boolean start();
}
