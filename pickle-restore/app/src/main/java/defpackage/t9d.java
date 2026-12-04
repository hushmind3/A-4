package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class t9d extends ddd {
    private static final t9d zzk;
    private int zzb;
    private boolean zzd;
    private jdd zze;
    private jdd zzf;
    private int zzg;
    private jdd zzh;
    private ked zzi;
    private ked zzj;

    static {
        t9d t9dVar = new t9d();
        zzk = t9dVar;
        ddd.i(t9d.class, t9dVar);
    }

    public t9d() {
        ced cedVar = ced.e;
        this.zze = cedVar;
        this.zzf = cedVar;
        this.zzh = cedVar;
    }

    public static t9d z() {
        return zzk;
    }

    @Override // defpackage.ddd
    public final Object c(int i, ddd dddVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new ded(zzk, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001ဇ\u0000\u0002\u001b\u0003Ț\u0004\f\u0005\u001b\u0006ဉ\u0001\u0007ဉ\u0002", new Object[]{"zzb", "zzd", "zze", q9d.class, "zzf", "zzg", "zzh", s9d.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new t9d();
        }
        if (i2 == 4) {
            return new a8d(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return ddd.g(t9d.class);
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final boolean q() {
        return this.zzd;
    }

    public final jdd r() {
        return this.zze;
    }

    public final jdd s() {
        return this.zzf;
    }

    public final r9d t() {
        r9d r9dVar;
        switch (this.zzg) {
            case 0:
                r9dVar = r9d.SECONDARY_HOURS_TYPE_UNSPECIFIED;
                break;
            case 1:
                r9dVar = r9d.DRIVE_THROUGH;
                break;
            case 2:
                r9dVar = r9d.HAPPY_HOUR;
                break;
            case 3:
                r9dVar = r9d.DELIVERY;
                break;
            case 4:
                r9dVar = r9d.TAKEOUT;
                break;
            case 5:
                r9dVar = r9d.KITCHEN;
                break;
            case 6:
                r9dVar = r9d.BREAKFAST;
                break;
            case 7:
                r9dVar = r9d.LUNCH;
                break;
            case 8:
                r9dVar = r9d.DINNER;
                break;
            case 9:
                r9dVar = r9d.BRUNCH;
                break;
            case 10:
                r9dVar = r9d.PICKUP;
                break;
            case 11:
                r9dVar = r9d.ACCESS;
                break;
            case 12:
                r9dVar = r9d.SENIOR_HOURS;
                break;
            case 13:
                r9dVar = r9d.ONLINE_SERVICE_HOURS;
                break;
            default:
                r9dVar = null;
                break;
        }
        return r9dVar == null ? r9d.UNRECOGNIZED : r9dVar;
    }

    public final jdd u() {
        return this.zzh;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final ked w() {
        ked kedVar = this.zzi;
        return kedVar == null ? ked.s() : kedVar;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final ked y() {
        ked kedVar = this.zzj;
        return kedVar == null ? ked.s() : kedVar;
    }
}
