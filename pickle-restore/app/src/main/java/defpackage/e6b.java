package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class e6b {
    public final h6b a;
    public mh6 b;
    public final d6b c = new d6b(this, 2);
    public final d6b d = new d6b(this, 0);
    public final d6b e = new d6b(this, 1);

    public e6b(h6b h6bVar) {
        this.a = h6bVar;
    }

    public final mh6 a() {
        mh6 mh6Var = this.b;
        if (mh6Var != null) {
            return mh6Var;
        }
        in3.n("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
