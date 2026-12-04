package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.internal.location.zzef;
import com.google.android.gms.internal.location.zzeh;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class l3e extends a {
    public final kma A;
    public final kma B;
    public final kma z;

    public l3e(Context context, Looper looper, n03 n03Var, ulc ulcVar, ulc ulcVar2) {
        super(context, looper, 23, n03Var, ulcVar, ulcVar2);
        this.z = new kma(0);
        this.A = new kma(0);
        this.B = new kma(0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof p2f ? (p2f) iInterfaceQueryLocalInterface : new p2f(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 4);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] d() {
        return c5f.d;
    }

    @Override // com.google.android.gms.common.internal.a
    public final int f() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String i() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String j() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final void n() {
        System.currentTimeMillis();
        kma kmaVar = this.z;
        synchronized (kmaVar) {
            kmaVar.clear();
        }
        kma kmaVar2 = this.A;
        synchronized (kmaVar2) {
            kmaVar2.clear();
        }
        kma kmaVar3 = this.B;
        synchronized (kmaVar3) {
            kmaVar3.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean p() {
        return true;
    }

    public final boolean s(Feature feature) {
        zzj zzjVar = this.v;
        Feature feature2 = null;
        Feature[] featureArr = zzjVar == null ? null : zzjVar.b;
        if (featureArr != null) {
            for (Feature feature3 : featureArr) {
                if (feature.a.equals(feature3.a)) {
                    feature2 = feature3;
                    break;
                }
            }
            if (feature2 != null && feature2.a() >= feature.a()) {
                return true;
            }
        }
        return false;
    }

    public final void t(a2e a2eVar, LocationRequest locationRequest, TaskCompletionSource taskCompletionSource) {
        l2e l2eVar;
        ul4 ul4VarZza = a2eVar.zza();
        ir6 ir6Var = (ir6) ul4VarZza.a;
        Objects.requireNonNull(ir6Var);
        boolean zS = s(c5f.c);
        kma kmaVar = this.A;
        synchronized (kmaVar) {
            try {
                l2e l2eVar2 = (l2e) kmaVar.get(ir6Var);
                if (l2eVar2 == null || zS) {
                    l2e l2eVar3 = new l2e(a2eVar);
                    kmaVar.put(ir6Var, l2eVar3);
                    l2eVar = l2eVar3;
                } else {
                    l2eVar2.b.a(ul4VarZza);
                    l2eVar = l2eVar2;
                    l2eVar2 = null;
                }
                if (zS) {
                    p2f p2fVar = (p2f) h();
                    zzed zzedVar = new zzed(2, l2eVar2 == null ? null : l2eVar2, l2eVar, null, ir6Var.a());
                    g1e g1eVar = new g1e(null, taskCompletionSource);
                    Parcel parcelI = p2fVar.i();
                    lid.b(parcelI, zzedVar);
                    lid.b(parcelI, locationRequest);
                    parcelI.writeStrongBinder(g1eVar);
                    p2fVar.k(parcelI, 88);
                } else {
                    l2e l2eVar4 = l2eVar;
                    p2f p2fVar2 = (p2f) h();
                    zzeh zzehVar = new zzeh(1, new zzef(locationRequest, null, false, false, false, false, Long.MAX_VALUE), null, l2eVar4, null, new j0e(taskCompletionSource, l2eVar4), ir6Var.a());
                    Parcel parcelI2 = p2fVar2.i();
                    lid.b(parcelI2, zzehVar);
                    p2fVar2.k(parcelI2, 59);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(ir6 ir6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        kma kmaVar = this.A;
        synchronized (kmaVar) {
            try {
                l2e l2eVar = (l2e) kmaVar.remove(ir6Var);
                if (l2eVar == null) {
                    taskCompletionSource.setResult(Boolean.FALSE);
                    return;
                }
                l2eVar.b.zza().a = null;
                if (!z) {
                    taskCompletionSource.setResult(Boolean.TRUE);
                } else if (s(c5f.c)) {
                    p2f p2fVar = (p2f) h();
                    int iIdentityHashCode = System.identityHashCode(l2eVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb.append("ILocationCallback@");
                    sb.append(iIdentityHashCode);
                    zzed zzedVar = new zzed(2, null, l2eVar, null, sb.toString());
                    g1e g1eVar = new g1e(Boolean.TRUE, taskCompletionSource);
                    Parcel parcelI = p2fVar.i();
                    lid.b(parcelI, zzedVar);
                    parcelI.writeStrongBinder(g1eVar);
                    p2fVar.k(parcelI, 89);
                } else {
                    p2f p2fVar2 = (p2f) h();
                    zzeh zzehVar = new zzeh(2, null, null, l2eVar, null, new r1e(taskCompletionSource), null);
                    Parcel parcelI2 = p2fVar2.i();
                    lid.b(parcelI2, zzehVar);
                    p2fVar2.k(parcelI2, 59);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
