package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class fva extends mc3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ jva Y;
    public int Z;
    public Set a;
    public q92 b;
    public qva c;
    public Set d;
    public Object e;
    public int f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fva(jva jvaVar, mc3 mc3Var) {
        super(mc3Var);
        this.Y = jvaVar;
    }

    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.J(null, 0, this);
    }
}
