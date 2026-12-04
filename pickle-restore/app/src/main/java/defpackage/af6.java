package defpackage;

import android.location.Location;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class af6 implements fx5, t87, yu8, sz8, lka, r4c, z99, wrb, g03 {
    public static final /* synthetic */ af6 b = new af6(18);
    public static final /* synthetic */ af6 c = new af6(23);
    public final /* synthetic */ int a;

    public /* synthetic */ af6(ou4 ou4Var) {
        this.a = 24;
    }

    @Override // defpackage.z99
    public void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 18:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                l3e l3eVar = (l3e) obj;
                LastLocationRequest lastLocationRequest = new LastLocationRequest(Long.MAX_VALUE, 0, false, null);
                if (l3eVar.s(c5f.c)) {
                    p2f p2fVar = (p2f) l3eVar.h();
                    zzed zzedVar = new zzed(4, null, new h1e(taskCompletionSource), null, null);
                    Parcel parcelI = p2fVar.i();
                    lid.b(parcelI, lastLocationRequest);
                    lid.b(parcelI, zzedVar);
                    p2fVar.k(parcelI, 90);
                    return;
                }
                if (!l3eVar.s(c5f.b)) {
                    p2f p2fVar2 = (p2f) l3eVar.h();
                    Parcel parcelJ = p2fVar2.j(p2fVar2.i(), 7);
                    Location location = (Location) lid.a(parcelJ, Location.CREATOR);
                    parcelJ.recycle();
                    taskCompletionSource.setResult(location);
                    return;
                }
                p2f p2fVar3 = (p2f) l3eVar.h();
                h1e h1eVar = new h1e(taskCompletionSource);
                Parcel parcelI2 = p2fVar3.i();
                lid.b(parcelI2, lastLocationRequest);
                parcelI2.writeStrongBinder(h1eVar);
                p2fVar3.k(parcelI2, 82);
                return;
            default:
                fde fdeVar = (fde) ((p6f) obj).h();
                e6e e6eVar = new e6e(2, (TaskCompletionSource) obj2);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
                int i = gid.a;
                parcelObtain.writeStrongBinder(e6eVar);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    fdeVar.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                }
        }
    }

    @Override // defpackage.wrb
    public Object apply(Object obj) {
        switch (this.a) {
            case 19:
                return ((rpe) obj).b();
            default:
                return ((ecd) obj).a();
        }
    }

    @Override // defpackage.t87
    public Object c(ij8 ij8Var) {
        return Integer.valueOf(ij8Var.X1);
    }

    @Override // defpackage.fx5
    public Object d(Object obj) {
        us6 us6VarB = us6.b(((Integer) obj).intValue());
        return us6VarB == null ? us6.UNRECOGNIZED : us6VarB;
    }

    @Override // defpackage.lka
    public jz4 f(s0b s0bVar) {
        return new hl3(s0bVar, 6);
    }

    @Override // defpackage.r4c
    public void g(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new q4c((ByteBuffer) obj));
    }

    @Override // defpackage.r4c
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new q4c((ByteBuffer) obj));
    }

    @Override // defpackage.g03
    public Object r(v7 v7Var) {
        return new pa9(v7Var.e(l9e.class));
    }

    public String toString() {
        switch (this.a) {
            case 10:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ af6(int i) {
        this.a = i;
    }

    @Override // defpackage.yu8
    public void a() {
    }

    @Override // defpackage.yu8
    public void b(int i, Object obj) {
    }
}
