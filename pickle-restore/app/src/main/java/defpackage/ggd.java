package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ggd implements egd {
    public static final Object c = new Object();
    public volatile egd a;
    public volatile Object b;

    @Override // defpackage.azd
    public final Object zzb() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        egd egdVar = this.a;
        if (egdVar == null) {
            return this.b;
        }
        Object objZzb = egdVar.zzb();
        this.b = objZzb;
        this.a = null;
        return objZzb;
    }
}
