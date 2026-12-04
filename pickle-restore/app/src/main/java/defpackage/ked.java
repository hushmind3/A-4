package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ked extends ddd {
    private static final ked zze;
    private long zzb;
    private int zzd;

    static {
        ked kedVar = new ked();
        zze = kedVar;
        ddd.i(ked.class, kedVar);
    }

    public static jed r() {
        return (jed) zze.e();
    }

    public static ked s() {
        return zze;
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new ked();
        }
        if (i2 == 4) {
            return new jed(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(ked.class);
    }

    public final long p() {
        return this.zzb;
    }

    public final int q() {
        return this.zzd;
    }

    public final /* synthetic */ void t(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void u(int i) {
        this.zzd = i;
    }
}
