package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dk implements wq2 {
    public final ek a;

    public dk(ek ekVar) {
        this.a = ekVar;
    }

    public final void a(vq2 vq2Var) {
        ek ekVar = this.a;
        if (vq2Var == null) {
            ekVar.a().clearPrimaryClip();
        } else {
            ekVar.a().setPrimaryClip(vq2Var.a);
        }
    }
}
