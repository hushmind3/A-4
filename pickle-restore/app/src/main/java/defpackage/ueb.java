package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public interface ueb extends qy4 {
    @Override // defpackage.qy4
    default Object a(d1a d1aVar, float f, kotlin.coroutines.Continuation<Object> lc3Var) {
        return h(d1aVar, f, t1f.a, (mc3) lc3Var);
    }

    Object h(k1a k1aVar, float f, Function1 function1, mc3 mc3Var);
}
