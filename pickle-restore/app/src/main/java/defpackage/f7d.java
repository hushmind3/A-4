package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class f7d extends ddd {
    private static final f7d zzh;
    private int zzb;
    private sfd zze;
    private lad zzf;
    private String zzd = "";
    private jdd zzg = ced.e;

    static {
        f7d f7dVar = new f7d();
        zzh = f7dVar;
        ddd.i(f7d.class, f7dVar);
    }

    public static f7d r() {
        return zzh;
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zzh, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ț", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new f7d();
        }
        if (i2 == 4) {
            return new i6d(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(f7d.class);
    }

    public final sfd p() {
        sfd sfdVar = this.zze;
        return sfdVar == null ? sfd.r() : sfdVar;
    }

    public final jdd q() {
        return this.zzg;
    }
}
