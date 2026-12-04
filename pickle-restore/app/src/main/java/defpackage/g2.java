package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g2 implements le3 {
    public final me3 a;

    public g2(me3 me3Var) {
        me3Var.getClass();
        this.a = me3Var;
    }

    @Override // defpackage.ne3
    public final Object fold(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        return q75Var.invoke(obj, this);
    }

    @Override // defpackage.ne3
    public /* bridge */ le3 get(me3 me3Var) {
        return nye.o(this, me3Var);
    }

    @Override // defpackage.le3
    public final me3 getKey() {
        return this.a;
    }

    @Override // defpackage.ne3
    public /* bridge */ kotlin.coroutines.CoroutineContext minusKey(me3 me3Var) {
        return nye.A(this, me3Var);
    }

    @Override // defpackage.ne3
    public final /* bridge */ kotlin.coroutines.CoroutineContext plus(kotlin.coroutines.CoroutineContext ne3Var) {
        return nye.C(this, ne3Var);
    }
}
