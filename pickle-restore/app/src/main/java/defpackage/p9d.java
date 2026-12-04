package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class p9d extends ddd {
    private static final p9d zzi;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private pfd zzg;
    private boolean zzh;

    static {
        p9d p9dVar = new p9d();
        zzi = p9dVar;
        ddd.i(p9d.class, p9dVar);
    }

    public static p9d v() {
        return zzi;
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zzi, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0005\u0007\u0006ဉ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzh", "zzg"});
        }
        if (i2 == 3) {
            return new p9d();
        }
        if (i2 == 4) {
            return new a8d(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(p9d.class);
    }

    public final int p() {
        return this.zzd;
    }

    public final int q() {
        return this.zze;
    }

    public final int r() {
        return this.zzf;
    }

    public final boolean s() {
        return (this.zzb & 8) != 0;
    }

    public final pfd t() {
        pfd pfdVar = this.zzg;
        return pfdVar == null ? pfd.s() : pfdVar;
    }

    public final boolean u() {
        return this.zzh;
    }
}
