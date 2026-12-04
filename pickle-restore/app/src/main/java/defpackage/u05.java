package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class u05 extends t2 {
    public final /* synthetic */ int d = 1;
    public final Iterable e;

    public u05(tr5 tr5Var, int i) {
        super(tr5Var.size(), i);
        this.e = tr5Var;
    }

    @Override // defpackage.t2
    public final Object a(int i) {
        int i2 = this.d;
        Iterable iterable = this.e;
        switch (i2) {
            case 0:
                return ((v05) iterable).a[i].iterator();
            default:
                return ((tr5) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u05(v05 v05Var, int i) {
        super(i, 0);
        this.e = v05Var;
    }
}
