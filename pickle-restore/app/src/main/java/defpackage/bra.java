package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bra extends i1b {
    public float c;

    public bra(float f, long j) {
        super(j);
        this.c = f;
    }

    @Override // defpackage.i1b
    public final void a(i1b i1bVar) {
        i1bVar.getClass();
        this.c = ((bra) i1bVar).c;
    }

    @Override // defpackage.i1b
    public final i1b b(long j) {
        return new bra(this.c, j);
    }
}
