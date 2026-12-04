package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ss9 implements rs9 {
    public final /* synthetic */ kotlin.jvm.functions.Function2<Object, Object, Object> a;
    public final /* synthetic */ Function1 b;

    public ss9(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, Function1 function1) {
        this.a = q75Var;
        this.b = function1;
    }

    @Override // defpackage.rs9
    public final Object a(Object obj) {
        return this.b.invoke(obj);
    }

    @Override // defpackage.rs9
    public final Object b(tr9 tr9Var, Object obj) {
        return this.a.invoke(tr9Var, obj);
    }
}
