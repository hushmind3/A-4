package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fyd extends s2 {
    public final ogd X;

    public fyd(ogd ogdVar) {
        this.X = ogdVar;
    }

    @Override // defpackage.s2
    public final void j() {
        this.X.e("GrpcFuture was cancelled", null);
    }

    @Override // defpackage.s2
    public final String k() {
        v20 v20VarD = xre.d(this);
        v20VarD.f(this.X, "clientCall");
        return v20VarD.toString();
    }
}
