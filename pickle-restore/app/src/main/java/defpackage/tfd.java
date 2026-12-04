package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tfd extends ddd {
    private static final tfd zzf;
    private String zzb = "";
    private long zzd;
    private int zze;

    static {
        tfd tfdVar = new tfd();
        zzf = tfdVar;
        ddd.i(tfd.class, tfdVar);
    }

    public static tfd s() {
        return zzf;
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zzf, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0004", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new tfd();
        }
        if (i2 == 4) {
            return new xbd(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(tfd.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final long q() {
        return this.zzd;
    }

    public final int r() {
        return this.zze;
    }
}
