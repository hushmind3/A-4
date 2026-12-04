package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class m6d extends ddd {
    private static final m6d zzf;
    private String zzb = "";
    private String zzd = "";
    private String zze = "";

    static {
        m6d m6dVar = new m6d();
        zzf = m6dVar;
        ddd.i(m6d.class, m6dVar);
    }

    public static m6d s() {
        return zzf;
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zzf, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new m6d();
        }
        if (i2 == 4) {
            return new i6d(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(m6d.class);
    }

    public final String p() {
        return this.zzb;
    }

    public final String q() {
        return this.zzd;
    }

    public final String r() {
        return this.zze;
    }
}
