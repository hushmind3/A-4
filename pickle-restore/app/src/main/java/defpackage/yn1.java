package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public interface yn1 extends cca {
    public static final xn1 p = xn1.a;

    Object a();

    Object b(kotlin.coroutines.Continuation<Object> lc3Var);

    void cancel(CancellationException cancellationException);

    m11 iterator();

    Object o(du2 du2Var);
}
