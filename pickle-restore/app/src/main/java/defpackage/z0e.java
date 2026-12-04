package defpackage;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class z0e extends r17 {
    public final /* synthetic */ TaskCompletionSource a;
    public final /* synthetic */ l3e b;

    public z0e(l3e l3eVar, TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
        this.b = l3eVar;
    }

    @Override // defpackage.r17
    public final void a(LocationResult locationResult) {
        List list = locationResult.a;
        int size = list.size();
        this.a.trySetResult(size == 0 ? null : (Location) list.get(size - 1));
        try {
            this.b.u(mle.a(this, "GetCurrentLocation"), false, new TaskCompletionSource());
        } catch (RemoteException unused) {
        }
    }
}
