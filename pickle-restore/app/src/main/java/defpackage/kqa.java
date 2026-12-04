package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class kqa extends mc3 {
    public /* synthetic */ Object a;
    public final /* synthetic */ lqa b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqa(lqa lqaVar, mc3 mc3Var) {
        super(mc3Var);
        this.b = lqaVar;
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, 0.0f, 0.0f, null, this);
    }
}
