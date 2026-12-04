package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zxd {
    public static final ThreadLocal c = new ThreadLocal();
    public final zcd a;
    public final ecd b;

    public zxd(ecd ecdVar) {
        q4f.l(ecdVar, "defaultInstance cannot be null");
        this.b = ecdVar;
        this.a = (zcd) ((ddd) ecdVar).c(7, null);
    }
}
