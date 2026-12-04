package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class f2d extends ddd {
    private static final f2d zzi;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        f2d f2dVar = new f2d();
        zzi = f2dVar;
        ddd.i(f2d.class, f2dVar);
    }

    public static e2d u() {
        return (e2d) zzi.e();
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new f2d();
        }
        if (i2 == 4) {
            return new e2d(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(f2d.class);
    }

    public final boolean p() {
        return this.zzd;
    }

    public final boolean q() {
        return this.zze;
    }

    public final boolean r() {
        return this.zzf;
    }

    public final boolean s() {
        return this.zzg;
    }

    public final boolean t() {
        return this.zzh;
    }

    public final /* synthetic */ void v(boolean z) {
        this.zzb |= 1;
        this.zzd = z;
    }

    public final /* synthetic */ void w(boolean z) {
        this.zzb |= 2;
        this.zze = z;
    }

    public final /* synthetic */ void x(boolean z) {
        this.zzb |= 4;
        this.zzf = z;
    }

    public final /* synthetic */ void y(boolean z) {
        this.zzb |= 8;
        this.zzg = z;
    }

    public final /* synthetic */ void z(boolean z) {
        this.zzb |= 16;
        this.zzh = z;
    }
}
