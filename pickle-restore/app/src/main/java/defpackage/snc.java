package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class snc extends BasePendingResult {
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public snc(wlc wlcVar, int i) {
        super(wlcVar);
        this.k = i;
        p4f.i(wlcVar, "GoogleApiClient must not be null");
        p4f.i(lf0.a, "Api must not be null");
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ he9 b(Status status) {
        int i = this.k;
        return status;
    }

    public final void f(a aVar) {
        switch (this.k) {
            case 0:
                nnc nncVar = (nnc) aVar;
                xnc xncVar = (xnc) nncVar.h();
                qnc qncVar = new qnc(this, 0);
                GoogleSignInOptions googleSignInOptions = nncVar.z;
                Parcel parcelE = xncVar.e();
                int i = lnc.a;
                parcelE.writeStrongBinder(qncVar);
                lnc.c(parcelE, googleSignInOptions);
                xncVar.f(parcelE, 102);
                break;
            default:
                nnc nncVar2 = (nnc) aVar;
                xnc xncVar2 = (xnc) nncVar2.h();
                qnc qncVar2 = new qnc(this, 1);
                GoogleSignInOptions googleSignInOptions2 = nncVar2.z;
                Parcel parcelE2 = xncVar2.e();
                int i2 = lnc.a;
                parcelE2.writeStrongBinder(qncVar2);
                lnc.c(parcelE2, googleSignInOptions2);
                xncVar2.f(parcelE2, 103);
                break;
        }
    }

    public final void g(Status status) {
        p4f.a("Failed result must not be success", !status.a());
        e(b(status));
    }
}
